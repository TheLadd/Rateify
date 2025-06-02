package com.rateify.domain;


import com.rateify.data.LikeRepository;
import com.rateify.data.ReviewJdbcRepository;
import com.rateify.data.ReviewRepository;
import org.springframework.stereotype.Service;

@Service
public class ReviewService {

    private final ReviewRepository reviewRepository;
    private final LikeRepository likeRepository;

    public ReviewService(ReviewRepository reviewRepository, LikeRepository likeRepository) {
        this.reviewRepository = reviewRepository;
        this.likeRepository = likeRepository;
    }
}
