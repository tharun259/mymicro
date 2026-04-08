package com.example.account_service.service;

import com.example.account_service.dto.requests.AccountOpenRequestDTO;
import com.example.account_service.dto.responses.AccountCreationResponseDTO;
import com.example.account_service.dto.responses.AccountRequestResponseDTO;
import com.example.account_service.dto.responses.AccountResponseDTO;
import com.example.account_service.dto.responses.ValidationResponse;
import com.example.account_service.entity.Account;

import java.math.BigDecimal;
import java.util.List;

public interface AccountService {
    AccountCreationResponseDTO openAccount(AccountOpenRequestDTO accountOpenRequestDTO);

    List<AccountResponseDTO> getUserAccounts(Long userId);
    List<AccountResponseDTO> getAllAccounts();
    List<AccountRequestResponseDTO> getAllUserAccountRequests(Long userId);
    List<AccountRequestResponseDTO> getAllAccountRequests();
    ValidationResponse rejectAccountRequest(Long requestId);
    ValidationResponse approveAccountRequest(Long requestId);

    ValidationResponse blockAccount(Long accountId);
    void credit (Long accountId, BigDecimal amount);

    void debit (Long accountId, BigDecimal amount);
}
