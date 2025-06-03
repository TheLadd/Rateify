package com.rateify.security;

import com.rateify.data.UserRepository;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

/**
 * Custom implementation of Spring Security's UserDetailsService.
 * Responsible for loading user-specific data during authentication.
 */
@Service
public class UserDetailService implements UserDetailsService {

    private final UserRepository userRepository;

    /**
     * Constructor-based dependency injection of UserRepository.
     * This allows access to the user data stored in the database.
     *
     * @param userRepository the UserRepository for accessing user data
     */
    public UserDetailService(UserRepository userRepository){
        this.userRepository = userRepository;
    }

    /**
     * Loads a user from the database by username, builds a UserDetails object
     * used by Spring Security for authentication and authorization.
     *
     * @param username the username to look up
     * @return UserDetails containing user's credentials and authorities
     * @throws UsernameNotFoundException if user is not found in the database
     */
    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        // Look up the user by username in the database
        com.rateify.model.User user = userRepository.findByUserName(username);

        // If the user doesn't exist, throw an exception
        if (user == null) {
            throw new UsernameNotFoundException("User not found: " + username);
        }

        // Create a list of authorities (roles) for this user
        List<GrantedAuthority> authorities = new ArrayList<>();

        // Every user gets ROLE_USER by default
        authorities.add(new SimpleGrantedAuthority("ROLE_USER"));

        // If the user is an admin, also add ROLE_ADMIN
        if(user.isAdmin()) {
            authorities.add(new SimpleGrantedAuthority("ROLE_ADMIN"));
        }

        // Return a Spring Security User object with username, hashed password, and roles
        return new org.springframework.security.core.userdetails.User(
                user.getUsername(),         // Username
                user.getPasswordHash(),     // Hashed password (BCrypt)
                authorities                 // Granted roles (authorities)
        );
    }
}
