package com.SP25bcs136.project;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class UserService<T extends User> {

    private final List<T> users = new ArrayList<>();

    public boolean register(T user) {
        if (findByEmail(user.getEmail()).isPresent()) {
            return false;
        }
        users.add(user);
        return true;
    }

    public Optional<T> findByEmail(String email) {
        return users.stream()
                .filter(u -> u.getEmail().equalsIgnoreCase(email))
                .findFirst();
    }

    public boolean authenticate(String email, String password) {
        return findByEmail(email)
                .map(u -> u.checkPassword(password))
                .orElse(false);
    }

    public List<T> getAllUsers() {
        return new ArrayList<>(users);
    }
}



