package com.rateify.model;

import java.time.LocalDateTime;
import java.util.Objects;

public class Like {
    int userId;
    int reviewId;
    LocalDateTime likedOn;


    public Like(){}
    public Like(int userId, int reviewId) {
        this.userId = userId;
        this.reviewId = reviewId;
    }

    public int getUserId() {
        return userId;
    }

    public void setUserId(int userId) {
        this.userId = userId;
    }

    public int getReviewId() {
        return reviewId;
    }

    public void setReviewId(int reviewId) {
        this.reviewId = reviewId;
    }

    public LocalDateTime getLikedOn() {
        return likedOn;
    }

    public void setLikedOn(LocalDateTime likedOn) {
        this.likedOn = likedOn;
    }

    @Override
    public boolean equals(Object o) {
        if (!(o instanceof Like like)) return false;
        return userId == like.userId && reviewId == like.reviewId;
    }

    @Override
    public int hashCode() {
        return Objects.hash(userId, reviewId);
    }
}