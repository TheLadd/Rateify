package com.rateify.domain;

import com.rateify.data.LikeRepository;
import com.rateify.model.Like;
import org.springframework.dao.DuplicateKeyException;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

@Service
public class LikeService {

    private final LikeRepository likeRepository;
    final ValidationService<Like> validator = new ValidationService<>();
    private final JdbcTemplate jdbcTemplate;

    public LikeService(LikeRepository likeRepository, JdbcTemplate jdbcTemplate) {
        this.likeRepository = likeRepository;
        this.jdbcTemplate = jdbcTemplate;
    }

    public Result<Like> add(Like like) {
        Result<Like> result = new Result<>();

        // Validation here if needed
        validator.validate(like, result);
        if (!result.isSuccess()) return result;

        // Pre-check if user already liked this review
        String sql = "SELECT COUNT(*) FROM `like` WHERE user_id = ? AND review_id = ?";
        Integer count = jdbcTemplate.queryForObject(sql, Integer.class, like.getUserId(), like.getReviewId());
        if (count != null && count > 0) {
            result.addMessage("You have already liked this review", ResultType.INVALID);
            return result;
        }

        // Proceed with insert
        Like saved = null;
        try {
            saved = likeRepository.add(like);
        } catch (DuplicateKeyException e) {
            // Handle race condition when two requests insert same like at same time
            result.addMessage("You have already liked this review", ResultType.INVALID);
            return result;
        }

        if (saved == null) {
            result.addMessage("Failed to save like", ResultType.INVALID);
            return result;
        }

        result.setPayload(saved);
        return result;
    }


    public boolean deleteLike(Like like) {
        return likeRepository.deleteByUserAndReviewId(like.getUserId(), like.getReviewId());
    }

    public int countLikesByReviewId(int reviewId) {
        return likeRepository.countByReviewId(reviewId);
    }

    public Map<Integer, Integer> countLikesByReviewIds(List<Integer> reviewIds) {
        return likeRepository.countByReviewIds(reviewIds);
    }
}