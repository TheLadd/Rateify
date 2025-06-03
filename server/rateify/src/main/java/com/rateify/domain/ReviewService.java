package com.rateify.domain;


import com.rateify.data.LikeRepository;
import com.rateify.data.ReviewJdbcRepository;
import com.rateify.data.ReviewRepository;
import com.rateify.model.Review;
import org.springframework.stereotype.Service;


import java.util.List;
import java.util.Set;

@Service
public class ReviewService {

    private final ReviewRepository reviewRepository;

    private final ValidationService<Review> validator = new ValidationService<>();

    public ReviewService(ReviewRepository reviewRepository) {
        this.reviewRepository = reviewRepository;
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
        validate(review, result);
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

        return result;
    }

    public boolean deleteById(int reviewId) {
        return reviewRepository.deleteById(reviewId);
    }



    //helper method
    private void validate(Review review, Result<Review> result) {
        boolean exists = findAll().stream().anyMatch(r -> r.getUserId() == review.getUserId()
        && r.getMusicId() == review.getMusicId());

        if (exists) {
            result.addMessage("already reviewed this song");
        }
    }
}
