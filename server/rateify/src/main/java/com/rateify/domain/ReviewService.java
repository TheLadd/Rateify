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
        return findAll().stream().filter(review -> review.getReviewId() == reviewId).findFirst().orElse(null);
    }

    public Result<Review> add(Review review) {
        Result<Review> result = new Result<>();

        if (review.getReviewId() > 0) {
            result.addMessage("reviewId cannot be set for add operation", ResultType.INVALID);
            return result;
        }

        //TODO: add validation block

        validator.validate(review, result);
        if (!result.isSuccess()) return result;

        //TODO: duplication check?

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

        //TODO: validations block
        validator.validate(review, result);
        if (!result.isSuccess()) return result;


        if(!reviewRepository.update(review)) {
            result.addMessage(String.format("reviewId: % does not exist!", review.getReviewId()), ResultType.NOT_FOUND);
            return result;
        }

        result.setPayload(review);
        return result;
    }

    public boolean delete(int reviewId) {
        return reviewRepository.deleteById(reviewId);
    }


//    helper method validate
//    public static Result<Review> validate(Review review, Result<Review> result) {
//        ValidatorFactory factory = Validation.buildDefaultValidatorFactory();
//        Validator validator = factory.getValidator();
//
//        Set<ConstraintViolation<Review>> violations = validator.validate(review);
//
//        if (!violations.isEmpty()) {
//            for (ConstraintViolation<Review> violation : violations) {
//                result.addMessage(violation.getMessage(), ResultType.INVALID);
//            }
//        }
//        return result;
//    }
}
