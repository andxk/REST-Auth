package ru.netology.authorizationservice.repository;

import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@Repository
public class UserRepository {
    Map<String, User> users;

    public UserRepository() {
        users = new ConcurrentHashMap<>();
        User user;

        user = new User("Andrey", "0123", List.of(Authorities.READ, Authorities.WRITE, Authorities.DELETE));
        users.put(user.getUsername(), user);

        user = new User("Vika", "qwerty", List.of(Authorities.READ, Authorities.WRITE));
        users.put(user.getUsername(), user);

        user = new User("Rita", "1111", List.of(Authorities.READ));
        users.put(user.getUsername(), user);
    }


    public List<Authorities> getUserAuthorities(User user) {
        if (users.containsKey(user.getUsername())) {
            if (users.get(user.getUsername()).getPassword().equals(user.getPassword())) {
                return users.get(user.getUsername()).getAuthorities();
            }
        }
        return null;
    }

}