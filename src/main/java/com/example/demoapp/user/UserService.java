// src/main/java/com/example/demoapp/user/UserService.java
package com.example.demoapp.user;

import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserService {
    private final UserRepository repo;

    public UserService(UserRepository repo) {
        this.repo = repo;
    }

    public List<User> findAll() { return repo.findAll(); }

    public User save(User user) { return repo.save(user); }
}
