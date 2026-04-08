package com.example.auth_service.dto.response;

public class OperationFailedResponse {
    private String message;

    public OperationFailedResponse(String message) {
        this.message = message;
    }


    public OperationFailedResponse() {

    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }
}
