package com.example.account_service.dto.responses;

public class OperationFailedResponse extends ValidationResponse{

    public OperationFailedResponse(String message) {
        super(message);
    }

    public OperationFailedResponse(Object validationObject) {
        super(validationObject);
    }

    public OperationFailedResponse(String message, Object validationObject) {
        super(message, validationObject);
    }
}
