package com.example.account_service.dto.responses;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public class AccountResponseDTO {
    private Long accountId;
    private String accountType;
    private BigDecimal balance;
    private String status;
    private LocalDateTime createdOn;
    public AccountResponseDTO(Long accountId, String accountType,
                              BigDecimal balance, String status,
                              LocalDateTime createdOn) {
        this.accountId = accountId;
        this.accountType = accountType;
        this.balance = balance;
        this.status = status;
        this.createdOn = createdOn;
    }

    public AccountResponseDTO() {

    }

    public Long getAccountId() {
        return accountId;
    }

    public String getAccountType() {
        return accountType;
    }

    public BigDecimal getBalance() {
        return balance;
    }

    public String getStatus() {
        return status;
    }

    public LocalDateTime getCreatedOn() {
        return createdOn;
    }

    public void setAccountId(Long accountId) {
        this.accountId = accountId;
    }

    public void setAccountType(String accountType) {
        this.accountType = accountType;
    }

    public void setBalance(BigDecimal balance) {
        this.balance = balance;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public void setCreatedOn(LocalDateTime createdOn) {
        this.createdOn = createdOn;
    }
}