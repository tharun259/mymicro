package com.example.account_service.repository;

import com.example.account_service.entity.AccountRequest;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface AccountRequestRepository extends JpaRepository<AccountRequest, Long> {
    List<AccountRequest> findByStatus(String status);
    List<AccountRequest> findByUserId(Long UserId);
}