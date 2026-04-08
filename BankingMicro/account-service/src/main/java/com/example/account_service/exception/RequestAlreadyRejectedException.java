package com.example.account_service.exception;

public class RequestAlreadyRejectedException extends RuntimeException {
    public RequestAlreadyRejectedException(String message) {
        super(message);
    }
}
