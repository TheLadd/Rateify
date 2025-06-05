package com.rateify.data;

import com.rateify.data.mappers.LikeMapper;
import com.rateify.model.Like;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.sql.PreparedStatement;
import java.sql.Timestamp;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Repository
public class LikeJdbcRepository implements LikeRepository{

    private final JdbcTemplate jdbcTemplate;

    public LikeJdbcRepository(JdbcTemplate jdbcTemplate){
        this.jdbcTemplate = jdbcTemplate;
    }
    @Override
    public List<Like> findAll() {
        final String sql = "select user_id, review_id, liked_at from `like` limit 1000;";

        return jdbcTemplate.query(sql, new LikeMapper());
    }

    @Override
    public List<Like> findByUserId(int userId) {
        final String sql = "select user_id, review_id, liked_at from `like` " +
                "where user_id = ?;";

        return jdbcTemplate.query(sql, new LikeMapper(), userId);
    }

    @Override
    public List<Like> findByReviewId(int reviewId) {
        final String sql = "select user_id, review_id, liked_at from `like` " +
                "where review_id = ?;";

        return jdbcTemplate.query(sql, new LikeMapper(), reviewId);
    }

    @Override
    public Like add(Like like) {
        final String sql = "insert into `like` (user_id, review_id, liked_at) " +
                "values (?,?,?);";
        int rowsAffected = jdbcTemplate.update(con -> {
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, like.getUserId());
            ps.setInt(2, like.getReviewId());
            ps.setTimestamp(3, Timestamp.valueOf(like.getLikedOn()));
            return ps;
        });
        if (rowsAffected <= 0) return null;

        return like;
    }

    @Override
    public boolean deleteByUserId(int userId) {
        return jdbcTemplate.update("delete from `like` where user_id = ?;", userId) > 0;
    }

    @Override
    public boolean deleteByReviewId(int reviewId) {
        return jdbcTemplate.update("delete from `like` where review_id = ?;", reviewId) > 0;
    }

    @Override
    public boolean deleteByUserAndReviewId(int userId, int reviewId) {
        return jdbcTemplate.update("delete from `like` where user_id = ? AND review_id = ?;", userId, reviewId) > 0;
    }

    // single count method
    @Override
    public int countByReviewId(int reviewId) {
        final String sql = "select count(*) from `like` where review_id = ?;";
        Integer count = jdbcTemplate.queryForObject(sql, Integer.class, reviewId);
        return count != null ? count : 0;
    }

    // batch count method
    @Override
    public Map<Integer, Integer> countByReviewIds(List<Integer> reviewIds) {
        if (reviewIds == null || reviewIds.isEmpty()) {
            return Map.of();
        }

        final String sql = String.format(
                "select review_id, count(*) as like_count from `like` where review_id in (%s) group by review_id",
                reviewIds.stream().map(id -> "?").collect(Collectors.joining(","))
        );

        List<Map<String, Object>> rows = jdbcTemplate.queryForList(sql, reviewIds.toArray());

        return rows.stream().collect(Collectors.toMap(
                row -> (Integer) row.get("review_id"),
                row -> ((Long) row.get("like_count")).intValue()
        ));
    }

}
