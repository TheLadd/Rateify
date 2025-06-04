package com.rateify.controller;

import com.rateify.domain.Result;
import com.rateify.domain.ResultType;
import com.rateify.domain.ReviewService;
import com.rateify.model.Review;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@CrossOrigin(origins = {"http://localhost:3000"})  // TODO
@RequestMapping("/api/review")
public class ReviewController {
    private final ReviewService reviewService;

    public ReviewController(ReviewService reviewService) {
        this.reviewService = reviewService;
    }

    @GetMapping
    public List<Review> findAll() {
        return reviewService.findAll();
    }

    @GetMapping("/{reviewId}")
    public ResponseEntity<?> findById(@PathVariable int reviewId) {
        Review review = reviewService.findById(reviewId);
        if (review == null) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND); //TODO not found needed?
        }
        return new ResponseEntity<>(review, HttpStatus.OK);
    }

    @PostMapping
    public ResponseEntity<?> add(@RequestBody Review review) {
        Result<Review> result = reviewService.add(review);
//        if (result.getResultType() == ResultType.INVALID) {//TODO CLEAN UP CODE
//            return new ResponseEntity<>(result.getErrorMessages(), HttpStatus.BAD_REQUEST);
//        }

        return result.isSuccess() ? new ResponseEntity<>(result.getPayload(), HttpStatus.CREATED) : ErrorResponse.build(result);
    }

    @PutMapping("/{reviewId}")
    public ResponseEntity<?> update(@RequestBody Review review, @PathVariable int reviewId) {
        if (review.getReviewId() != reviewId) {
            return new ResponseEntity<>(HttpStatus.CONFLICT);
        }

        Result<Review> result = reviewService.update(review);
//        if (result.getResultType() == ResultType.INVALID) { //TODO CLEAN UP CODE
//            return new ResponseEntity<>(result.getErrorMessages(), HttpStatus.BAD_REQUEST);
//        }
//        if (result.getResultType() == ResultType.NOT_FOUND) {
//            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
//        }

        return result.isSuccess() ? new ResponseEntity<>(HttpStatus.NO_CONTENT) : ErrorResponse.build(result);
    }

    @DeleteMapping("/{reviewId}")
    public ResponseEntity<?> delete(@PathVariable int reviewId) {
        if (!reviewService.deleteById(reviewId)) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }
}
