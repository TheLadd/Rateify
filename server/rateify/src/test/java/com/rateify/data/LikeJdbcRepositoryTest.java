package com.rateify.data;

import com.rateify.model.Like;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.time.LocalDateTime;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
class LikeJdbcRepositoryTest {

    @Autowired
    LikeJdbcRepository repository;

    @Autowired
    KnownGoodState knownGoodState;

    @BeforeEach
    void setUp(){knownGoodState.set();}

    @Test
    void findAll() {
        List<Like> likes = repository.findAll();
        assertNotNull(likes);
        assertTrue(likes.size() >= 3 && likes.size() <= 10);
    }

    @Test
    void findByUserId() {
        List<Like> likes = repository.findByUserId(1);

        assertEquals(LocalDateTime.of(2025,06,02,01,01,01), likes.get(0).getLikedOn());
    }

    @Test
    void findByReviewId() {
        List<Like> likes = repository.findByReviewId(2);

        assertEquals(3, likes.size());
    }

    @Test
    void shouldAddLike() {
        Like like = new Like();
        like.setLikedOn(LocalDateTime.now());
        like.setUserId(2);
        like.setReviewId(1);

        like = repository.add(like);

        assertNotNull(like);
        assertEquals(3, repository.findByUserId(2).size());
    }

    @Test
    void deleteByUserId() {
        Like like = new Like();
        like.setLikedOn(LocalDateTime.now());
        like.setUserId(4);
        like.setReviewId(1);

        like = repository.add(like);
        assertNotNull(like);
        assertTrue(repository.deleteByUserId(like.getUserId()));
        assertFalse(repository.deleteByUserId(like.getUserId()));
    }

    @Test
    void deleteByReviewId() {
        assertTrue(repository.deleteByReviewId(1));
        assertFalse(repository.deleteByReviewId(1));
    }

    @Test
    void deleteByUserAndReviewId() {
        assertTrue(repository.deleteByUserAndReviewId(3, 2));
        assertFalse(repository.deleteByUserAndReviewId(3, 2));
    }
}