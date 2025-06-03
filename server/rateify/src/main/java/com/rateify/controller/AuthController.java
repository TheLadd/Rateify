package com.rateify.controller;

import com.rateify.security.JwtConverter;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.core.userdetails.User;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
public class AuthController {
    private final AuthenticationManager authenticationManager; // Spring Security manager to authenticate users
    private final JwtConverter converter; // To create JWT tokens on successful auth

    public AuthController(AuthenticationManager authenticationManager, JwtConverter converter) {
        this.authenticationManager = authenticationManager;
        this.converter = converter;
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
}

