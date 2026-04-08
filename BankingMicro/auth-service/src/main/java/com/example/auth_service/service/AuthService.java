package com.example.auth_service.service;

import com.example.auth_service.dto.request.AdminRegisterRequestDTO;
import com.example.auth_service.dto.request.LoginRequestDTO;
import com.example.auth_service.dto.request.UserRegisterRequestDTO;
import com.example.auth_service.dto.response.AuthResponseDTO;

public interface AuthService {
    AuthResponseDTO login(LoginRequestDTO dto);

    void registerUser(UserRegisterRequestDTO dto);

    void registerAdmin(AdminRegisterRequestDTO dto);

}