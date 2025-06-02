package com.rateify.controller;

import com.rateify.data.LikeRepository;
import com.rateify.data.ReviewRepository;
import com.rateify.domain.Result;
import com.rateify.domain.ResultType;
import com.rateify.model.Review;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@CrossOrigin(origins = {})  // TODO
@RequestMapping("/api/review")
public class ReviewController {
    private ReviewRepository reviewRepository;

    // Handle "likes" and "follows" through UserService?
    // private LikeRepository likeRepository;

    @GetMapping
    public List<Review> findAll() {
        return reviewRepository.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> findById(@PathVariable int reviewId) {
        Result<Review> result = reviewRepository.findById(reviewId);

        if (result.getType() == ResultType.NOT_FOUND) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }

        return new ResponseEntity<>(result.getPayload(), HttpStatus.OK);
    }

    @PostMapping
    public ResponseEntity<?> add(@RequestBody Review review) {
        Result<Review> result = reviewRepository.add(review);

        if (!result.isSuccess()) {
            if (result.getType() == ResultType.INVALID) {
                return new ResponseEntity<>(result.getErrorMessages(), HttpStatus.BAD_REQUEST);
            }
        }

        return new ResponseEntity<>(result.getPayload(), HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> update(@RequestBody Review review, @PathVariable int reviewId) {
        if (review.getReviewId() != reviewId) {
            return new ResponseEntity<>(HttpStatus.CONFLICT);
        }

        Result<Review> result = reviewRepository.update(review);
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

    @DeleteMapping("/{id}")
    public ResponseEntity<?> delete(@PathVariable int reviewId) {
        if (!reviewRepository.deleteById(reviewId)) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }
}
