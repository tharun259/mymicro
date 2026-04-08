package com.example.userservice.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDateTime;

@Entity
@Table(name="user_profiles")
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "user_id")
    private Long userId;

    @NotNull(message="Full Name is Necessary")
    @Size(min=3,max=300,message = "Full Name must be atleast 3 characters and atmost 100.")
    @Column(name = "full_name",nullable = false)
    private String fullName;

    @NotNull(message = "Email is required")
    @Email(message = "Invalid Email Id")
    @Column(name="email_id",nullable=false,unique = true)
    private String email;

    @NotNull(message="Phone Number is required")

    @Pattern(
            regexp = "^[0-9]{10}$",
            message = "Phone number must be exactly 10 digits"
    )
    @Column(name="phone_number",nullable = false)
    private String phoneNumber;
    @Column(nullable = false)
    @Size(max=255,message = "Address cannot exceed 255 characters")
    private String address;
    @NotNull(message = "Account Status is required")

    @Pattern(
            regexp = "ACTIVE|BLOCKED",
            message = "Status must be either ACTIVE or BLOCKED"
    )
    @Column(nullable = false)
    private String status = "ACTIVE";
    @CreationTimestamp
    @Column(name = "created_on", nullable = false, updatable = false)
    private LocalDateTime createdOn;

    public Long getUserId() {
        return userId;
    }

    public void setUserId(Long userId) {
        this.userId = userId;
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
