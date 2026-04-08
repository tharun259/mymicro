package com.example.userservice.dto.requests;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

public class UserCreateRequestDTO {

    @NotBlank(message="Full Name is required")
    @Size(min = 3, max = 100, message = "Name should be at least 3 characters and 100 at most ")

    private String fullName;

    @NotBlank(message="Email is required")
    @Email(message = "Enter a valid email")

    private String email;

    @NotBlank(message = "Phone Number is required")
    @Pattern(regexp = "^[0-9]{10}$",message = "Enter a valid phone number")

    private String phoneNumber;
    @NotBlank (message = "Address is required")
    @Size(max=255,message = "Address cannot exceed 255 characters")
    private String address;

    public UserCreateRequestDTO(String fullName, String email, String phoneNumber, String address) {
        this.fullName = fullName;
        this.email = email;
        this.phoneNumber = phoneNumber;
        this.address = address;
    }

    public String getFullName() {
        return fullName;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPhoneNUmber() {
        return phoneNumber;
    }

    public void setPhoneNUmber(String phoneNUmber) {
        this.phoneNumber = phoneNUmber;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }
}
