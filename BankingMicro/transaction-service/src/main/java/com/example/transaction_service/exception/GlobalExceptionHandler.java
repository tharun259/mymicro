package com.example.transaction_service.exception;

import com.example.transaction_service.dto.responses.OperationFailedResponse;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {
    @ExceptionHandler(AccountServiceException.class)
    ResponseEntity<OperationFailedResponse> handleAccountServiceError(AccountServiceException ex){
        return ResponseEntity.status(HttpStatus.CONFLICT).body(new OperationFailedResponse(ex.getMessage()));
    }
    @ExceptionHandler(SameAccountTransferException.class)
    ResponseEntity<OperationFailedResponse> handleSameAccountTransferSecnario(SameAccountTransferException ex){
        return ResponseEntity.status(HttpStatus.CONFLICT).body(new OperationFailedResponse(ex.getMessage()));
    }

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


}
