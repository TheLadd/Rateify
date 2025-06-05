package com.rateify.security;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.http.HttpStatus;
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
import org.springframework.security.web.authentication.HttpStatusEntryPoint;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.CorsConfigurationSource;
import org.springframework.web.cors.UrlBasedCorsConfigurationSource;
import org.springframework.web.filter.CorsFilter;

import java.util.List;

import static org.springframework.security.config.Customizer.withDefaults;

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

                .cors(withDefaults()) // <- this enables the corsConfigurationSource bean

                // Define authorization rules for HTTP requests
                .authorizeHttpRequests(auth -> auth
                        .requestMatchers(HttpMethod.OPTIONS, "/**").permitAll()
                        .requestMatchers("/api/**").permitAll()
                        .requestMatchers("/**").permitAll()  // ✅ allow anonymous access
                        .anyRequest().authenticated()
                )

                // Add the JWT token filter before processing requests
                .addFilterBefore(jwtRequestFilter, UsernamePasswordAuthenticationFilter.class)

                // Configure session management to be stateless, since JWT is stateless authentication
                .sessionManagement(session -> session
                        .sessionCreationPolicy(SessionCreationPolicy.STATELESS)
                )
                .authenticationProvider(authenticationProvider());

        http.exceptionHandling(exception -> exception
                .authenticationEntryPoint(new HttpStatusEntryPoint(HttpStatus.UNAUTHORIZED))
        );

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

    /**
     * This method creates a CorsConfigurationSource bean to configure CORS (Cross-Origin Resource Sharing) settings.
     */

    @Bean
    public CorsConfigurationSource corsConfigurationSource() {
        // Create a new CorsConfiguration object to define CORS rules.
        CorsConfiguration config = new CorsConfiguration();

        // Specify the allowed origins (domains) that can access the backend.
        // Here, only requests from "http://localhost:3000" (our frontend app) are allowed.
        // Use List.of() for an immutable list of allowed origins.
        config.setAllowedOrigins(List.of(
                "http://localhost:3000",
                "http://127.0.0.1:3000"));

        // Define the HTTP methods that are permitted for cross-origin requests.
        // This includes common methods: GET, POST, PUT, DELETE, and OPTIONS (used for preflight requests).
        config.setAllowedMethods(List.of("GET", "POST", "PUT", "DELETE", "OPTIONS"));

        // Specify which headers are allowed in cross-origin requests.
        // Setting to List.of("*") allows all headers, giving flexibility to the frontend to send any headers (e.g., Authorization, Content-Type).
        config.setAllowedHeaders(List.of("*"));

        // Allow credentials (e.g., cookies, HTTP authentication) to be included in cross-origin requests.
        config.setAllowCredentials(true);

        // Create a UrlBasedCorsConfigurationSource to apply CORS settings to specific URL patterns.
        UrlBasedCorsConfigurationSource source = new UrlBasedCorsConfigurationSource();

        // Register the CORS configuration to apply to all endpoints ("/**" matches all paths).
        // This ensures the CORS rules defined in `config` are applied globally across the application.
        source.registerCorsConfiguration("/**", config);

        // Return the configured CorsConfigurationSource to be used by Spring.
        return source;
    }
}
