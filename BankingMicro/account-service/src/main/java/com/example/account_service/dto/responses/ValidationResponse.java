package com.example.account_service.dto.responses;

public class ValidationResponse {
    private String message;
    private Object validationObject;

    public ValidationResponse(String message) {
        this.message = message;
    }

    public ValidationResponse(Object validationObject) {
        this.validationObject = validationObject;
    }

    public ValidationResponse(String message, Object validationObject) {
        this.message = message;
        this.validationObject = validationObject;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public Object getValidationObject() {
        return validationObject;
    }

    public void setValidationObject(Object validationObject) {
        this.validationObject = validationObject;
    }
}
