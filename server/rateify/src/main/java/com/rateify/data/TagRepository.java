package com.rateify.data;

import com.rateify.model.Tag;

import java.util.List;

public interface TagRepository {

    List<Tag> findAll();

    Tag add(Tag tag);

    boolean deleteTagById(int tagId);
}
