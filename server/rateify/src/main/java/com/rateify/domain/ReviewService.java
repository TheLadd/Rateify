package com.rateify.domain;


import com.rateify.data.LikeRepository;
import com.rateify.data.ReviewJdbcRepository;
import com.rateify.data.ReviewRepository;
import com.rateify.model.Review;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ReviewService {

    private final ReviewRepository reviewRepository;
    private final LikeRepository likeRepository;

    public ReviewService(ReviewRepository reviewRepository, LikeRepository likeRepository) {
        this.reviewRepository = reviewRepository;
        this.likeRepository = likeRepository;
    }


    public List<Review> findAll() {
        return reviewRepository.findAll();
    }

    public Review findById(int reviewId) {
        return findAll().stream().filter(review -> review.getReviewId() == reviewId).findFirst().orElse(null);
    }

    public Result<Review> add(Review review) {
        Result<Review> result = new Result<>();

        if (review.getReviewId() > 0) {
            result.addMessage("id must not be set for add operation");
            return result;
        }

        //TODO: add validation block

        reviewRepository.add(review);
        if (!result.isSuccess()){
            return result;
        }
        result.setPayload(review);
        return  result;
    }


    public Result<Review> update(Review review) {
        Result<Review> result = new Result<>();

        if (review.getReviewId() <= 0){
            result.addMessage("reviewId must be set for update operation");
            return result;
        }

        //TODO: validations block


        if(!reviewRepository.update(review)) {
            result.addMessage("reviewId: not found");
            return result;
        }

        result.setPayload(review);
        return result;
    }

    public boolean delete(int reviewId) {
        return reviewRepository.deleteById(reviewId);
    }
}
