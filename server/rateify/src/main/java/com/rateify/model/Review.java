package com.rateify.model;

import com.rateify.domain.ErrorMessageUtil;

import javax.validation.constraints.*;
import java.time.LocalDateTime;
import java.util.List;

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
    private LocalDateTime createdAt;
    private List<Tag> tags;
    private int likes;//TODO: attach likes to review?

    @NotNull(message = ErrorMessageUtil.postedOnRequired)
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

    public int getLikes() {
        return likes;
    }

    public void setLikes(int likes) {
        this.likes = likes;
    }
}
