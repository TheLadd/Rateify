package com.rateify.model;

import jakarta.validation.constraints.*;
import java.time.LocalDateTime;
import java.util.List;

public class Review {

    private int reviewId;

    @Positive(message = "User ID must be positive.")
    @Min(value = 1)
    @NotNull(message = "User ID is required.")
    private int userId;

    @Positive(message = "Music ID must be positive.")
    @Min(value = 1)
    @NotNull(message = "Music ID is required.")
    private int musicId;

    @Size(max = 255, message = "Message must less than 255 characters.")
    private String message;

    @NotNull(message = "Rating is required.")
    @Min(value = 1, message = "Ratting must be between 1 and 5.")
    @Max(value = 5, message = "Message must be between 1 and 5.")
    private int rating; // 1-5

    @NotNull(message = "PostedOn timestamp is required.")
    private LocalDateTime postedOn;

    private List<Tags> tags; // populated from our bridge table

    public int getReviewId() {
        return reviewId;
    }

    public void setReviewId(int reviewId) {
        this.reviewId = reviewId;
    }

    public int getUserId() {
        return userId;
    }

    public void setUserId(int userId) {
        this.userId = userId;
    }

    public int getMusicId() {
        return musicId;
    }

    public void setMusicId(int musicId) {
        this.musicId = musicId;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public int getRating() {
        return rating;
    }

    public void setRating(int rating) {
        this.rating = rating;
    }

    public LocalDateTime getPostedOn() {
        return postedOn;
    }

    public void setPostedOn(LocalDateTime postedOn) {
        this.postedOn = postedOn;
    }

    public List<Tags> getTags() {
        return tags;
    }

    public void setTags(List<Tags> tags) {
        this.tags = tags;
    }
}
