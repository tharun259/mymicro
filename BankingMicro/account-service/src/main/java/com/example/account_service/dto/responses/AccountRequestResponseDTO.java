package com.example.account_service.dto.responses;

import java.time.LocalDateTime;

public class AccountRequestResponseDTO {
    private Long requestId;
    private String accountType;
    private String status;
    private LocalDateTime requestedOn;

    public AccountRequestResponseDTO(Long requestId, String accountType, String status, LocalDateTime requestedOn) {
        this.requestId = requestId;
        this.accountType = accountType;
        this.status = status;
        this.requestedOn = requestedOn;
    }

    public Long getRequestId() {
        return requestId;
    }

    public void setRequestId(Long requestId) {
        this.requestId = requestId;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getAccountType() {
        return accountType;
    }

    public void setAccountType(String accountType) {
        this.accountType = accountType;
    }

    public LocalDateTime getRequestedOn() {
        return requestedOn;
    }

    public void setRequestedOn(LocalDateTime requestedOn) {
        this.requestedOn = requestedOn;
    }
}
