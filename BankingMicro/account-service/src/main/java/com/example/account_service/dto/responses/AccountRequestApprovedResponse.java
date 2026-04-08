package com.example.account_service.dto.responses;

import java.time.LocalDateTime;

public class AccountRequestApprovedResponse {
    private Long accountId;
    private LocalDateTime approvedOn;

    public AccountRequestApprovedResponse(Long accountId, LocalDateTime approvedOn) {
        this.accountId = accountId;
        this.approvedOn = approvedOn;
    }

    public Long getAccountId() {
        return accountId;
    }

    public void setAccountId(Long accountId) {
        this.accountId = accountId;
    }

    public LocalDateTime getApprovedOn() {
        return approvedOn;
    }

    public void setApprovedOn(LocalDateTime approvedOn) {
        this.approvedOn = approvedOn;
    }
}
