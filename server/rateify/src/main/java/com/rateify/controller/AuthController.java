package com.rateify.controller;

import com.rateify.data.UserJdbcRepository;
import com.rateify.data.UserRepository;
import com.rateify.security.JwtConverter;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.servlet.config.annotation.EnableWebMvc;
import org.springframework.web.util.UriComponentsBuilder;

import java.net.URI;
import java.util.HashMap;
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
//    @Value("${spotify.client.id}")
//    private String spotifyClientId;
//
//    @Value("${spotify.client.secret}")
//    private String spotifyClientSecret;
//
//    @Value("${spotify.redirect.uri}")
//    private String spotifyRedirectUri;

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


//
//    /**
//     * GET /spotify/login
//     * Redirect user to Spotify authorization page
//     */
//    @GetMapping("/spotify/login")
//    public ResponseEntity<Void> redirectToSpotify() {
//        // Build Spotify auth URL with required params
//        URI spotifyAuthUri = UriComponentsBuilder.fromUriString("https://accounts.spotify.com/authorize")
//                .queryParam("client_id", spotifyClientId)
//                .queryParam("response_type", "code")
//                .queryParam("redirect_uri", spotifyRedirectUri)
//                .queryParam("scope", "user-read-email")  // scopes you want
//                .build()
//                .toUri();
//
//        // Redirect user to Spotify login/consent page
//        return ResponseEntity.status(HttpStatus.FOUND)
//                .location(spotifyAuthUri)
//                .build();
//    }
//
//    /**
//     * GET /spotify/callback
//     * Spotify redirects back here with "code"
//     * Exchange code for access token, get user info, create/find app user, issue JWT
//     */
//    @GetMapping("/spotify/callback")
//    public ResponseEntity<Map<String, String>> spotifyCallback(@RequestParam String code) {
//        // Step 1: Exchange auth code for access token
//        String tokenUrl = "https://accounts.spotify.com/api/token";
//
//        Map<String, String> tokenRequest = new HashMap<>();
//        tokenRequest.put("grant_type", "authorization_code");
//        tokenRequest.put("code", code);
//        tokenRequest.put("redirect_uri", spotifyRedirectUri);
//        tokenRequest.put("client_id", spotifyClientId);
//        tokenRequest.put("client_secret", spotifyClientSecret);
//
//        // Spotify requires form-encoded data, use RestTemplate exchange with form params
//        var headers = new org.springframework.http.HttpHeaders();
//        headers.setContentType(org.springframework.http.MediaType.APPLICATION_FORM_URLENCODED);
//
//        var body = new org.springframework.util.LinkedMultiValueMap<String, String>();
//        body.setAll(tokenRequest);
//
//        var requestEntity = new org.springframework.http.HttpEntity<>(body, headers);
//
//        Map<String, Object> tokenResponse;
//        try {
//            tokenResponse = restTemplate.postForObject(tokenUrl, requestEntity, Map.class);
//        } catch (Exception e) {
//            e.printStackTrace();
//            return ResponseEntity.status(HttpStatus.BAD_REQUEST).build();
//        }
//
//        String accessToken = (String) tokenResponse.get("access_token");
//
//        // Step 2: Use access token to get Spotify user profile info
//        var userProfileHeaders = new org.springframework.http.HttpHeaders();
//        userProfileHeaders.setBearerAuth(accessToken);
//        var userProfileEntity = new org.springframework.http.HttpEntity<>(userProfileHeaders);
//
//        Map<String, Object> spotifyUser;
//        try {
//            spotifyUser = restTemplate.exchange(
//                    "https://api.spotify.com/v1/me",
//                    org.springframework.http.HttpMethod.GET,
//                    userProfileEntity,
//                    Map.class).getBody();
//        } catch (Exception e) {
//            e.printStackTrace();
//            return ResponseEntity.status(HttpStatus.BAD_REQUEST).build();
//        }
//
//        // Step 3: Extract relevant info from Spotify profile
//        String spotifyUsername = (String) spotifyUser.get("id");
//        String email = (String) spotifyUser.get("email");
//
//        // Step 4: Check if user exists in your DB, else create new user
//        com.rateify.model.User appUser = userRepository.findByUserName(spotifyUsername);
//        if (appUser == null) {
//            appUser = new com.rateify.model.User();
//            appUser.setUsername(spotifyUsername);
//            appUser.setEmail(email);
//            // No password for OAuth users or set a random password if required
//            appUser.setPasswordHash("");  // or generate random hashed password
//            appUser.setAdmin(false); // default role, or set roles as you wish
//            userRepository.add(appUser);
//        }
//
//        // Step 5: Create JWT token for your app user
//        User userDetails = new org.springframework.security.core.userdetails.User(
//                appUser.getUsername(),
//                appUser.getPasswordHash(),
//                appUser.isAdmin() ?
//                        java.util.List.of(new org.springframework.security.core.authority.SimpleGrantedAuthority("ROLE_ADMIN"))
//                        : java.util.List.of(new org.springframework.security.core.authority.SimpleGrantedAuthority("ROLE_USER"))
//        );
//
//        String jwtToken = converter.getTokenFromUser(userDetails);
//
//        // Step 6: Return JWT token to client
//        Map<String, String> response = new HashMap<>();
//        response.put("jwt_token", jwtToken);
//        return ResponseEntity.ok(response);
//    }
}

