package com.example.account_service.controller;

import com.example.account_service.dto.requests.AccountOpenRequestDTO;
import com.example.account_service.dto.responses.AccountCreationResponseDTO;
import com.example.account_service.dto.responses.AccountRequestResponseDTO;
import com.example.account_service.dto.responses.ValidationResponse;
import com.example.account_service.service.AccountService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/account-requests")
public class AccountRequestController {
    private final AccountService accountService;
    AccountRequestController(AccountService accountService){
        this.accountService=accountService;
    }
    @GetMapping
    public ResponseEntity<List<AccountRequestResponseDTO>> getAllAccountRequests(){
        return ResponseEntity.ok(accountService.getAllAccountRequests());
    }
    @PostMapping("/apply")
    public ResponseEntity<AccountCreationResponseDTO> applyForAccount(@Valid @RequestBody AccountOpenRequestDTO accountOpenRequestDTO){
        return ResponseEntity.ok(accountService.openAccount(accountOpenRequestDTO));
    }
    @GetMapping("/user/{id}")
    public ResponseEntity<List<AccountRequestResponseDTO>> getAllUserAccountRequests(@PathVariable Long id){
        return ResponseEntity.ok(accountService.getAllUserAccountRequests(id));
    }

    @PutMapping("/reject/{requestId}")
    public ResponseEntity<ValidationResponse> rejectAccountRequest(@PathVariable Long requestId){
        return ResponseEntity.ok(accountService.rejectAccountRequest(requestId));
    }
    @PutMapping("/approve/{requestId}")
    public ResponseEntity<ValidationResponse> approveAccountRequest(@PathVariable Long requestId){
        return ResponseEntity.ok(accountService.approveAccountRequest(requestId));
    }

}
