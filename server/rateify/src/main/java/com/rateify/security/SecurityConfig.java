package com.rateify.security;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

@Configuration
@EnableWebSecurity
@EnableMethodSecurity // Enables method-level security annotations like @PreAuthorize
public class SecurityConfig {

    private final JwtConverter converter;
    private final JwtRequestFilter jwtRequestFilter;
    private final UserDetailService userDetailService;

    // Constructor injection of JwtConverter and JwtRequestFilter
    public SecurityConfig(JwtConverter converter, JwtRequestFilter jwtRequestFilter, UserDetailService userDetailService) {
        this.converter = converter;
        this.jwtRequestFilter = jwtRequestFilter;
        this.userDetailService = userDetailService;
    }

    /**
     * Defines the security filter chain that configures HTTP security.
     *
     * @param http the HttpSecurity object to configure.
     * @return the built SecurityFilterChain.
     * @throws Exception in case of configuration errors.
     */
    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
                // Disable CSRF because we are using stateless JWT tokens (no sessions)
                .csrf(csrf -> csrf.disable())

                // Define authorization rules for HTTP requests
                .authorizeHttpRequests(auth -> auth
                        .requestMatchers("/authenticate").permitAll() // Allow unauthenticated access to /authenticate (login)
                        .requestMatchers("/refresh_token").authenticated() // Require authentication to refresh JWT tokens
                        .requestMatchers(HttpMethod.GET, "/test-endpoint", "//*").permitAll() // Allow public GET requests to these paths
                        .requestMatchers(HttpMethod.POST, "/").hasAnyRole("USER", "ADMIN") // POST requires USER or ADMIN role
                        .requestMatchers(HttpMethod.PUT, "//*").hasAnyRole("USER", "ADMIN") // PUT requires USER or ADMIN role
                        .requestMatchers(HttpMethod.DELETE, "/protected-endpoint").hasRole("ADMIN") // DELETE requires ADMIN role only
                        .anyRequest().authenticated() // Any other request requires authentication
                )

                // Add the JWT token filter before processing requests
                .addFilterBefore(jwtRequestFilter, UsernamePasswordAuthenticationFilter.class)

                // Configure session management to be stateless, since JWT is stateless authentication
                .sessionManagement(session -> session
                        .sessionCreationPolicy(SessionCreationPolicy.STATELESS)
                )
                .authenticationProvider(authenticationProvider());

        // Build and return the configured SecurityFilterChain
        return http.build();
    }

    /**
     * Expose AuthenticationManager as a bean to be used in authentication flows.
     *
     * @param authenticationConfiguration provides access to AuthenticationManager
     * @return the AuthenticationManager instance
     * @throws Exception in case of errors
     */
    @Bean
    public AuthenticationManager authenticationManager(AuthenticationConfiguration authenticationConfiguration) throws Exception {
        return authenticationConfiguration.getAuthenticationManager();
    }

    @Bean
    public DaoAuthenticationProvider authenticationProvider() {
        DaoAuthenticationProvider provider = new DaoAuthenticationProvider();
        provider.setUserDetailsService(userDetailService);
        provider.setPasswordEncoder(passwordEncoder());
        return provider;
    }

    /**
     * PasswordEncoder bean that uses BCrypt hashing algorithm.
     * This encoder is used to hash user passwords securely.
     *
     * @return PasswordEncoder instance
     */
    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    // hard coded user object used for testing purposes without a database
//    @Bean
//    public UserDetailsService userDetailsService(PasswordEncoder encoder) {
//        UserDetails user = User.builder()
//                .username("your_test_username")
//                .password(encoder.encode("your_test_password"))
//                .roles("USER")
//                .build();
//
//        UserDetails admin = User.builder()
//                .username("admin_user")
//                .password(encoder.encode("admin_password"))
//                .roles("ADMIN")
//                .build();
//
//        return new InMemoryUserDetailsManager(user, admin);
//    }
}
