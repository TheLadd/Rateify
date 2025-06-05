package com.rateify.data;

import com.rateify.model.Like;

import java.util.List;
import java.util.Map;

public interface LikeRepository {

    List<Like> findAll();

    List<Like> findByUserId(int userId);
    List<Like> findByReviewId(int reviewId);
    Like add(Like like);

//    boolean update(Like like); // not needed

    boolean deleteByUserId(int userId);
    boolean deleteByReviewId(int reviewId);
    boolean deleteByUserAndReviewId(int userId, int reviewId);
    int countByReviewId(int reviewId);
    Map<Integer, Integer> countByReviewIds(List<Integer> reviewIds);
}
