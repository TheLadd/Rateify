package com.rateify.domain;

import java.util.ArrayList;
import java.util.List;

public class Result <T>{

    private T payload;
    private final List<String> errorMessages = new ArrayList<>();
    private ResultType resulttype = ResultType.SUCCESS;

    public T getPayload() {
        return payload;
    }

    public void setPayload(T payload) {
        this.payload = payload;
    }

    public List<String> getErrorMessages() {
        return errorMessages;
    }

    public void addMessage(String message, ResultType type) {
        this.errorMessages.add(message);
        this.resulttype = type;
    }

    public ResultType getResultType() {return this.resulttype;}

    public boolean isSuccess(){
        return resulttype == ResultType.SUCCESS;
    }
}
