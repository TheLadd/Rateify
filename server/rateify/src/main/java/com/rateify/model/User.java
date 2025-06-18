package com.rateify.model;

import com.rateify.domain.ErrorMessageUtil;
import jakarta.validation.constraints.*;

import java.util.List;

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

    //liked reviews
    private List<Review> likedReviews;

    //user posted reviews
    List<Review> userReviews;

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

    public List<Review> getLikedReviews() {
        return likedReviews;
    }

    public void setLikedReviews(List<Review> likedReviews) {
        this.likedReviews = likedReviews;
    }

    public List<Review> getUserReviews() {
        return userReviews;
    }

    public void setUserReviews(List<Review> userReviews) {
        this.userReviews = userReviews;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof User user)) return false;

        if (getUserId() != user.getUserId()) return false;
        if (isAdmin() != user.isAdmin()) return false;
        if (getSpotifyUserId() != null ? !getSpotifyUserId().equals(user.getSpotifyUserId()) : user.getSpotifyUserId() != null)
            return false;
        if (getUsername() != null ? !getUsername().equals(user.getUsername()) : user.getUsername() != null)
            return false;
        if (getPasswordHash() != null ? !getPasswordHash().equals(user.getPasswordHash()) : user.getPasswordHash() != null)
            return false;
        if (getSpotifyRefreshToken() != null ? !getSpotifyRefreshToken().equals(user.getSpotifyRefreshToken()) : user.getSpotifyRefreshToken() != null)
            return false;
        if (getFirstName() != null ? !getFirstName().equals(user.getFirstName()) : user.getFirstName() != null)
            return false;
        if (getLastName() != null ? !getLastName().equals(user.getLastName()) : user.getLastName() != null)
            return false;
        if (getEmail() != null ? !getEmail().equals(user.getEmail()) : user.getEmail() != null) return false;
        return getPhone() != null ? getPhone().equals(user.getPhone()) : user.getPhone() == null;
    }

    @Override
    public int hashCode() {
        int result = getUserId();
        result = 31 * result + (getSpotifyUserId() != null ? getSpotifyUserId().hashCode() : 0);
        result = 31 * result + (getUsername() != null ? getUsername().hashCode() : 0);
        result = 31 * result + (getPasswordHash() != null ? getPasswordHash().hashCode() : 0);
        result = 31 * result + (getSpotifyRefreshToken() != null ? getSpotifyRefreshToken().hashCode() : 0);
        result = 31 * result + (getFirstName() != null ? getFirstName().hashCode() : 0);
        result = 31 * result + (getLastName() != null ? getLastName().hashCode() : 0);
        result = 31 * result + (getEmail() != null ? getEmail().hashCode() : 0);
        result = 31 * result + (getPhone() != null ? getPhone().hashCode() : 0);
        result = 31 * result + (isAdmin() ? 1 : 0);
        return result;
    }

    @Override
    public String toString() {
        return "User{" +
                "userId=" + userId +
                ", spotifyUserId='" + spotifyUserId + '\'' +
                ", username='" + username + '\'' +
                ", passwordHash='" + passwordHash + '\'' +
                ", spotifyRefreshToken='" + spotifyRefreshToken + '\'' +
                ", firstName='" + firstName + '\'' +
                ", lastName='" + lastName + '\'' +
                ", email='" + email + '\'' +
                ", phone='" + phone + '\'' +
                ", isAdmin=" + isAdmin +
                ", likedReviews=" + likedReviews +
                ", userReviews=" + userReviews +
                '}';
    }
}
