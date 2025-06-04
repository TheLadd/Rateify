package com.rateify.data.mappers;

import com.rateify.model.TagReview;
import org.springframework.jdbc.core.RowMapper;

import java.sql.ResultSet;
import java.sql.SQLException;

public class TagReviewMapper implements RowMapper<TagReview> {
    @Override
    public TagReview mapRow(ResultSet rs, int rowNum) throws SQLException {
        TagReview tagReview = new TagReview();
        tagReview.setReviewId(rs.getInt("review_id"));
        tagReview.setTagId(rs.getInt("tag_id"));
        return tagReview;
    }
}
