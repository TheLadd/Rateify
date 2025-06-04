package com.rateify.data;

import com.rateify.data.mappers.TagReviewMapper;
import com.rateify.model.TagReview;
import org.springframework.jdbc.core.JdbcTemplate;

import java.sql.PreparedStatement;
import java.util.List;

public class ReviewTagJdbcRepository implements ReviewTagRepository {

    private final JdbcTemplate jdbcTemplate;

    public ReviewTagJdbcRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }


    @Override
    public List<TagReview> findAll() {
        final String sql = "select review_id, tag_id from review_tag;";

        return jdbcTemplate.query(sql, new TagReviewMapper());
    }

    @Override
    public TagReview addTagReview(TagReview tagReview) {
        final String sql = "insert into review_tag (review_id, tag_id) " +
                "values (?,?);";

        int rowsAffected = jdbcTemplate.update(con -> {
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, tagReview.getReviewId());
            ps.setInt(2, tagReview.getTagId());
            return ps;
        });

        if (rowsAffected <= 0) return null;
        return tagReview;
    }

    @Override
    public boolean deleteTagReviewWithReviewId(int reviewId) {
        return jdbcTemplate.update("delete from review_tag where review_id = ?;", reviewId) > 0;
    }

    @Override
    public boolean deleteTagReviewWithTagId(int tagId) {
        return jdbcTemplate.update("delete from review_tag where tag_id = ?;", tagId) > 0;
    }
}
