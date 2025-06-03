package com.rateify.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
public class TestController {

    // Public GET endpoint, no auth needed
    @GetMapping("/test-endpoint")
    public ResponseEntity<String> testPublic() {
        return ResponseEntity.ok("Public GET endpoint accessed!");
    }

    // POST to root "/", requires USER or ADMIN role
    @PostMapping("/")
    public ResponseEntity<String> testPost() {
        return ResponseEntity.ok("POST to / success! You have USER or ADMIN role.");
    }

    // PUT to any path, requires USER or ADMIN role
    @PutMapping("/any-put")
    public ResponseEntity<String> testPut() {
        return ResponseEntity.ok("PUT to /any-put success! You have USER or ADMIN role.");
    }

    // DELETE to /protected-endpoint requires ADMIN role
    @DeleteMapping("/protected-endpoint")
    public ResponseEntity<String> testDelete() {
        return ResponseEntity.ok("DELETE to /protected-endpoint success! You have ADMIN role.");
    }

    // GET endpoint, requires ADMIN role
    @PreAuthorize("hasRole('ADMIN')")
    @GetMapping("/admin/data")
    public ResponseEntity<?> getAdminData() {
        return ResponseEntity.ok("This is admin-only data.");
    }

    // Any other authenticated GET endpoint to test .anyRequest().authenticated()
    @GetMapping("/any-auth")
    public ResponseEntity<String> anyAuth() {
        return ResponseEntity.ok("Authenticated GET to /any-auth success!");
    }
}
