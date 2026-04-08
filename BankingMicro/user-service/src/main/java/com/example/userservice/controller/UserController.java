package com.example.userservice.controller;

import com.example.userservice.dto.requests.UserCreateRequestDTO;
import com.example.userservice.dto.requests.UserUpdateRequestDTO;
import com.example.userservice.dto.responses.UserCreateResponseDTO;
import com.example.userservice.dto.responses.UserResponse;
import com.example.userservice.dto.responses.UserUpdateResponseDTO;
import com.example.userservice.entity.User;
import com.example.userservice.service.UserService;

import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/users")
public class UserController {
    public final UserService userService;
    UserController(UserService userService){
        this.userService=userService;
    }
    @PostMapping
    public ResponseEntity<UserCreateResponseDTO> createUser(@Valid @RequestBody UserCreateRequestDTO reqeustDTO){
        UserCreateResponseDTO response=userService.createUser(reqeustDTO);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);

    }
    @GetMapping("/{id}")
    public ResponseEntity<UserResponse> getUser(@PathVariable  Long id){
        UserResponse user=userService.getUser(id);
        return ResponseEntity.ok(user);
    }
    @GetMapping
    public ResponseEntity<List<UserResponse>> getAllUsers(){
        return ResponseEntity.ok(userService.getAllUser());
    }
    @PutMapping("/{id}")
    public ResponseEntity<UserUpdateResponseDTO> updateUser(@PathVariable Long id, @Valid    @RequestBody UserUpdateRequestDTO userUpdateRequestDTO){
        UserUpdateResponseDTO response= userService.updateUser(id,userUpdateRequestDTO);
        return ResponseEntity.ok(response);

    }

    @PutMapping("/{id}/block")
    public ResponseEntity<String> blockUser(@PathVariable Long id) {

        userService.blockUser(id);
        return ResponseEntity.ok("User blocked successfully");
    }


}
