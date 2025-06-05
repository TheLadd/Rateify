package com.rateify.controller;

import com.rateify.domain.LikeService;
import com.rateify.domain.Result;
import com.rateify.model.Like;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@CrossOrigin(origins = "*")  // TODO
@RequestMapping("/api/like")
public class LikeController {

    private final LikeService likeService;

    public LikeController(LikeService likeService) {
        this.likeService = likeService;
    }

    @PostMapping
    public ResponseEntity<?> addLike(@RequestBody Like like) {
        Result<Like> result = likeService.add(like);

        if (!result.isSuccess()) {
            return ResponseEntity.badRequest().body(result.getErrorMessages());
        }

        return new ResponseEntity<>(result.getPayload(), HttpStatus.CREATED);
    }

    @DeleteMapping
    public ResponseEntity<?> deleteLike(@RequestBody Like like) {
        return likeService.deleteLike(like) ? new ResponseEntity<>(HttpStatus.NO_CONTENT) : new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }

    @GetMapping("/count/{reviewId}")
    public ResponseEntity<Integer> getLikeCount(@PathVariable int reviewId) {
        int count = likeService.countLikesByReviewId(reviewId);
        return ResponseEntity.ok(count);
    }

    @GetMapping("/counts")
    public ResponseEntity<Map<Integer, Integer>> getLikesCounts(@RequestParam List<Integer> reviewIds) {
        Map<Integer, Integer> counts = likeService.countLikesByReviewIds(reviewIds);
        return ResponseEntity.ok(counts);
    }
}