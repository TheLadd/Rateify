package com.rateify.model;

import com.rateify.domain.ErrorMessageUtil;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public class Tag {
    private int tagId;

    @NotBlank
    @Size(max = 20, message = ErrorMessageUtil.tagNameTooLong)
    private String name;

    public int getTagId() {
        return tagId;
    }

    public void setTagId(int tagId) {
        this.tagId = tagId;
    }

    public String getName() {
        return name;
    }


    public void setName(String name) {
        this.name = name;
    }
}