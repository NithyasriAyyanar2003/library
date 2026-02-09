package com.library.library.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.library.library.model.User;
import com.library.library.service.UserService;

@RestController
@RequestMapping("/auth")
public class AuthController {

    @Autowired
    private UserService service;

    @PostMapping("/register")
    public User register(@RequestBody User u) {
        return service.register(u);
    }

    @PostMapping("/login")
    public String login(@RequestBody User u) {
        boolean ok = service.login(u.getUsername(), u.getPassword());
        if (ok)
            return "Login Success";
        else
            return "Invalid Credentials";
    }
}
