package com.rateify.domain;

import java.util.ArrayList;
import java.util.List;

public class Result <T>{

    private T payload;
    private final List<String> errorMessages = new ArrayList<>();
    private ResultType type = ResultType.SUCCESS;

    // NOTE: Owen made this exclusively for testing the controller layer
    public Result() {}
    public Result(ResultType type) {
        this.type = type;
    }

    public ResultType getType() {return type;}

    public T getPayload() {
        return payload;
    }

    public void setPayload(T payload) {
        this.payload = payload;
    }

    public List<String> getErrorMessages() {
        return errorMessages;
    }

    public void addMessage(String message) {
        this.errorMessages.add(message);
    }

    public boolean isSuccess(){
        return errorMessages.size() == 0;
    }
}
