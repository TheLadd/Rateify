package com.rateify.model;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.Size;

public class Tags {
    private int tagId;

    @NotBlank
    @Size(max = 20, message = "Name must be less than 20 characters.")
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