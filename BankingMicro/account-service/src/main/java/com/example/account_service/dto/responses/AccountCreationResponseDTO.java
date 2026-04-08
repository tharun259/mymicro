package com.example.account_service.dto.responses;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public class AccountCreationResponseDTO {
    private String message;
    private Long requestId;

    public Long getRequestId() {
        return requestId;
    }

    public void setRequestId(Long requestId) {
        this.requestId = requestId;
    }

    public LocalDateTime getRequestedOn() {
        return requestedOn;
    }

    public void setRequestedOn(LocalDateTime requestedOn) {
        this.requestedOn = requestedOn;
    }

    private String status;
    private LocalDateTime requestedOn;

    public AccountCreationResponseDTO(String message, Long requestId, String status, LocalDateTime requestedOn) {
        this.message = message;
        this.requestId = requestId;


        this.status = status;
        this.requestedOn = requestedOn;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }




    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}
