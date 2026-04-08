package com.example.transaction_service.dto.requests;

import jakarta.validation.constraints.Positive;

import java.math.BigDecimal;

public class BalanceUpdateRequestDTO {
    @Positive
    private BigDecimal amount;

    public BalanceUpdateRequestDTO(BigDecimal amount) {
        this.amount=amount;
    }

    public BigDecimal getAmount() {
        return amount;
    }

    public void setAmount(BigDecimal amount) {
        this.amount = amount;
    }
}
