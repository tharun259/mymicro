package com.example.auth_service.respositories;

import com.example.auth_service.entity.AuthAdmin;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface AuthAdminRepository extends JpaRepository<AuthAdmin,Long> {
    Optional<AuthAdmin> findByUsername(String username);
}
