package com.rateify.data;

import com.rateify.model.TagReview;

import java.util.List;

public interface TagReviewRepository {

    List<TagReview> findAll();

    TagReview addTagReview(TagReview tagReview);

    boolean deleteTagReviewWithReviewId(int reviewId);
    boolean deleteTagReviewWithTagId(int tagId);
}
