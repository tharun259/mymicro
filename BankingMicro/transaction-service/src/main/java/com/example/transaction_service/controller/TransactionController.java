package com.example.transaction_service.controller;

import com.example.transaction_service.dto.requests.DepositRequestDTO;
import com.example.transaction_service.dto.requests.TransferRequestDTO;
import com.example.transaction_service.dto.requests.WithdrawRequestDTO;
import com.example.transaction_service.dto.responses.TransactionResponseDTO;
import com.example.transaction_service.service.TransactionService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/transactions")
public class TransactionController {

    private final TransactionService transactionService;

    TransactionController(TransactionService transactionService){
        this.transactionService=transactionService;
    }
    @PostMapping("/deposit")
    public ResponseEntity<TransactionResponseDTO> depositAmount(@Valid @RequestBody DepositRequestDTO depositRequestDTO){
        return ResponseEntity.ok(transactionService.deposit(depositRequestDTO));
    }
    @PostMapping("/withdraw")
    public ResponseEntity<TransactionResponseDTO> withdrawAmount(@Valid @RequestBody WithdrawRequestDTO withdrawRequestDTO){
        return ResponseEntity.ok(transactionService.withdraw(withdrawRequestDTO));
    }
    @PostMapping("/transfer")
    public ResponseEntity<TransactionResponseDTO> transferAmount(@Valid @RequestBody TransferRequestDTO transferRequestDTO){
        return ResponseEntity.ok(transactionService.transfer(transferRequestDTO));
    }
    @GetMapping("/{accountId}")
    public ResponseEntity<List<TransactionResponseDTO>> getAllUserTransactions(@PathVariable Long accountId){
        return ResponseEntity.ok(transactionService.getTransactionsForAccount(accountId));
    }
    @GetMapping("/all")
    public ResponseEntity<List<TransactionResponseDTO>> getAllTransactions(){
        return ResponseEntity.ok(transactionService.getAllTransactions());
    }


}
