package com.example.userservice.dto.responses;

public class UserCreateResponseDTO {
private String Name_Of_User;

    public UserCreateResponseDTO(String name_Of_User, String status) {
        Name_Of_User = name_Of_User;
        Status = status;
    }

    public String getStatus() {
        return Status;
    }

    public void setStatus(String status) {
        Status = status;
    }

    public String getName_Of_User() {
        return Name_Of_User;
    }

    public void setName_Of_User(String name_Of_User) {
        Name_Of_User = name_Of_User;
    }

    private String Status;
}
