package com.rateify.data;

import com.rateify.data.mappers.ReviewMapper;
import com.rateify.domain.Result;
import com.rateify.model.Review;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class ReviewJdbcRepository implements ReviewRepository{
    private final JdbcTemplate jdbcTemplate;

    public ReviewJdbcRepository(JdbcTemplate jdbcTemplate){
        this.jdbcTemplate = jdbcTemplate;
    }
    @Override
    public List<Review> findAll() {
        final String sql = "select review_id, user_id, music_id, rating, message, posted_on" +
                "from review limit 1000;";

        return jdbcTemplate.query(sql, new ReviewMapper());
    }

    @Override
    public Result<Review> findById(int reviewId) {
        return null;
    }

    @Override
    public Result<Review> add(Review review) {
        return null;
    }

    @Override
    public Result<Review> update(Review review) {
        return null;
    }

    @Override
    public boolean deleteById(int reviewId) {
        return false;
    }
}
