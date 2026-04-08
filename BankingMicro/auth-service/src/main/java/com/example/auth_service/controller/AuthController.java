package com.example.auth_service.controller;

import com.example.auth_service.dto.request.AdminRegisterRequestDTO;
import com.example.auth_service.dto.request.LoginRequestDTO;
import com.example.auth_service.dto.request.UserRegisterRequestDTO;
import com.example.auth_service.dto.response.AuthResponseDTO;
import com.example.auth_service.service.AuthService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
public class AuthController {

    private final AuthService authService;

    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    @PostMapping("/register/user")
    public ResponseEntity<String> registerUser(
            @Valid @RequestBody UserRegisterRequestDTO dto) {

        authService.registerUser(dto);
        return ResponseEntity.ok("User registered successfully");
    }

    @PostMapping("/register/admin")
    public ResponseEntity<String> registerAdmin(
            @Valid @RequestBody AdminRegisterRequestDTO dto) {

        authService.registerAdmin(dto);
        return ResponseEntity.ok("Admin registered successfully");
    }


    @PostMapping("/login")
    public ResponseEntity<AuthResponseDTO> login(
            @Valid @RequestBody LoginRequestDTO dto) {

        return ResponseEntity.ok(authService.login(dto));
    }
}
