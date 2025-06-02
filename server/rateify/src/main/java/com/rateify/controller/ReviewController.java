package com.rateify.controller;

import com.rateify.data.LikeRepository;
import com.rateify.data.ReviewRepository;
import com.rateify.domain.Result;
import com.rateify.domain.ResultType;
import com.rateify.domain.ReviewService;
import com.rateify.model.Review;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@CrossOrigin(origins = {})  // TODO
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
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }

        return new ResponseEntity<>(review, HttpStatus.OK);
    }

    @PostMapping
    public ResponseEntity<?> add(@RequestBody Review review) {
        Result<Review> result = reviewService.add(review);

        if (!result.isSuccess()) {
            if (result.getType() == ResultType.INVALID) {
                return new ResponseEntity<>(result.getErrorMessages(), HttpStatus.BAD_REQUEST);
            }
        }

        return new ResponseEntity<>(result.getPayload(), HttpStatus.CREATED);
    }

    @PutMapping("/{reviewId}")
    public ResponseEntity<?> update(@RequestBody Review review, @PathVariable int reviewId) {
        if (review.getReviewId() != reviewId) {
            return new ResponseEntity<>(HttpStatus.CONFLICT);
        }

        Result<Review> result = reviewService.update(review);
        if (!result.isSuccess()) {
            if (result.getType() == ResultType.INVALID) {
                return new ResponseEntity<>(result.getErrorMessages(), HttpStatus.BAD_REQUEST);
            }
            if (result.getType() == ResultType.NOT_FOUND) {
                return new ResponseEntity<>(HttpStatus.NOT_FOUND);
            }
        }
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }

    @DeleteMapping("/{reviewId}")
    public ResponseEntity<?> delete(@PathVariable int reviewId) {
        if (!reviewService.delete(reviewId)) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }
}
