package com.example.userservice.dto.responses;

public class UserResponse {

    private String fullName;
    private String email;
    private String phoneNumber;
    private String status;
    private String address;

    public UserResponse(String fullName, String email, String status, String address, String phoneNumber) {
        this.fullName = fullName;
        this.email = email;
        this.status = status;
        this.address = address;
        this.phoneNumber = phoneNumber;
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

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }
}
