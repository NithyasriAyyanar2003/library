package com.library.library.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.library.library.model.User;
import com.library.library.repository.UserRepository;

@Service
public class UserService {

    @Autowired
    private UserRepository repo;

    public User register(User u) {
        return repo.save(u);
    }

    public boolean login(String username, String password) {
        User u = repo.findByUsername(username);
        if (u == null) return false;
        return u.getPassword().equals(password);
    }
}
 