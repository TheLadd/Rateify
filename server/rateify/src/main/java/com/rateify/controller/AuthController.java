package com.rateify.controller;

import com.rateify.data.UserJdbcRepository;
import com.rateify.data.UserRepository;
import com.rateify.security.JwtConverter;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.*;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.util.LinkedMultiValueMap;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.servlet.config.annotation.EnableWebMvc;
import org.springframework.web.util.UriComponentsBuilder;

import java.net.URLDecoder;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;

import java.net.URI;
import java.util.Base64;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/auth")
public class AuthController {
    private final AuthenticationManager authenticationManager; // Spring Security manager to authenticate users
    private final JwtConverter converter; // To create JWT tokens on successful auth
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final RestTemplate restTemplate = new RestTemplate();

    // These values should be configured in your application.properties or environment variables
    @Value("${spotify.client.id}")
    private String spotifyClientId;

    @Value("${spotify.client.secret}")
    private String spotifyClientSecret;

    @Value("${spotify.redirect.uri}")
    private String spotifyRedirectUri;

    public AuthController(AuthenticationManager authenticationManager, JwtConverter converter, UserRepository userRepository, PasswordEncoder passwordEncoder) {
        this.authenticationManager = authenticationManager;
        this.converter = converter;
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    /**
     * POST /authenticate endpoint to login users.
     * Expects JSON body with "username" and "password".
     * If authenticated, returns a JWT token in JSON.
     */
    @PostMapping("/authenticate")
    public ResponseEntity<Map<String, String>> authenticate(@RequestBody Map<String, String> credentials) {
        // Create Spring Security auth token from credentials
        UsernamePasswordAuthenticationToken authToken =
                new UsernamePasswordAuthenticationToken(credentials.get("username"), credentials.get("password"));

        try {
            // Attempt to authenticate user with AuthenticationManager
            Authentication authentication = authenticationManager.authenticate(authToken);

            if (authentication.isAuthenticated()) {
                // Generate JWT token for authenticated user principal
                String jwtToken = converter.getTokenFromUser((User) authentication.getPrincipal());

                // Prepare JSON response containing the JWT token
                Map<String, String> map = new HashMap<>();
                map.put("jwt_token", jwtToken);
                return new ResponseEntity<>(map, HttpStatus.OK);
            }
        } catch (AuthenticationException ex) {
            // Authentication failed - log exception and fall through to forbidden response
            System.out.println(ex);
        }

        // Return 403 Forbidden if authentication fails
        return new ResponseEntity<>(HttpStatus.FORBIDDEN);
    }

    @PostMapping("/register")
    public ResponseEntity<?> register(@RequestBody Map<String, String> payload) {
        String username = payload.get("username");
        String email = payload.get("email");
        String password = payload.get("password");
        String firstName = payload.get("firstName");
        String lastName = payload.get("lastName");

        if (username == null || email == null || password == null || firstName == null || lastName == null) {
            return ResponseEntity.badRequest().body("Missing required fields.");
        }

        if (userRepository.findByUserName(username) != null) {
            return ResponseEntity.status(HttpStatus.CONFLICT).body("Username already exists.");
        }

        String hashedPassword = passwordEncoder.encode(password);

        com.rateify.model.User newUser = new com.rateify.model.User();
        newUser.setUsername(username);
        newUser.setEmail(email);
        newUser.setPasswordHash(hashedPassword);
        newUser.setFirstName(firstName);
        newUser.setLastName(lastName);
        newUser.setAdmin(false);

        userRepository.add(newUser);

        Map<String, String> response = new HashMap<>();
        response.put("message", "User registered successfully");

        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }



    /**
     * GET /spotify/login
     * Redirect user to Spotify authorization page
     */
    @GetMapping("/spotify/login")
    public ResponseEntity<Void> redirectToSpotify(@RequestParam String token) {
        String encodedRedirectUri = URLEncoder.encode(spotifyRedirectUri, StandardCharsets.UTF_8);

        // Safe way to pass the JWT to /callback using Spotify's "state" param
        String state = URLEncoder.encode(token, StandardCharsets.UTF_8);

        System.out.println("Incoming JWT token: " + token);
        System.out.println("Encoded state param: " + state);
        System.out.println("Full Spotify URL: " + encodedRedirectUri);
        String spotifyUrl = "https://accounts.spotify.com/authorize" +
                "?client_id=" + spotifyClientId +
                "&response_type=code" +
                "&redirect_uri=" + encodedRedirectUri +
                "&scope=user-read-email" +
                "&state=" + state;

        return ResponseEntity.status(HttpStatus.FOUND)
                .location(URI.create(spotifyUrl))
                .build();
    }


    /**
     * GET /spotify/callback
     * Spotify redirects back here with "code"
     * Exchange code for access token, get user info, create/find app user, issue JWT
     */
    @GetMapping("/spotify/callback")
    public ResponseEntity<Void> spotifyCallback(@RequestParam String code, @RequestParam String state) {
        try {

            System.out.println("Received state (JWT): " + state);
            // 1. Decode the JWT from the state param
            String jwt = URLDecoder.decode(state, StandardCharsets.UTF_8);
            System.out.println("Decoded JWT: " + jwt);
            User springUser = converter.getUserFromToken(jwt);

            if (springUser == null) {
                throw new RuntimeException("Invalid token or user not authenticated.");
            }

            String username = springUser.getUsername();

            System.out.println("Received Spotify authorization code: " + code);

            // Step 1: Exchange code for Spotify access token
            String tokenUrl = "https://accounts.spotify.com/api/token";

            var headers = new HttpHeaders();
            headers.setContentType(MediaType.APPLICATION_FORM_URLENCODED);

            var body = new LinkedMultiValueMap<String, String>();
            body.add("grant_type", "authorization_code");
            body.add("code", code);
            body.add("redirect_uri", spotifyRedirectUri);
            body.add("client_id", spotifyClientId);
            body.add("client_secret", spotifyClientSecret);

            var request = new HttpEntity<>(body, headers);

            Map<String, Object> tokenResponse = restTemplate.postForObject(tokenUrl, request, Map.class);

            if (tokenResponse == null) {
                System.err.println("Token response is null!");
                throw new RuntimeException("Failed to retrieve Spotify access token: response null");
            }
            System.out.println("Spotify token response: " + tokenResponse);

            if (!tokenResponse.containsKey("access_token")) {
                System.err.println("Token response missing access_token!");
                throw new RuntimeException("Failed to retrieve Spotify access token: no access_token in response");
            }

            String accessToken = (String) tokenResponse.get("access_token");
            System.out.println("Obtained Spotify access token: " + accessToken);

            // Step 2: Get Spotify user profile
            var profileHeaders = new HttpHeaders();
            profileHeaders.setBearerAuth(accessToken);
            var profileRequest = new HttpEntity<>(profileHeaders);

            ResponseEntity<Map> profileResponse = restTemplate.exchange(
                    "https://api.spotify.com/v1/me",
                    HttpMethod.GET,
                    profileRequest,
                    Map.class
            );

            Map<String, Object> profile = profileResponse.getBody();
            System.out.println("Spotify profile response: " + profile);

            if (profile == null || !profile.containsKey("id")) {
                System.err.println("Spotify profile missing id!");
                throw new RuntimeException("Failed to retrieve Spotify profile");
            }

            String spotifyId = (String) profile.get("id");
            String refreshToken = (String) tokenResponse.get("refresh_token");

            com.rateify.model.User appUser = userRepository.findByUserName(username);
            if (appUser != null) {
                appUser.setSpotifyUserId(spotifyId);
                appUser.setSpotifyRefreshToken(refreshToken);
                userRepository.update(appUser);
            }

            // Step 4: Create Spring Security User and generate JWT
            User userDetails = new org.springframework.security.core.userdetails.User(
                    appUser.getUsername(),
                    appUser.getPasswordHash(),
                    appUser.isAdmin()
                            ? List.of(new SimpleGrantedAuthority("ROLE_ADMIN"))
                            : List.of(new SimpleGrantedAuthority("ROLE_USER"))
            );

            String jwtToken = converter.getTokenFromUser(userDetails);
            System.out.println("Generated JWT token: " + jwtToken);

            // Step 5: Redirect to frontend with JWT token
            URI redirectUri = URI.create("http://localhost:3000/login-success?jwt_token=" + jwtToken);
            System.out.println("Redirecting to frontend: " + redirectUri);
            HttpHeaders redirectHeaders = new HttpHeaders();
            redirectHeaders.setLocation(redirectUri);

            return new ResponseEntity<>(redirectHeaders, HttpStatus.FOUND);

        } catch (Exception e) {
            System.err.println("Exception in spotifyCallback:");
            e.printStackTrace();
            // Redirect to an error page (optional)
            URI errorUri = URI.create("http://localhost:3000/login-error");
            HttpHeaders headers = new HttpHeaders();
            headers.setLocation(errorUri);
            return new ResponseEntity<>(headers, HttpStatus.FOUND);
        }
    }
}

