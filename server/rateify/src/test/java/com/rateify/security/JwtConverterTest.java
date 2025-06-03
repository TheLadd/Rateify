package com.rateify.security;

import static org.junit.jupiter.api.Assertions.*;

import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.User;

public class JwtConverterTest {

    private JwtConverter converter;

    @BeforeEach
    void setup() {
        converter = new JwtConverter();
    }

    @Test
    void getTokenFromUser_and_getUserFromToken_work_correctly() {
        // Create user with username and ROLE_USER authority
        User user = new User("testuser", "password",
                List.of(new SimpleGrantedAuthority("ROLE_USER")));

        // Generate JWT token for this user
        String token = converter.getTokenFromUser(user);

        // Token should not be null or empty
        assertNotNull(token);
        assertFalse(token.isEmpty());

        // Now parse the token back to a User
        User parsedUser = converter.getUserFromToken("Bearer " + token);

        // Should successfully parse and username matches
        assertNotNull(parsedUser);
        assertEquals("testuser", parsedUser.getUsername());

        // Authorities should be preserved
        assertTrue(parsedUser.getAuthorities().stream()
                .anyMatch(a -> a.getAuthority().equals("ROLE_USER")));
    }

    @Test
    void shouldGetUserFromToken_returns_null_for_invalid_token() {
        // Token missing Bearer prefix
        assertNull(converter.getUserFromToken(null));
        assertNull(converter.getUserFromToken(""));

        // Random invalid token
        assertNull(converter.getUserFromToken("Bearer invalidtoken"));
    }
}