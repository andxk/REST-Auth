package ru.netology.authorizationservice.repository;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;


public class User {
    @NotBlank
    @Size(min = 3, message = "Name must contain at least 3 characters")
    private String username;

    @NotBlank
    @Size(min = 3, max = 10, message = "Password must be between 3 and 10 symbols")
    private String password;

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    @Override
    public String toString() {
        return "User{" +
                "username='" + username + '\'' +
                ", password='" + password + '\'' +
                '}';
    }
}