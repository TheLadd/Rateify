package com.rateify.domain;

import com.rateify.data.ReviewRepository;
import com.rateify.model.Review;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.mock.mockito.MockBean;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
class ReviewServiceTest {

    @Autowired
    ReviewService service;

    @MockBean
    ReviewRepository repository;

    @Test
    void shouldFindAllReviews() {
        List<Review> reviews = new ArrayList<>();
        Review review = makeReview();
        reviews.add(review);

        Mockito.when(repository.findAll()).thenReturn(reviews);

        List<Review> actual = service.findAll();

        assertEquals(reviews.size(), actual.size());
    }

    @Test
    void ShouldFindReviewById() {
        Review mockReview = makeReview();

        Mockito.when(repository.findById(1)).thenReturn(mockReview);

        Review actual = service.findById(1);

        assertEquals(mockReview, actual);
        assertEquals(2, actual.getMusicId());
    }

    @Test
    void shouldAddValidReview() {
        Review review = makeReview();
        review.setReviewId(0);
        Review mockReview = makeReview();

        Mockito.when(repository.add(review)).thenReturn(mockReview);

        Result<Review> actual = service.add(review);
        assertTrue(actual.isSuccess());
        assertEquals(mockReview, actual.getPayload());
    }

    @Test
    void shouldNotAddInvalidReviewId() {
        Review review = makeReview();

        Mockito.when(repository.add(review)).thenReturn(review);

        Result<Review> actual = service.add(review);
        assertFalse(actual.isSuccess());
        assertEquals("reviewId cannot be set for add operation", actual.getErrorMessages().get(0));
    }

    @Test
    void shouldNotAddInvalidReviewRating() {
        Review review = makeReview();
        review.setReviewId(0);
        review.setRating(10);

        Mockito.when(repository.add(review)).thenReturn(review);

        Result<Review> actual = service.add(review);
        assertFalse(actual.isSuccess());
        assertEquals("Rating should be between 1 and 5", actual.getErrorMessages().get(0));
    }

    @Test
    void shouldNotAddDuplicateReview() {
        Review review = makeReview();
        review.setReviewId(0);
        Review mockReview = makeReview();

        List<Review> reviews = new ArrayList<>();
        reviews.add(mockReview);

        Mockito.when(repository.findAll()).thenReturn(reviews);
        Mockito.when(repository.add(review)).thenReturn(mockReview);

        Result<Review> actual = service.add(review);
        assertEquals("already reviewed this song", actual.getErrorMessages().get(0));
    }

    @Test
    void shouldUpdateValidReview() {
        Review review = makeReview();
        review.setMessage("Update review");

        Mockito.when(repository.update(review)).thenReturn(true);

        Result<Review> actual = service.update(review);

        assertTrue(actual.isSuccess());
    }

    @Test
    void shouldNotUpdateInvalidReviewId() {
        Review review = makeReview();
        review.setReviewId(0);

        Mockito.when(repository.update(review)).thenReturn(false);

        Result<Review> actual = service.update(review);

        assertFalse(actual.isSuccess());
        assertEquals("reviewId must be set for update operation", actual.getErrorMessages().get(0));
    }

    @Test
    void shouldNotUpdateInvalidReviewRating() {
        Review review = makeReview();
        review.setRating(20);

        Mockito.when(repository.update(review)).thenReturn(false);

        Result<Review> actual = service.update(review);

        assertFalse(actual.isSuccess());
        assertEquals("Rating should be between 1 and 5", actual.getErrorMessages().get(0));
    }

    @Test
    void shouldNotUpdateUnknownReview() {
        Review review = makeReview();
        review.setReviewId(5);
        Review mockReview = makeReview();

        List<Review> reviews = new ArrayList<>();
        reviews.add(mockReview);

        Mockito.when(repository.findAll()).thenReturn(reviews);
        Mockito.when(repository.update(review)).thenReturn(false);

        Result<Review> actual = service.update(review);

        assertFalse(actual.isSuccess());
        assertEquals("reviewId: 5 does not exist!", actual.getErrorMessages().get(0));
    }

    @Test
    void delete() {
        Mockito.when(repository.deleteById(1)).thenReturn(true);
        boolean actual = service.deleteById(1);
        assertTrue(actual);

        Mockito.when(repository.deleteById(5)).thenReturn(false);
        actual = service.deleteById(5);
        assertFalse(actual);
    }

    Review makeReview() {
        Review review = new Review();
        review.setReviewId(1);
        review.setRating(4);
        review.setMessage("testing review service");
        review.setUserId(1);
        review.setLikes(50);
        review.setPostedOn(LocalDateTime.now());
        review.setMusicId(2);

        return review;
    }
}