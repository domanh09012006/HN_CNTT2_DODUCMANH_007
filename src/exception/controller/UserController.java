package com.example.demo.controller;

import com.example.demo.service.UserRegistrationRequest;
import com.example.demo.service.UserRegistrationService;
import com.example.demo.service.UserResponse;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/users")
public class UserController {

    private final UserRegistrationService service;

    public UserController(UserRegistrationService service) {
        this.service = service;
    }

    @PostMapping("/register")
    public UserResponse register(
            @RequestBody UserRegistrationRequest request) {

        return service.registerNewUser(request);
    }
}