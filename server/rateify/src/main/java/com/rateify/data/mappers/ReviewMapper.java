package com.rateify.data.mappers;

import com.rateify.model.Review;
import org.springframework.jdbc.core.RowMapper;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class ReviewMapper implements RowMapper<Review> {
    @Override
//    public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
    public Review mapRow(ResultSet rs, int rowNum) throws SQLException {
        Review review = new Review();
        review.setReviewId(rs.getInt("review_id"));
        review.setUserId(rs.getInt("user_id"));
        review.setMusicId(rs.getInt("music_id"));
        review.setRating(rs.getInt("rating"));
        review.setMessage(rs.getString("message"));
        review.setPostedOn(rs.getTimestamp("posted_on").toLocalDateTime());
        return review;
    }
}
