package com.rateify.domain;

public class ErrorMessageUtil {
    // NOTE: it seems ambiguous where we should test the input of a password; a user sends us a password, which we then hash and compare against/insert into the database
    // However, the User model stores a password_hash. Here's the real question: where do we want to convert from hash to password (and vice versa)?

    public static final String auditIdShouldBePositive = "Audit Action ID must be positive.";
    public static final String userIdShouldBePositive = "User ID must be positive.";
    public static final String reviewIdShouldBePositive = "Review ID must be positive.";
    public static final String musicIdShouldBePositive = "Music ID must be positive.";

    public static final String messageTooLong = "Message must be less than 255 characters.";
    public static final String titleTooLong = "Title must be less than 255 characters.";
    public static final String albumTooLong = "Album must be less than 255 characters.";
    public static final String artistTooLong = "Artist must be less than 255 characters.";
    public static final String genreTooLong = "Genre must be less than 255 characters.";
    public static final String spotifyUriTooLong = "Spotify URI must be less than 255 characters.";
    public static final String tagNameTooLong = "Tag Name must be less than 20 characters";
    public static final String spotifyUserIdTooLong = "Spotify User ID must be less than 255 characters";
    public static final String usernameTooLong = "Username must be less than 255 characters";
    public static final String passwordTooLong = "Password must be less than 255 characters";
    public static final String tokenTooLong = "Token must be less than 255 characters";
    public static final String firstNameTooLong = "First Name must be less than 255 characters";
    public static final String lastNameTooLong = "Last Name must be less than 255 characters";
    public static final String emailTooLong = "Email must be less than 255 characters";
    public static final String phoneTooLong = "Phone must be less than 20 characters";
    public static final String auditedOnRequired = "AuditedOn timestamp is required.";
    public static final String artistRequired = "Artist is required.";
    public static final String releaseDateRequired = "Release Date is Required";
    public static final String postedOnRequired = "PostedOn timestamp is required.";
    public static final String usernameRequired = "Username is required.";
    public static final String passwordRequired = "Password is required";
    public static final String emailIsRequired = "Email is required";
    public static final String invalidRating = "Rating should be between 1 and 5";
    public static final String invalidEmail = "Email must be a valid email address";
    public static final String likedOn = "LikedOn timestamp is required.";
}