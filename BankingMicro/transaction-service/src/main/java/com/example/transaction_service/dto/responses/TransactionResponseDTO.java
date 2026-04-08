package com.example.transaction_service.dto.responses;

import com.example.transaction_service.entity.Transaction;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public class TransactionResponseDTO {

    private Long transactionId;

    // Primary account involved
    private Long fromAccountId;

    // Only present for TRANSFER
    private Long toAccountId;

    private Transaction.TransactionType transactionType;

    private BigDecimal amount;

    private Transaction.TransactionStatus status;

    private LocalDateTime performedOn;

    private String message;

    public TransactionResponseDTO(
            Long transactionId,
            Long fromAccountId,
            Long toAccountId,
            Transaction.TransactionType transactionType,
            BigDecimal amount,
            Transaction.TransactionStatus status,
            LocalDateTime performedOn,
            String message) {

        this.transactionId = transactionId;
        this.fromAccountId = fromAccountId;
        this.toAccountId = toAccountId;
        this.transactionType = transactionType;
        this.amount = amount;
        this.status = status;
        this.performedOn = performedOn;
        this.message = message;
    }

    public Long getTransactionId() {
        return transactionId;
    }

    public Long getToAccountId() {
        return toAccountId;
    }

    public Transaction.TransactionType getTransactionType() {
        return transactionType;
    }

    public Long getFromAccountId() {
        return fromAccountId;
    }

    public BigDecimal getAmount() {
        return amount;
    }

    public Transaction.TransactionStatus getStatus() {
        return status;
    }

    public LocalDateTime getPerformedOn() {
        return performedOn;
    }

    public String getMessage() {
        return message;
    }

}
