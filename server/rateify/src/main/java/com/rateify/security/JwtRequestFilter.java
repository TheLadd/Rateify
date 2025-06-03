package com.rateify.security;

import io.jsonwebtoken.io.IOException;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.web.authentication.www.BasicAuthenticationFilter;


public class JwtRequestFilter extends BasicAuthenticationFilter {
    private final JwtConverter converter; // To parse JWT token from requests

    public JwtRequestFilter(AuthenticationManager authenticationManager, JwtConverter converter) {
        super(authenticationManager);
        this.converter = converter;
    }

    /**
     * Filter each incoming request.
     * Extract JWT token from Authorization header.
     * If valid, set Authentication in Spring Security context.
     */
    @Override
    protected void doFilterInternal(HttpServletRequest request,
                                    HttpServletResponse response,
                                    FilterChain chain) throws IOException, ServletException, java.io.IOException {

        // Get Authorization header (expected "Bearer <token>")
        String authorization = request.getHeader("Authorization");

        if (authorization != null && authorization.startsWith("Bearer ")) {
            // Parse user from JWT token
            User user = converter.getUserFromToken(authorization);

            if (user == null) {
                // Token invalid or expired - reject request with 403 Forbidden
                response.setStatus(HttpServletResponse.SC_FORBIDDEN);
                return; // Stop filter chain, no further processing
            } else {
                // Create auth token with user's authorities and set in security context
                UsernamePasswordAuthenticationToken token =
                        new UsernamePasswordAuthenticationToken(user.getUsername(), null, user.getAuthorities());
                SecurityContextHolder.getContext().setAuthentication(token);
            }
        }

        // Continue processing remaining filters and eventually controller
        chain.doFilter(request, response);
    }
}
