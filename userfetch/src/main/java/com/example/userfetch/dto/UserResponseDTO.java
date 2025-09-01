package com.example.userfetch.dto;

public class UserResponseDTO {
    private String name;
    private String email;
    private String country;

    public UserResponseDTO(String name, String email, String country) {
        this.name = name;
        this.email = email;
        this.country = country;
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    public String getCountry() {
        return country;
    }
}
