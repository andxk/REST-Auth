package ru.netology.authorizationservice.repository;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

import java.util.List;


@Setter
@Getter
public class User {
    @NotBlank
    @Size(min = 3, message = "Name must contain at least 3 characters")
    private String username;

    @NotBlank
    @Size(min = 3, max = 10, message = "Password must be between 3 and 10 symbols")
    private String password;

    private List<Authorities> authorities = null;

    public User() {
    }

    public User(String username, String password) {
        this.username = username;
        this.password = password;
    }

    public User(String username, String password, List<Authorities> authorities) {
        this.username = username;
        this.password = password;
        this.authorities = authorities;
    }

    @Override
    public String toString() {
        return "User{" +
                "username='" + username + '\'' +
                ", password='" + password + '\'' +
                '}';
    }
}