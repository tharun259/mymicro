package com.example.transaction_service.service;

import com.example.transaction_service.dto.requests.DepositRequestDTO;
import com.example.transaction_service.dto.requests.TransferRequestDTO;
import com.example.transaction_service.dto.requests.WithdrawRequestDTO;
import com.example.transaction_service.dto.responses.TransactionResponseDTO;

import java.util.List;

public interface TransactionService {

    TransactionResponseDTO deposit(DepositRequestDTO dto);

    TransactionResponseDTO withdraw(WithdrawRequestDTO dto);

    TransactionResponseDTO transfer(TransferRequestDTO dto);

    List<TransactionResponseDTO> getTransactionsForAccount(Long accountId);

    List<TransactionResponseDTO> getAllTransactions();

}
