package ru.netology.authorizationservice.repository;

import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.concurrent.ConcurrentHashMap;

@Repository
public class UserRepository {
    Map<String, String> users;
    Map<String, List<Authorities>> authorities;

    public UserRepository() {
        users = new ConcurrentHashMap<>();
        authorities = new ConcurrentHashMap<>();

        users.put("Andrey", "0123");
        authorities.put("Andrey", List.of(Authorities.READ, Authorities.WRITE, Authorities.DELETE));

        users.put("Vika", "qwerty");
        authorities.put("Vika", List.of(Authorities.READ, Authorities.WRITE));

        users.put("Rita", "1111");
        authorities.put("Rita", List.of(Authorities.READ));
    }


    public List<Authorities> getUserAuthorities(String user, String password) {
        if (users.containsKey(user) && authorities.containsKey(user)) {
            if (users.get(user).equals(password)) {
                return authorities.get(user);
            }
        }
        return null;
    }
}