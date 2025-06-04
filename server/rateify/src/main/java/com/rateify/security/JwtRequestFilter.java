package com.rateify.security;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.*;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;
import org.springframework.security.core.userdetails.User;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.IOException;

@Component
public class JwtRequestFilter extends OncePerRequestFilter {

    private final JwtConverter converter;
    private static final Logger logger = LoggerFactory.getLogger(JwtRequestFilter.class);

    // Constructor-based injection of JwtConverter dependency
    public JwtRequestFilter(JwtConverter converter) {
        this.converter = converter;
    }

    /**
     * Filter method called once per request.
     * It checks the Authorization header for a Bearer JWT token.
     * If found and valid, it sets the authentication in the Spring Security context.
     *
     * @param request  HTTP servlet request
     * @param response HTTP servlet response
     * @param filterChain Filter chain to continue processing
     * @throws ServletException in case of servlet errors
     * @throws IOException in case of I/O errors
     */
    @Override
    protected void doFilterInternal(HttpServletRequest request,
                                    HttpServletResponse response,
                                    FilterChain filterChain)
            throws ServletException, IOException {

        String path = request.getServletPath();

        // List of endpoints that don't require JWT validation
        if (path.equals("/api/auth/register") || path.equals("/api/auth/authenticate")) {
            filterChain.doFilter(request, response);
            return;
        }

        // Get the value of the Authorization header from the HTTP request
        final String authHeader = request.getHeader("Authorization");

        // Check if the Authorization header is present and starts with "Bearer "
        if (authHeader != null && authHeader.startsWith("Bearer ")) {
            // Extract the JWT token by removing the "Bearer " prefix
            final String token = authHeader.substring(7);

            try {
                // Use the JwtConverter to parse the token and retrieve the User object
                User user = converter.getUserFromToken(token);

                // Check if the user is not null and the SecurityContext does not already have authentication
                if (user != null && SecurityContextHolder.getContext().getAuthentication() == null) {
                    // Create an authentication token using the username and authorities from the JWT user
                    UsernamePasswordAuthenticationToken authenticationToken =
                            new UsernamePasswordAuthenticationToken(user.getUsername(), null, user.getAuthorities());

                    // Set additional details like the request's remote address in the authentication token
                    authenticationToken.setDetails(new WebAuthenticationDetailsSource().buildDetails(request));

                    // Set the authentication token in the SecurityContext to mark the user as authenticated
                    SecurityContextHolder.getContext().setAuthentication(authenticationToken);
                }
            } catch (Exception e) {
                // If token validation fails (e.g., token expired or invalid), log a warning but continue processing
                logger.warn("JWT token validation failed: {}", e.getMessage());
            }
        }

        // Continue processing the filter chain regardless of authentication success/failure
        filterChain.doFilter(request, response);
    }
}
