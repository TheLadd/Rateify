package com.rateify.model;

import com.rateify.domain.ErrorMessageUtil;

import java.time.LocalDateTime;
import jakarta.validation.constraints.*;

public class Audit {

    private int auditId;

    @Positive(message = ErrorMessageUtil.auditIdShouldBePositive)
    private int auditActionId;

    @Positive(message = ErrorMessageUtil.userIdShouldBePositive)
    private int userId;

    @Positive(message = ErrorMessageUtil.reviewIdShouldBePositive)
    private int reviewId;

    @Size(max = 255, message = ErrorMessageUtil.messageTooLong)
    private String message;

    @NotNull(message = ErrorMessageUtil.auditedOnRequired)
    private LocalDateTime auditedOn;

    public int getAuditId() {
        return auditId;
    }

    public void setAuditId(int auditId) {
        this.auditId = auditId;
    }

    public int getAction() {
        return auditActionId;
    }

    public void setAction(int auditActionId) {
        this.auditActionId = auditActionId;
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

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public LocalDateTime getAuditedOn() {
        return auditedOn;
    }

    public void setAuditedOn(LocalDateTime auditedOn) {
        this.auditedOn = auditedOn;
    }
}