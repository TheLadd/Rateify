package com.rateify.data;

import com.rateify.data.mappers.LikeMapper;
import com.rateify.data.mappers.ReviewMapper;
import com.rateify.data.mappers.TagMapper;
import com.rateify.model.Review;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.support.GeneratedKeyHolder;
import org.springframework.jdbc.support.KeyHolder;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.sql.PreparedStatement;
import java.sql.Statement;
import java.sql.Timestamp;
import java.util.List;

@Repository
public class ReviewJdbcRepository implements ReviewRepository{
    private final JdbcTemplate jdbcTemplate;

    public ReviewJdbcRepository(JdbcTemplate jdbcTemplate){
        this.jdbcTemplate = jdbcTemplate;
    }
    @Override
    @Transactional
    public List<Review> findAll() {
        final String sql = "select review_id, user_id, music_id, rating, message, posted_on " +
                "from review limit 1000;";

        List<Review> reviews = jdbcTemplate.query(sql, new ReviewMapper());

        //add tags and likes
        if (reviews.size() > 0) {
            for (Review review : reviews){
                addTags(review);
                addLikes(review);
            }
        }

        return reviews;
    }

    @Override
    @Transactional
    public Review findById(int reviewId) {
        final String sql = "select review_id, user_id, music_id, rating, message, posted_on " +
                "from review where review_id = ?;";

        Review review =  jdbcTemplate.query(sql, new ReviewMapper(), reviewId).stream()
                .findFirst().orElse(null);

        if (review != null){
            addLikes(review);
            addTags(review);
        }

        return review;
    }

    @Override
    public Review add(Review review) {
        final String sql = "insert into review (user_id, music_id, rating, message, posted_on)" +
                " values (?,?,?,?,?);";

        KeyHolder keyHolder = new GeneratedKeyHolder();
        int rowsAffected = jdbcTemplate.update(con -> {
            PreparedStatement ps = con.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);
            ps.setInt(1, review.getUserId());
            ps.setInt(2, review.getMusicId());
            ps.setInt(3, review.getRating());
            ps.setString(4, review.getMessage());
            ps.setTimestamp(5, Timestamp.valueOf(review.getPostedOn()));
            return ps;
        }, keyHolder);

        if (rowsAffected <= 0) return null;

        review.setReviewId(keyHolder.getKey().intValue());
        return review;
    }

    @Override
    public boolean update(Review review) {
        final String sql = "update review set " +
                "rating = ?, " +
                "message = ?, " +
                "posted_on = ? " +
                "where review_id = ?;";

        return jdbcTemplate.update(sql,
                review.getRating(),
                review.getMessage(),
                Timestamp.valueOf(review.getPostedOn()), review.getReviewId()) > 0;
    }

    @Override
    @Transactional
    public boolean deleteById(int reviewId) {
        //delete references before deleting review record
        jdbcTemplate.update("delete from audit where review_id = ?;", reviewId);
        jdbcTemplate.update("delete from `like` where review_id = ?;", reviewId);
        jdbcTemplate.update("delete from review_tag where review_id = ?;", reviewId);

        return jdbcTemplate.update("delete from review where review_id = ?;", reviewId) > 0;
    }

//    @Override//TODO: CLEAN UP
//    public List<Review> likedReviews(int userId) {
//        final String sql = "select review_id, user_id, music_id, rating, message, posted_on " +
//                "from review " +
//                "inner join `like` l on l.review_id = review.review_id " +
//                "inner join user u on l.user_id = u.user_id " +
//                "where u.user_id = ?;";
//
//        return jdbcTemplate.query(sql, new ReviewMapper(), userId);
//    }

    //helper operations
    private void addLikes(Review review) {
        final String sql = "select user_id, review_id, liked_at from `like` where review_id = ?;";

        var likes = jdbcTemplate.query(sql, new LikeMapper(), review.getReviewId());
        review.setLikes(likes.size());
    }

    private void addTags(Review review) {
        final String sql = "select t.tag_id, t.name from tag t " +
                "inner join review_tag rg on rg.tag_id = t.tag_id " +
                "inner join review r on r.review_id = rg.review_id " +
                "where r.review_id = ?;";

        var tags = jdbcTemplate.query(sql, new TagMapper(), review.getReviewId());
        review.setTags(tags);
    }
}
