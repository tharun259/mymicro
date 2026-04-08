package com.example.transaction_service.service;

import com.example.transaction_service.dto.requests.BalanceUpdateRequestDTO;
import com.example.transaction_service.dto.requests.DepositRequestDTO;
import com.example.transaction_service.dto.requests.TransferRequestDTO;
import com.example.transaction_service.dto.requests.WithdrawRequestDTO;
import com.example.transaction_service.dto.responses.TransactionResponseDTO;
import com.example.transaction_service.entity.Transaction;
import com.example.transaction_service.exception.AccountServiceException;
import com.example.transaction_service.respository.TransactionRepository;
import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import io.github.resilience4j.timelimiter.annotation.TimeLimiter;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.client.HttpStatusCodeException;
import org.springframework.web.client.RestTemplate;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

@Service
public class TransactionServiceImpl implements TransactionService{
    private final TransactionRepository transactionRepository;
    private final RestTemplate restTemplate;

    TransactionServiceImpl(TransactionRepository transactionRepository,RestTemplate restTemplate){
        this.transactionRepository=transactionRepository;
        this.restTemplate=restTemplate;
    }

    @Override
    @Transactional

    public TransactionResponseDTO deposit(DepositRequestDTO dto) {

        try {
            creditAccount(dto.getAccountId(), dto.getAmount());

            Transaction tx = saveTransaction(
                    dto.getAccountId(),
                    null,
                    Transaction.TransactionType.DEPOSIT,
                    dto.getAmount(),
                    Transaction.TransactionStatus.SUCCESS
            );

            return mapToResponse(tx, "Deposit successful");

        } catch (HttpStatusCodeException ex) {

            String body = ex.getResponseBodyAsString();

            saveTransaction(
                    dto.getAccountId(),
                    null,
                    Transaction.TransactionType.WITHDRAW,
                    dto.getAmount(),
                    Transaction.TransactionStatus.FAILED
            );

            throw new AccountServiceException(
                    "Account error: " + body
            );
        }
    }

    @Override
    @Transactional
    public TransactionResponseDTO withdraw(WithdrawRequestDTO dto) {
        try{
            debitAccount(dto.getAccountId(),dto.getAmount());

            Transaction tx = saveTransaction(
                    dto.getAccountId(),
                    null,
                    Transaction.TransactionType.WITHDRAW,
                    dto.getAmount(),
                    Transaction.TransactionStatus.SUCCESS
            );
            return mapToResponse(tx, "Withdraw successful");
        }catch(HttpStatusCodeException ex){
            String body = ex.getResponseBodyAsString();
            saveTransaction(
                    dto.getAccountId(),
                    null,
                    Transaction.TransactionType.WITHDRAW,
                    dto.getAmount(),
                    Transaction.TransactionStatus.FAILED
            );
            throw new AccountServiceException(
                    "Account error: " + body
            );

        }
    }

    @Override
    @Transactional
    public TransactionResponseDTO transfer(TransferRequestDTO dto) {

        if (dto.getFromAccountId().equals(dto.getToAccountId())) {
            throw new IllegalArgumentException("Cannot transfer to same account");
        }

        try{
            creditAccount(dto.getToAccountId(),dto.getAmount());
            debitAccount(dto.getFromAccountId(),dto.getAmount());


            Transaction tx=saveTransaction(
                    dto.getFromAccountId(),
                    dto.getToAccountId(),
                    Transaction.TransactionType.TRANSFER,
                    dto.getAmount(),
                    Transaction.TransactionStatus.SUCCESS
            );
            return mapToResponse(tx,"Transfer successful");

        }catch(HttpStatusCodeException ex){

            String body=ex.getResponseBodyAsString();
            Transaction tx=saveTransaction(
                    dto.getFromAccountId(),
                    dto.getToAccountId(),
                    Transaction.TransactionType.TRANSFER,
                    dto.getAmount(),
                    Transaction.TransactionStatus.FAILED
            );
            throw new AccountServiceException("Account error: "+body);

        }
    }

    @Override
    @Transactional(readOnly = true)
    public List<TransactionResponseDTO> getTransactionsForAccount(Long accountId) {

        List<TransactionResponseDTO> result = new ArrayList<>();


        transactionRepository.findByAccountId(accountId)
                .forEach(tx -> result.add(mapToResponse(tx, "")));


        transactionRepository.findByToAccountId(accountId)
                .forEach(tx -> result.add(mapToResponse(tx, "")));


        result.sort(
                Comparator.comparing(TransactionResponseDTO::getPerformedOn)
                        .reversed()
        );

        return result;
    }

    @Override
    @Transactional(readOnly = true)
    public List<TransactionResponseDTO> getAllTransactions() {
        return transactionRepository.findAll(Sort.by(Sort.Direction.DESC, "performedOn")).stream().
                map(transaction -> {
                    return mapToResponse(transaction,"");
                }).toList();
    }

    private TransactionResponseDTO mapToResponse(Transaction tx, String message) {

        return new TransactionResponseDTO(
                tx.getTransactionId(),
                tx.getAccountId(),
                tx.getToAccountId(),
                tx.getTransactionType(),
                tx.getAmount(),
                tx.getTransactionStatus(),
                tx.getPerformedOn(),
                message
        );
    }


    @CircuitBreaker(name = "accountService", fallbackMethod = "accountFallback")
    @TimeLimiter(name = "accountService")


    private void creditAccount(Long accountId, BigDecimal amount){
        restTemplate.put(

                "http://ACCOUNT-SERVICE/accounts/" + accountId + "/credit",
                new BalanceUpdateRequestDTO(amount)

        );
    }


    @CircuitBreaker(name = "accountService", fallbackMethod = "accountFallback")
    @TimeLimiter(name = "accountService")

    private void debitAccount(Long accountId, BigDecimal amount) {

        restTemplate.put(
                "http://ACCOUNT-SERVICE/accounts/" + accountId + "/debit",
                new BalanceUpdateRequestDTO(amount)
        );
    }

    private void accountFallback(Long accountId,
                                 BigDecimal amount,
                                 Throwable ex) {

        throw new AccountServiceException(
                "Account Service temporarily unavailable. Please try again later."
        );
    }
    private Transaction saveTransaction(
            Long fromAccountId,
            Long toAccountId,
            Transaction.TransactionType type,
            BigDecimal amount,
            Transaction.TransactionStatus status
    ) {

        Transaction tx = new Transaction();
        tx.setAccountId(fromAccountId);
        tx.setToAccountId(toAccountId);
        tx.setTransactionType(type);
        tx.setAmount(amount);
        tx.setTransactionStatus(status);

        return transactionRepository.save(tx);
    }
}
