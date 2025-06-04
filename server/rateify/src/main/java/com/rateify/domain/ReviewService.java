package com.rateify.domain;


import com.rateify.data.AuditRepository;
import com.rateify.data.LikeRepository;
import com.rateify.data.ReviewRepository;
import com.rateify.model.Audit;
import com.rateify.model.AuditAction;
import com.rateify.model.Review;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class ReviewService {

    private final ReviewRepository reviewRepository;
    private final LikeRepository likeRepository;
    private final AuditRepository auditRepository;

    private final ValidationService<Review> validator = new ValidationService<>();

    public ReviewService(ReviewRepository reviewRepository, LikeRepository likeRepository, AuditRepository auditRepository) {
        this.reviewRepository = reviewRepository;
        this.likeRepository = likeRepository;
        this.auditRepository = auditRepository;
    }


    public List<Review> findAll() {
        return reviewRepository.findAll();
    }

    public Review findById(int reviewId) {
        return reviewRepository.findById(reviewId);
    }

    public Result<Review> add(Review review) {
        Result<Review> result = new Result<>();

        if (review.getReviewId() > 0) {
            result.addMessage("reviewId cannot be set for add operation", ResultType.INVALID);
            return result;
        }

        //validations api
        validator.validate(review, result);
        if (!result.isSuccess()) return result;

        //TODO: duplication check?
        dupCheck(review, result);
        if (!result.isSuccess()) {
            return result;
        }

        review = reviewRepository.add(review);
        result.setPayload(review);
        return  result;
    }


    public Result<Review> update(Review review) {
        Result<Review> result = new Result<>();

        if (review.getReviewId() <= 0){
            result.addMessage("reviewId must be set for update operation", ResultType.INVALID);
            return result;
        }

        //validations api
        validator.validate(review, result);
        if (!result.isSuccess()) return result;


        if(!reviewRepository.update(review)) {
            result.addMessage(String.format("reviewId: %d does not exist!", review.getReviewId()), ResultType.NOT_FOUND);
            return result;
        }

        //audit log
        auditLog(review);

        return result;
    }


    public boolean deleteById(int reviewId) {
        return reviewRepository.deleteById(reviewId);
    }


    //additional operations //TODO CLEAN UP CODE
//    public List<Review> getUserReviews(int userId) {
//        //get reviews made by user
//        return findAll().stream().filter(r -> r.getUserId() == userId).toList();
//    }

//    public List<Review> getUserLikedReviews(int userId) {
//        //get reviews made by user
//        return findAll().stream().filter(r -> r.getUserId() == userId).toList();
//    }


    //helper method
    private void dupCheck(Review review, Result<Review> result) {
        boolean exists = findAll().stream().anyMatch(r -> r.getUserId() == review.getUserId()
        && r.getMusicId() == review.getMusicId());

        if (exists) {
            result.addMessage("already reviewed this song");
        }
    }

    private void auditLog(Review review) {
        Audit audit = new Audit();
        audit.setReviewId(review.getReviewId());
        audit.setAuditedOn(LocalDateTime.now());
        audit.setUserId(review.getUserId());
        audit.setAction(AuditAction.EDIT);
        audit.setMessage(review.getMessage());
        auditRepository.add(audit);
    }

    private List<Review> addLikes(List<Review> reviews) {
        int likes;
        for (Review review : reviews) {
            likes = likeRepository.findByReviewId(review.getReviewId()).size();
            review.setLikes(likes);
        }
        return reviews;
    }
}
