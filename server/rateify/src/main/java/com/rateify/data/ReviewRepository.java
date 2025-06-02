package com.rateify.data;

import com.rateify.domain.Result;
import com.rateify.model.Review;

import java.util.List;

public interface ReviewRepository {

    List<Review> findAll();

    Result<Review> findById(int reviewId);
    Result<Review> add(Review review);

    Result<Review> update(Review review);

    boolean deleteById(int reviewId);
}
