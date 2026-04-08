package com.example.userservice.dto.responses;

public class OperationFailedResponse {
    private String message;

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public Object getObj() {
        return obj;
    }

    public void setObj(Object obj) {
        this.obj = obj;
    }

    private Object obj;

    public OperationFailedResponse(String message, Object obj) {
        this.message = message;
        this.obj = obj;
    }

    public OperationFailedResponse(String message) {
        this.message = message;
    }
}
