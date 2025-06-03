package com.rateify.model;

import com.rateify.domain.ErrorMessageUtil;

import jakarta.validation.constraints.*;

public class User {

    private int userId;

    @Size(max = 255, message = ErrorMessageUtil.spotifyUserIdTooLong)
    private String spotifyUserId;

    @NotBlank(message = ErrorMessageUtil.usernameRequired)
    @Size(max = 255, message = ErrorMessageUtil.usernameTooLong)
    private String username;

    @NotBlank(message = ErrorMessageUtil.passwordRequired)
    @Size(max = 2048, message = ErrorMessageUtil.passwordTooLong)
    private String passwordHash;

    @Size(max = 255, message = ErrorMessageUtil.tokenTooLong)
    private String spotifyRefreshToken;

    @Size(max = 255, message = ErrorMessageUtil.firstNameTooLong)
    private String firstName;

    @Size(max = 255, message = ErrorMessageUtil.lastNameTooLong)
    private String lastName;

    @NotBlank(message = ErrorMessageUtil.emailIsRequired)
    @Email(message = ErrorMessageUtil.invalidEmail)
    @Size(max = 255, message = ErrorMessageUtil.emailTooLong)
    private String email;

    @Size(max = 20, message = ErrorMessageUtil.phoneTooLong)
    private String phone;

    private boolean isAdmin;

    public User() {}

    public User(int userId, String username, String passwordHash, String email) {
        this.userId = userId;
        this.username = username;
        this.passwordHash = passwordHash;
        this.email = email;
    }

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
