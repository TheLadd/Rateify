package com.rateify.model;

import jakarta.validation.constraints.*;

public class User {

    private int userId;

    @Size(max = 255, message = "Spotify User ID must be less than 255 characters.")
    private String spotifyUserId;

    @NotBlank(message = "Username is required.")
    @Size(max = 255, message = "Username must be less than 255 characters.")
    private String username;

    @NotBlank(message = "Password is required.")
    @Size(max = 2048, message = "Password hash must be less than 2048 characters.")
    private String passwordHash;

    @Size(max = 255, message = "Token must be less than 255 characters.")
    private String spotifyRefreshToken;

    @Size(max = 255, message = "First name must be less than 255 characters.")
    private String firstName;

    @Size(max = 255, message = "Last name must be less than 255 characters.")
    private String lastName;

    @NotBlank(message = "Email is required.")
    @Email(message = "Must be a proper email.")
    @Size(max = 255, message = "Email must be less than 255 characters.")
    private String email;

    @Size(max = 20, message = "Phone number must be less than 20 characters.")
    private String phone;

    private boolean isAdmin;

    public User(){ }

    public int getUserId() {
        return userId;
    }

    public void setUserId(int userId) {
        this.userId = userId;
    }

    public String getSpotifyUserId() {
        return spotifyUserId;
    }

    public void setSpotifyUserId(String spotifyUserId) {
        this.spotifyUserId = spotifyUserId;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPasswordHash() {
        return passwordHash;
    }

    public void setPasswordHash(String passwordHash) {
        this.passwordHash = passwordHash;
    }

    public String getSpotifyRefreshToken() {
        return spotifyRefreshToken;
    }

    public void setSpotifyRefreshToken(String spotifyRefreshToken) {
        this.spotifyRefreshToken = spotifyRefreshToken;
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public boolean isAdmin() {
        return isAdmin;
    }

    public void setAdmin(boolean admin) {
        isAdmin = admin;
    }
}
