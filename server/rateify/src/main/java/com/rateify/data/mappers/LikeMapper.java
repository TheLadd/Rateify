package com.rateify.data.mappers;

import com.rateify.model.Like;
import org.springframework.jdbc.core.RowMapper;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class LikeMapper implements RowMapper<Like> {
    @Override
    public Like mapRow(ResultSet rs, int rowNum) throws SQLException {
        Like like = new Like();
        like.setUserId(rs.getInt("user_id"));
        like.setReviewId(rs.getInt("review_id"));
        like.setLikedOn(LocalDateTime.parse(rs.getDate("liked_on").toString(), DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss")));
        return like;
    }
}
