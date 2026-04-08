package com.example.userservice.service;

import com.example.userservice.dto.requests.UserCreateRequestDTO;
import com.example.userservice.dto.requests.UserUpdateRequestDTO;
import com.example.userservice.dto.responses.UserCreateResponseDTO;
import com.example.userservice.dto.responses.UserResponse;
import com.example.userservice.dto.responses.UserUpdateResponseDTO;
import com.example.userservice.entity.User;

import java.util.List;


public interface UserService {
    UserCreateResponseDTO createUser(UserCreateRequestDTO userdetails);
    UserResponse getUser(Long userId);
    List<UserResponse> getAllUser();
    UserUpdateResponseDTO updateUser(Long userId, UserUpdateRequestDTO newProfile);
    void blockUser(Long userId);
}
