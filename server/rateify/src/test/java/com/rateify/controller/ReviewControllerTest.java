package com.rateify.controller;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import com.rateify.domain.Result;
import com.rateify.domain.ResultType;
import com.rateify.domain.ReviewService;
import com.rateify.model.Review;
import com.rateify.model.Tag;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.web.bind.annotation.RequestMapping;

import java.text.SimpleDateFormat;
import java.time.LocalDateTime;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import static org.springframework.web.servlet.function.RequestPredicates.contentType;

@SpringBootTest
@AutoConfigureMockMvc(addFilters = false)
class ReviewControllerTest {
    @MockBean
    ReviewService reviewService;

    @Autowired
    MockMvc mvc;

    static ObjectMapper mapper;

    private final String reviewEndpoint = "/api/review";
    private List<Review> reviews = List.of(
            generateReviewOne(),
            generateReviewTwo(),
            generateReviewThree()
    );

    @BeforeAll
    static void setup() {
        mapper = new ObjectMapper();
        mapper.registerModule(new JavaTimeModule());
        mapper.setDateFormat(new SimpleDateFormat("yyyy-MM-dd hh:mm"));
    }

    @Test
    void findAllSuccess() throws Exception {
        when(reviewService.findAll()).thenReturn(reviews);

        String expectedJson = mapper.writeValueAsString(reviews);
        mvc.perform(get(reviewEndpoint))
                .andExpect(status().isOk())
                .andExpect(content().contentType(MediaType.APPLICATION_JSON))
                .andExpect(content().json(expectedJson));
    }

    @Test
    void findByIdSuccess() throws Exception {
        when(reviewService.findById(1)).thenReturn(reviews.get(0));

        String expectedJson = mapper.writeValueAsString(reviews.get(0));
        mvc.perform(get(String.format("%s/1", reviewEndpoint)))
                .andExpect(status().isOk())
                .andExpect(content().contentType(MediaType.APPLICATION_JSON))
                .andExpect(content().json(expectedJson));
    }

    @Test
    void findByIdNotFound() throws Exception {
        when(reviewService.findById(1)).thenReturn(null);

        mvc.perform(get(String.format("%s/1", reviewEndpoint)))
                .andExpect(status().isNotFound());
    }

    @Test
    void addCreated() throws Exception {
        Result<Review> mockResult = new Result<>(ResultType.SUCCESS);
        mockResult.setPayload(generateNewReview(false));

        when(reviewService.add(any())).thenReturn(mockResult);

        String expectedJson = mapper.writeValueAsString(generateNewReview(false));
        mvc.perform(post(reviewEndpoint)
                .contentType(MediaType.APPLICATION_JSON)
                .content(mapper.writeValueAsString(generateNewReview(false))))
                .andExpect(status().isCreated())
                .andExpect(content().contentType(MediaType.APPLICATION_JSON))
                .andExpect(content().json(expectedJson)
        );
    }

    @Test
    void addBadRequest() throws Exception {
        Result<Review> mockResult = new Result<>(ResultType.INVALID);
        mockResult.addMessage(generateErrorMessage());

        when(reviewService.add(any())).thenReturn(mockResult);

        String expectedBody = "[\"" + generateErrorMessage() + "\"]";
        mvc.perform(post(reviewEndpoint)
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(mapper.writeValueAsString(generateNewReview(false))))
                .andExpect(status().isBadRequest())
                .andExpect(content().string(expectedBody));
    }

    @Test
    void updateNoContent() throws Exception {
        Result<Review> mockResult = new Result<>(ResultType.SUCCESS);
        when(reviewService.update(any())).thenReturn(mockResult);

        mvc.perform(put(String.format("%s/1", reviewEndpoint))
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(mapper.writeValueAsString(reviews.get(0))))
                .andExpect(status().isNoContent());
    }

    @Test
    void updateConflict() throws Exception {
        mvc.perform(put(String.format("%s/2", reviewEndpoint))
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(mapper.writeValueAsString(reviews.get(0))))
                .andExpect(status().isConflict());
    }

    @Test
    void updateNotFound() throws Exception {
        Result<Review> mockResult = new Result<>(ResultType.NOT_FOUND);
        when(reviewService.update(any())).thenReturn(mockResult);

        mvc.perform(put(String.format("%s/4", reviewEndpoint))
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(mapper.writeValueAsString(generateNewReview(true))))
                .andExpect(status().isNotFound());
    }

    @Test
    void updateBadRequest() throws Exception {
        Result<Review> mockResult = new Result<>(ResultType.INVALID);
        mockResult.addMessage(generateErrorMessage());
        when(reviewService.update(any())).thenReturn(mockResult);

        String expectedBody = "[\"" + generateErrorMessage() + "\"]";
        mvc.perform(put(String.format("%s/1", reviewEndpoint))
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(mapper.writeValueAsString(reviews.get(0))))
                .andExpect(status().isBadRequest())
                .andExpect(content().string(expectedBody));
    }

    @Test
    void deleteNoContent() throws Exception {
        when(reviewService.delete(1)).thenReturn(true);
        mvc.perform(delete(String.format("%s/1", reviewEndpoint)))
                .andExpect(status().isNoContent());
    }

    @Test
    void deleteNotFound() throws Exception {
        when(reviewService.delete(1)).thenReturn(false);
        mvc.perform(delete(String.format("%s/1", reviewEndpoint)))
                .andExpect(status().isNotFound());
    }

    private Review generateReviewOne() {
        return new Review(1, 1, 1, "This is a good one", 3, LocalDateTime.of(2025, 6, 2, 8, 6), List.of());
    }

    private Review generateReviewTwo() {
        return new Review(2, 2, 1, "This is a great one", 4, LocalDateTime.of(2025, 6, 3, 6, 6), List.of());
    }

    private Review generateReviewThree() {
        return new Review(3, 1, 1, "This is the best one", 5, LocalDateTime.of(2025, 6, 3, 8, 6), List.of());
    }

    private Review generateNewReview(boolean setId) {
        return new Review(setId ? 4 : 0, 1, 2, "This is the bestest one", 5, LocalDateTime.of(2025, 6, 3, 9, 6), List.of());
    }

    private String generateErrorMessage() {
        return "mock error";
    }
}