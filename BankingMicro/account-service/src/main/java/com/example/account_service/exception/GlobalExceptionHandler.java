package com.example.account_service.exception;

import com.example.account_service.dto.responses.OperationFailedResponse;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {
    @ExceptionHandler(ResourceNotFound.class)
    public ResponseEntity<OperationFailedResponse> handleDuplicateEmail(ResourceNotFound ex){
        return ResponseEntity.status(HttpStatus.CONFLICT).body(new OperationFailedResponse(ex.getMessage()));
    }
    @ExceptionHandler(RequestAlreadyRejectedException.class)
    public ResponseEntity<OperationFailedResponse> handleRejectedRequestApprovalCase(RequestAlreadyRejectedException ex){
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new OperationFailedResponse(ex.getMessage()));
    }
    @ExceptionHandler(RequestAlreadyApprovedException.class)
    public ResponseEntity<OperationFailedResponse> handleAlreadyApprovedApprovalCase(RequestAlreadyApprovedException ex){
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new OperationFailedResponse(ex.getMessage()));
    }

    @ExceptionHandler(AccountNotActiveException.class)
    public ResponseEntity<OperationFailedResponse> handleAccountBlocked(AccountNotActiveException ex){
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new OperationFailedResponse(ex.getMessage()));
    }

    @ExceptionHandler(InsufficientBalanceException.class)
    public ResponseEntity<OperationFailedResponse> handleAccountBlocked(InsufficientBalanceException ex){
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new OperationFailedResponse(ex.getMessage()));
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
