package com.example.account_service.exception;

public class RequestAlreadyApprovedException extends RuntimeException {
    public RequestAlreadyApprovedException(String message) {
        super(message);
    }
}
