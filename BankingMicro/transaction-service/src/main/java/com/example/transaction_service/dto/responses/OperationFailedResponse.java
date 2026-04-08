package com.example.transaction_service.dto.responses;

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
