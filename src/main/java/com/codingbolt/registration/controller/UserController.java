package com.codingbolt.registration.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import com.codingbolt.registration.model.User;
import com.codingbolt.registration.service.UserService;

@Controller
public class UserController {

    private final UserService service;

    public UserController(UserService service) {
        this.service = service;
    }

    @GetMapping("/")
    public String showForm() {
        return "register";
    }

    @PostMapping("/register")
    public String registerUser(User user) {
        service.saveUser(user);
        return "success";
    }
}
