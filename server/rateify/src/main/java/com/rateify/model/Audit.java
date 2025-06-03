package com.rateify.model;

import com.rateify.domain.ErrorMessageUtil;

import java.time.LocalDateTime;
//import javax.validation.constraints.*;
import jakarta.validation.constraints.*;

public class Audit {

    private int auditId;

    //TODO: refactor into an enum
    @Positive(message = ErrorMessageUtil.auditIdShouldBePositive)
    private AuditAction auditAction;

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

    public AuditAction getAction() {
        return auditAction;
    }

    public void setAction(AuditAction auditAction) {
        this.auditAction = auditAction;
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

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Audit audit)) return false;

        if (getAuditId() != audit.getAuditId()) return false;
        if (getAction() != audit.getAction()) return false;
        if (getUserId() != audit.getUserId()) return false;
        if (getReviewId() != audit.getReviewId()) return false;
        if (!getMessage().equals(audit.getMessage())) return false;
        return getAuditedOn().equals(audit.getAuditedOn());
    }

    @Override
    public int hashCode() {
        int result = getAuditId();
        result = 31 * result + auditAction.getId();
        result = 31 * result + getUserId();
        result = 31 * result + getReviewId();
        result = 31 * result + getMessage().hashCode();
        result = 31 * result + getAuditedOn().hashCode();
        return result;
    }

    @Override
    public String toString() {
        return "Audit{" +
                "auditId=" + auditId +
                ", auditAction=" + auditAction +
                ", userId=" + userId +
                ", reviewId=" + reviewId +
                ", message='" + message + '\'' +
                ", auditedOn=" + auditedOn +
                '}';
    }
}