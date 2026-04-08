package com.example.account_service.dto.responses;

public class OperationSuccessResponse extends ValidationResponse{

    public OperationSuccessResponse(String message) {
        super(message);
    }

    public OperationSuccessResponse(Object validationObject) {
        super(validationObject);
    }

    public OperationSuccessResponse(String message, Object validationObject) {
        super(message, validationObject);
    }
}
