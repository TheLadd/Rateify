package com.rateify.model;

import jakarta.validation.constraints.*;
import com.rateify.domain.ErrorMessageUtil;

//import javax.validation.constraints.NotBlank;
//import javax.validation.constraints.Size;
import jakarta.validation.constraints.*;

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