package com.rateify.model;

import java.time.LocalDateTime;
import jakarta.validation.constraints.*;

public class Audit {

    private int auditId;

    @Positive(message = "Audit Action ID must be positive.")
    @Min(value = 1)
    private int auditActionId;

    @Positive(message = "User ID must be positive.")
    @Min(value = 1)
    private int userId;

    @Positive(message = "Review ID must be positive.")
    @Min(value = 1)
    private int reviewId;

    @Size(max = 255, message = "Message must be less than 255 characters.")
    private String message;

    @NotNull(message = "AuditedOn timestamp is required.")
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