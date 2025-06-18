package com.rateify.security;

import io.jsonwebtoken.*;
import io.jsonwebtoken.security.Keys;
import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.core.*;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.stereotype.Component;
import org.springframework.security.core.userdetails.User;

import java.nio.charset.StandardCharsets;
import java.security.Key;
import java.util.*;
import java.util.stream.Collectors;

@Component
public class JwtConverter {
    // Secret key used to sign and verify JWTs - generated once when this bean is created
    @Value("${jwt.secret}")
    private String jwtSecret;

    private Key key;

    @PostConstruct
    public void init() {
        this.key = Keys.hmacShaKeyFor(jwtSecret.getBytes(StandardCharsets.UTF_8));
    }

    // Issuer name to identify your tokens
    private final String ISSUER = "rateify";

    // JWT token expiration time in minutes
    private final int EXPIRATION_MINUTES = 15;

    /**
     * Generates a JWT token for the given authenticated User.
     * Encodes username, authorities (roles), issuer, and expiration time.
     * @param user authenticated user details
     * @return JWT as a compact string
     */
    public String getTokenFromUser(User user) {
        // Join all authorities into a comma-separated string for storing in token claims
        String authorities = user.getAuthorities().stream()
                .map(GrantedAuthority::getAuthority)
                .collect(Collectors.joining(","));

        // Build the JWT token with claims and signature
        return Jwts.builder()
                .setIssuer(ISSUER) // set issuer claim
                .setSubject(user.getUsername()) // set username as subject
                .claim("authorities", authorities) // custom claim with roles/authorities
                .setExpiration(new Date(System.currentTimeMillis() + EXPIRATION_MINUTES * 60 * 1000)) // expiration time
                .signWith(key) // sign token with secret key
                .compact(); // serialize to compact form
    }

    /**
     * Parses a JWT token string to extract the User details.
     * Validates token signature and issuer.
     * @param token full token string, expected to start with "Bearer "
     * @return User object with username and authorities, or null if invalid
     */
    public User getUserFromToken(String token) {
        // If token is missing, return null (not authenticated)
        if (token == null) return null;

        try {
            // Parse the JWT, require issuer and verify signature with key
            Jws<Claims> jws = Jwts.parserBuilder()
                    .requireIssuer(ISSUER)
                    .setSigningKey(key)
                    .build()
                    .parseClaimsJws(token); // remove "Bearer "

            // Extract username (subject) from token
            String username = jws.getBody().getSubject();
            // Extract authorities from the custom claim
            String authStr = jws.getBody().get("authorities", String.class);
            // Convert comma-separated roles back to GrantedAuthority list
            List<GrantedAuthority> authorities = Arrays.stream(authStr.split(","))
                    .map(SimpleGrantedAuthority::new)
                    .collect(Collectors.toList());

            // Create Spring Security User object with username and authorities
            // Password is set to username here as placeholder (not used)
            return new User(username, username, authorities);
        } catch (JwtException e) {
            // Token invalid (expired, tampered, etc.) - log and return null
            e.printStackTrace();
            System.out.println(e);
            return null;
        }
    }
}

