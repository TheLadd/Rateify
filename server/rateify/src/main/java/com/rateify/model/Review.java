package com.rateify.model;

import java.time.LocalDateTime;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.rateify.domain.ErrorMessageUtil;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;

public class Review {

    private int reviewId;

    @Positive(message = ErrorMessageUtil.userIdShouldBePositive)
    private int userId;

    @Positive(message = ErrorMessageUtil.musicIdShouldBePositive)
    private int musicId;

    @Size(max = 255, message = ErrorMessageUtil.messageTooLong)
    private String message;

    @Min(value = 1, message = ErrorMessageUtil.invalidRating)
    @Max(value = 5, message = ErrorMessageUtil.invalidRating)
    private int rating; // 1-5

    private int likes;//TODO: attach likes to review?

    @NotNull(message = ErrorMessageUtil.postedOnRequired)
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm")
    private LocalDateTime postedOn;

    private List<Tag> tags; // populated from our bridge table

    public Review() {}
    public Review(int reviewId, int userId, int musicId, String message, int rating, LocalDateTime postedOn, List<Tag> tags) {
        this.reviewId = reviewId;
        this.userId = userId;
        this.musicId = musicId;
        this.message = message;
        this.rating = rating;
        this.postedOn = postedOn;
        this.tags = tags;
    }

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

    public List<Tag> getTags() {
        return tags;
    }

    public void setTags(List<Tag> tags) {
        this.tags = tags;
    }

    public int getLikes() {
        return likes;
    }

    public void setLikes(int likes) {
        this.likes = likes;
    }
}
