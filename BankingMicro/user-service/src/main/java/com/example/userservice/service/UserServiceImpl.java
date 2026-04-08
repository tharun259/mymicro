package com.example.userservice.service;

import com.example.userservice.dto.requests.UserCreateRequestDTO;
import com.example.userservice.dto.requests.UserUpdateRequestDTO;
import com.example.userservice.dto.responses.UserCreateResponseDTO;
import com.example.userservice.dto.responses.UserResponse;
import com.example.userservice.dto.responses.UserUpdateResponseDTO;
import com.example.userservice.entity.User;
import com.example.userservice.exception.DuplicateEmailException;
import com.example.userservice.exception.UserNotFoundException;
import com.example.userservice.repository.UserRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service

public class UserServiceImpl implements UserService{

    private final UserRepository userRepository;
    UserServiceImpl(UserRepository userRepository){
        this.userRepository=userRepository;
    }
    @Override
    /*This method allows us to create a user and add the user details into the database*/
    @Transactional
    public UserCreateResponseDTO createUser(UserCreateRequestDTO userdetails) {
        if(userRepository.existsByEmail(userdetails.getEmail())){
            throw new DuplicateEmailException("This Email already exists");
        }

        User user=new User();
        user.setFullName(userdetails.getFullName());
        user.setPhoneNumber(userdetails.getPhoneNUmber());
        user.setAddress(userdetails.getAddress());
        user.setEmail(userdetails.getEmail());
        user.setStatus("ACTIVE");
         User savedUser=userRepository.save(user);
        return new UserCreateResponseDTO(userdetails.getFullName(),"SUCCESS");

    }


    /*This method allows us to find the user corresponding to the provided UserID input*/
    @Transactional(readOnly = true)
    public User getUserById(Long userId) {
        return userRepository.findById(userId).orElseThrow(()->new UserNotFoundException("User not Found"));
    }

    @Override
    public UserResponse getUser(Long userId){
        User user=getUserById(userId);
        return new UserResponse(user.getFullName(),user.getEmail(),user.getStatus(),user.getAddress(),user.getPhoneNumber());
    }

    @Override
    /*This method allows to get list of all the available users in the database*/
    @Transactional(readOnly = true)
    public List<UserResponse> getAllUser() {
        return userRepository.findAll().stream().map(user->
                new UserResponse(user.getFullName(),user.getEmail(),user.getStatus(), user.getAddress(), user.getPhoneNumber())).toList();
    }


    @Override
    /* Only Email,Phone Number and Address are allowed to be edited or updated*/
    @Transactional
    public UserUpdateResponseDTO updateUser(Long userId, UserUpdateRequestDTO newProfile) {

        User existingUser = getUserById(userId);

        if (newProfile.getEmail() != null &&
                !newProfile.getEmail().equals(existingUser.getEmail()) &&
                userRepository.existsByEmail(newProfile.getEmail())) {

            throw new DuplicateEmailException("Email already exists");
        }
        UserUpdateResponseDTO updateResponse=new UserUpdateResponseDTO();
        if(newProfile.getEmail()!=null) {
            existingUser.setEmail(newProfile.getEmail());
            updateResponse.setUpdatedEmail(existingUser.getEmail());
        }
        if(newProfile.getPhoneNumber()!=null) {
            existingUser.setPhoneNumber(newProfile.getPhoneNumber());
            updateResponse.setUpdatedPhoneNumber(existingUser.getPhoneNumber());
        }
        if(newProfile.getAddress()!=null) {
            existingUser.setAddress(newProfile.getAddress());
            updateResponse.setUpdatedAddress(existingUser.getAddress());
        }
        User savedUser=userRepository.save(existingUser);
        updateResponse.setMessage("Update Successful");


        return updateResponse;


    }

    @Override
    /* This method allows us to block a user by setting the user's status as "BLOCKED" .(only ADMIN can use this method) */
    @Transactional
    public void blockUser(Long userId) {
        User user=getUserById(userId);
        user.setStatus("BLOCKED");
        userRepository.save(user);

    }


}
