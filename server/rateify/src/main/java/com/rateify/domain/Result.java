package com.rateify.domain;

import java.util.ArrayList;
import java.util.List;

public class Result <T>{

    private T payload;
    private final List<String> errorMessages = new ArrayList<>();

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
