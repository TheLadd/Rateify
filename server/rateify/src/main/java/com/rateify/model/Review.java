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

    private int likes;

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

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Review review)) return false;

        if (getReviewId() != review.getReviewId()) return false;
        if (getUserId() != review.getUserId()) return false;
        if (getMusicId() != review.getMusicId()) return false;
        if (getRating() != review.getRating()) return false;
        if (getLikes() != review.getLikes()) return false;
        if (getMessage() != null ? !getMessage().equals(review.getMessage()) : review.getMessage() != null)
            return false;
        if (getPostedOn() != null ? !getPostedOn().equals(review.getPostedOn()) : review.getPostedOn() != null)
            return false;
        return getTags() != null ? getTags().equals(review.getTags()) : review.getTags() == null;
    }

    @Override
    public int hashCode() {
        int result = getReviewId();
        result = 31 * result + getUserId();
        result = 31 * result + getMusicId();
        result = 31 * result + (getMessage() != null ? getMessage().hashCode() : 0);
        result = 31 * result + getRating();
        result = 31 * result + getLikes();
        result = 31 * result + (getPostedOn() != null ? getPostedOn().hashCode() : 0);
        result = 31 * result + (getTags() != null ? getTags().hashCode() : 0);
        return result;
    }

    @Override
    public String toString() {
        return "Review{" +
                "reviewId=" + reviewId +
                ", userId=" + userId +
                ", musicId=" + musicId +
                ", message='" + message + '\'' +
                ", rating=" + rating +
                ", likes=" + likes +
                ", postedOn=" + postedOn +
                ", tags=" + tags +
                '}';
    }
}
