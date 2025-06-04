package com.rateify.data;

import com.rateify.model.Review;

import java.util.List;

public interface ReviewRepository {

    List<Review> findAll();

    Review findById(int reviewId);
    Review add(Review review);

    boolean update(Review review);

    boolean deleteById(int reviewId);

//    //additional functions
//    List<Review> likedReviews(int userId);
}
