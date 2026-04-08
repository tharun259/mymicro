package com.example.account_service.controller;

import com.example.account_service.dto.requests.BalanceUpdateRequestDTO;
import com.example.account_service.dto.responses.AccountResponseDTO;
import com.example.account_service.dto.responses.ValidationResponse;
import com.example.account_service.service.AccountService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/accounts")
public class AccountController {
    private final AccountService accountService;
    AccountController(AccountService accountService){
        this.accountService=accountService;
    }
    @GetMapping("/user/{id}")
    public ResponseEntity<List<AccountResponseDTO>> getUserAccounts(@PathVariable Long id){
        return ResponseEntity.ok(accountService.getUserAccounts(id));
    }
    @PutMapping("/{accountId}")
    public ResponseEntity<ValidationResponse> blockAccount(@PathVariable Long accountId){
        return ResponseEntity.ok(accountService.blockAccount(accountId));
    }
    @GetMapping
    public ResponseEntity<List<AccountResponseDTO>> getAllAccounts(){
        return ResponseEntity.ok(accountService.getAllAccounts());
    }

    @PutMapping("/{accountId}/credit")
    public void credit(
            @PathVariable Long accountId,
            @Valid @RequestBody BalanceUpdateRequestDTO dto
    ){
        accountService.credit(accountId, dto.getAmount());
    }

    @PutMapping("/{accountId}/debit")
    public void debit(
            @PathVariable Long accountId,
            @Valid @RequestBody BalanceUpdateRequestDTO dto) {

        accountService.debit(accountId, dto.getAmount());
    }

}
