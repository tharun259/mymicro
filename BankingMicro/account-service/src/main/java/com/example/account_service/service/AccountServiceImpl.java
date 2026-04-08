package com.example.account_service.service;

import com.example.account_service.dto.requests.AccountOpenRequestDTO;
import com.example.account_service.dto.responses.*;
import com.example.account_service.entity.Account;
import com.example.account_service.entity.AccountRequest;
import com.example.account_service.exception.*;
import com.example.account_service.repository.AccountRepository;
import com.example.account_service.repository.AccountRequestRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;
@Service
public class AccountServiceImpl implements AccountService{
    private final AccountRepository accountRepository;
    private final AccountRequestRepository accountRequestRepository;
    AccountServiceImpl(AccountRepository accountRepository,AccountRequestRepository accountRequestRepository){
        this.accountRepository=accountRepository;
        this.accountRequestRepository=accountRequestRepository;
    }
    @Override
    @Transactional
    public AccountCreationResponseDTO openAccount(AccountOpenRequestDTO accountOpenRequestDTO) {
        AccountRequest accountRequest=new AccountRequest();
        accountRequest.setUserId(accountOpenRequestDTO.getUserId());
        accountRequest.setAccountType(accountOpenRequestDTO.getAccountType());
        AccountRequest savedRequest=accountRequestRepository.save(accountRequest);


       return new AccountCreationResponseDTO("Requested Successfully", savedRequest.getRequestId(), savedRequest.getStatus(), savedRequest.getRequestedOn());
    }

    @Override
    @Transactional(readOnly = true)
    public List<AccountResponseDTO> getUserAccounts(Long userId) {
        return accountRepository.findByUserId(userId).stream().map(
                account->{
                    AccountResponseDTO accountResponseDTO=new AccountResponseDTO();
                    accountResponseDTO.setAccountId(account.getAccountId());
                    accountResponseDTO.setAccountType(account.getAccountType());
                    accountResponseDTO.setBalance(account.getBalance());
                    accountResponseDTO.setStatus(account.getStatus());
                    accountResponseDTO.setCreatedOn(account.getCreatedOn());
                    return accountResponseDTO;
                }
        ).toList();
    }

    @Override
    @Transactional(readOnly = true)
    public List<AccountResponseDTO> getAllAccounts() {
        return accountRepository.findAll().stream().map(
                account->{
                    AccountResponseDTO accountResponseDTO=new AccountResponseDTO();
                    accountResponseDTO.setAccountId(account.getAccountId());
                    accountResponseDTO.setAccountType(account.getAccountType());
                    accountResponseDTO.setBalance(account.getBalance());
                    accountResponseDTO.setStatus(account.getStatus());
                    accountResponseDTO.setCreatedOn(account.getCreatedOn());
                    return accountResponseDTO;
                }
        ).toList();
    }

    @Override
    @Transactional(readOnly = true)
    public List<AccountRequestResponseDTO> getAllUserAccountRequests(Long userId) {
        return accountRequestRepository.findByUserId(userId).stream()
                .map(accountRequest -> {
                    return new AccountRequestResponseDTO(
                            accountRequest.getRequestId(),accountRequest.getAccountType(),accountRequest.getStatus(),accountRequest.getRequestedOn()
                    );
                }).toList();
    }

    @Override
    public List<AccountRequestResponseDTO> getAllAccountRequests() {
        return accountRequestRepository.findAll().stream().map(
                accountRequest -> {
                    return new AccountRequestResponseDTO(accountRequest.getRequestId(),accountRequest.getAccountType(),accountRequest.getStatus(),accountRequest.getRequestedOn());
                }
        ).toList();
    }

    @Override
    @Transactional
    public ValidationResponse rejectAccountRequest(Long requestId) {
        AccountRequest accountRequest=accountRequestRepository.findById(requestId).orElseThrow(()->new ResourceNotFound("Requested Resource does not exist"));
        if(accountRequest.getStatus().equals("APPROVED")){
            throw new RequestAlreadyApprovedException("Already approved request cannot be rejected");
        }
        accountRequest.setStatus("REJECTED");
        accountRequestRepository.save(accountRequest);
        return new OperationSuccessResponse("Rejected Account Request");
    }

    @Override
    @Transactional
    public ValidationResponse approveAccountRequest(Long requestId) {
        AccountRequest accountRequest=accountRequestRepository.findById(requestId).orElseThrow(()->new ResourceNotFound("Requested Resource does not exist"));
        if(accountRequest.getStatus().equals("REJECTED")){
            throw new RequestAlreadyRejectedException("Request cannot be approved once it is rejected");
        }
        if(accountRequest.getStatus().equals("APPROVED")){
            throw new RequestAlreadyApprovedException("Request has already been approved");
        }
        Account account=new Account();
        account.setUserId(accountRequest.getUserId());
        account.setAccountType(accountRequest.getAccountType());
        account.setStatus("ACTIVE");
        account.setBalance(BigDecimal.ZERO);
        Account approvedAccount=accountRepository.save(account);
        accountRequest.setStatus("APPROVED");
        accountRequestRepository.save(accountRequest);

        return new OperationSuccessResponse("Approved Account Request",new AccountRequestApprovedResponse(approvedAccount.getAccountId(),approvedAccount.getCreatedOn()));
    }

    @Override
    @Transactional
    public ValidationResponse blockAccount(Long accountId) {
        Account account=accountRepository.findById(accountId).orElseThrow(()->new ResourceNotFound("Requested Resource does not exist"));
        account.setStatus("BLOCKED");
        Account updatedAccount=accountRepository.save(account);
    return new OperationSuccessResponse("Account Blocked",new AccountResponseDTO(updatedAccount.getAccountId(), updatedAccount.getAccountType(),updatedAccount.getBalance(),updatedAccount.getStatus(),updatedAccount.getCreatedOn()));
    }

    @Override
    @Transactional
    public void credit(Long accountId,BigDecimal amount){
        Account account=accountRepository.findById(accountId).orElseThrow(()->new ResourceNotFound("Account not found"));
        if(!account.getStatus().equals("ACTIVE")){
            throw new AccountNotActiveException("Account is blocked");
        }
        account.setBalance(account.getBalance().add(amount));
        accountRepository.save(account);
    }

    @Override
    @Transactional
    public void debit(Long accountId, BigDecimal amount) {

        Account account = accountRepository.findById(accountId)
                .orElseThrow(() -> new ResourceNotFound("Account not found"));

        if (!account.getStatus().equals("ACTIVE")) {
            throw new AccountNotActiveException("Account not active");
        }

        if (account.getBalance().compareTo(amount) < 0) {
            throw new InsufficientBalanceException("Insufficient balance");
        }

        account.setBalance(account.getBalance().subtract(amount));
        accountRepository.save(account);

    }

}
