package com.rateify.data;

import com.rateify.data.mappers.ReviewMapper;
import com.rateify.data.mappers.UserMapper;
import com.rateify.model.Like;
import com.rateify.model.Review;
import com.rateify.model.User;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.support.GeneratedKeyHolder;
import org.springframework.jdbc.support.KeyHolder;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.sql.PreparedStatement;
import java.sql.Statement;
import java.util.List;

@Repository
public class UserJdbcRepository implements UserRepository {

    private final JdbcTemplate jdbcTemplate;

    public UserJdbcRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }
    @Override
    @Transactional
    public List<User> findAll() {
        final String sql = "select user_id, spotify_id, username, password_hash, spotify_refresh_token, first_name," +
                "last_name, email, phone, isAdmin " +
                "from user limit 1000;";

        List<User> users =  jdbcTemplate.query(sql, new UserMapper());
        if (users.size() > 0) {
            for (User user : users) {
                addLikedReviews(user);
            }
        }
        return users;
    }

    @Override
    @Transactional
    public User findById(int userId) {
        final String sql = "select user_id, spotify_id, username, password_hash, spotify_refresh_token, first_name," +
                "last_name, email, phone, isAdmin " +
                "from user where user_id = ?;";

        User user = jdbcTemplate.query(sql, new UserMapper(), userId).stream()
                .findFirst().orElse(null);

        if (user != null) {
            addLikedReviews(user);
        }
        return user;
    }

    @Override
    public User findByUserName(String username) {
        final String sql = "select user_id, spotify_id, username, password_hash, spotify_refresh_token, first_name," +
                "last_name, email, phone, isAdmin " +
                "from user where username = ?;";

        return jdbcTemplate.query(sql, new UserMapper(), username).stream()
                .findFirst().orElse(null);
    }

    @Override
    public User add(User user) {
        final String sql = "insert into user (spotify_id, username, password_hash, spotify_refresh_token, first_name, last_name, email, phone, isAdmin)" +
                " values (?,?,?,?,?,?,?,?,?);";

        KeyHolder keyHolder = new GeneratedKeyHolder();
        int rowsAffected = jdbcTemplate.update( con -> {
            PreparedStatement ps = con.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);
            ps.setString(1, user.getSpotifyUserId());
            ps.setString(2, user.getUsername());
            ps.setString(3, user.getPasswordHash());
            ps.setString(4, user.getSpotifyRefreshToken());
            ps.setString(5, user.getFirstName());
            ps.setString(6, user.getLastName());
            ps.setString(7, user.getEmail());
            ps.setString(8, user.getPhone());
            ps.setBoolean(9, user.isAdmin());

            return ps;
        }, keyHolder);

        if (rowsAffected <= 0) return null;

        //set userId to auto generated id(primary key)
        user.setUserId(keyHolder.getKey().intValue());
        return user;
    }

    @Override
    public boolean update(User user) {
        final String sql = "update user set " +
                "spotify_id = ?, " +
                "username = ?, " +
                "password_hash = ?, " +
                "spotify_refresh_token = ?, " +
                "first_name = ?, " +
                "last_name = ?, " +
                "email = ?, " +
                "phone = ?, " +
                "isAdmin = ? " +
                "where user_id = ?;";

        return jdbcTemplate.update(sql,
                user.getSpotifyUserId(),
                user.getUsername(),
                user.getPasswordHash(),
                user.getSpotifyRefreshToken(),
                user.getFirstName(),
                user.getLastName(),
                user.getEmail(),
                user.getPhone(),
                user.isAdmin(), user.getUserId()) > 0;
    }

    @Override
    @Transactional
    public boolean deleteById(int userId) {
        jdbcTemplate.update("delete from audit where user_id = ?;", userId); // delete audit first

        jdbcTemplate.update("delete from `like` where user_id = ?;", userId); // delete user likes, likes for other users reviews

        jdbcTemplate.update("delete l from `like` l " +
                "inner join ( " +
                "select r.review_id from review r " +
                "inner join user u on r.user_id = u.user_id " +
                "where u.user_id = ? " +
                ") c on l.review_id = c.review_id;", userId); // delete user posted review associated likes from other users

        jdbcTemplate.update("delete rg from review_tag rg " +
                "inner join review r on r.review_id = rg.review_id " +
                "inner join user u on u.user_id = r.user_id " +
                "where u.user_id = ?;", userId); // review tag

        jdbcTemplate.update("delete from review where user_id = ?;", userId); // review

        return jdbcTemplate.update("delete from user where user_id = ?;", userId) > 0;

    }

    //helper operations

    private void addLikedReviews(User user) {
        final String sql = "select r.review_id, r.user_id, r.music_id, r.rating, r.message, r.posted_on " +
                "from review r " +
                "inner join `like` l on r.review_id = l.review_id " +
                "inner join user u on l.user_id = u.user_id " +
                "where u.user_id = ?;";

        List<Review> likedReviews = jdbcTemplate.query(sql, new ReviewMapper(), user.getUserId());

        user.setLikedReviews(likedReviews);
    }
}
