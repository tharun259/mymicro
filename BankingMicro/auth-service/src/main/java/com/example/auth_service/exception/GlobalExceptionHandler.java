package com.example.auth_service.exception;

import com.example.auth_service.dto.response.OperationFailedResponse;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<OperationFailedResponse> handleValidationErrors(
            MethodArgumentNotValidException ex) {

        String errorMessage = ex.getBindingResult()
                .getAllErrors()
                .get(0)
                .getDefaultMessage();

        return ResponseEntity
                .status(HttpStatus.BAD_REQUEST)
                .body(new OperationFailedResponse(errorMessage));
    }
    @ExceptionHandler(InvalidCredentialsException.class)
    public ResponseEntity<OperationFailedResponse> handleInvalidCredentials
            (InvalidCredentialsException ex){
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(new OperationFailedResponse(ex.getMessage()));
    }
}
