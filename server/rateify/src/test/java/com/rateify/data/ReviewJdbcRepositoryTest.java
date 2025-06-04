package com.rateify.data;

import com.rateify.model.Review;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.time.LocalDateTime;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
class ReviewJdbcRepositoryTest {

    @Autowired
    ReviewRepository repository;

    @Autowired
    KnownGoodState knownGoodState;

    @BeforeEach
    void setUp(){knownGoodState.set();}

    @Test
    void shouldFindAll() {
        List<Review> reviews = repository.findAll();

        assertNotNull(reviews);
        assertTrue(reviews.size() >= 2 && reviews.size() <= 5); //to accommodate add, delete operations
    }

    @Test
    void shouldFindReviewById() {
        Review review = repository.findById(2);
        assertEquals(3,review.getRating());
        assertEquals("Solid song! Love it!", review.getMessage());
        assertEquals(3, review.getLikes());
    }

    @Test
    void shouldAddReview() {
        Review review = new Review();
        review.setRating(5);
        review.setPostedOn(LocalDateTime.now());
        review.setMessage("Test add review");
        review.setMusicId(1);
        review.setUserId(3);

        review = repository.add(review);

        assertNotNull(review);
        assertTrue(review.getReviewId() > 0); //id will fluctuate since there is no order for the test runs
    }

    @Test
    void shouldUpdateReview() {
        Review review = repository.findById(3);
        review.setMessage(review.getMessage() + " and Test update review");
        review.setRating(4);
        review.setPostedOn(LocalDateTime.now());

        assertTrue(repository.update(review));

        assertEquals(4, review.getRating());
    }

    @Test
    void deleteById() {
        Review review = new Review();
        review.setRating(1);
        review.setPostedOn(LocalDateTime.now());
        review.setMessage("Test delete review");
        review.setMusicId(1);
        review.setUserId(2);

        review = repository.add(review);

        assertNotNull(review);

        assertTrue(repository.deleteById(review.getReviewId()));
        assertFalse(repository.deleteById(review.getReviewId()));

    }
}