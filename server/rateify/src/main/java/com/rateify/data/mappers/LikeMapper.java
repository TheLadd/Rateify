package com.rateify.data.mappers;

import com.rateify.model.Like;
import org.springframework.jdbc.core.RowMapper;

import java.sql.ResultSet;
import java.sql.SQLException;


public class LikeMapper implements RowMapper<Like> {
    @Override
    public Like mapRow(ResultSet rs, int rowNum) throws SQLException {
        Like like = new Like();
        like.setUserId(rs.getInt("user_id"));
        like.setReviewId(rs.getInt("review_id"));
        like.setLikedOn(rs.getTimestamp("liked_at").toLocalDateTime());
        return like;
    }
}
