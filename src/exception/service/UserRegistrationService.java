package com.example.demo.service;

import com.example.demo.model.User;
import com.example.demo.repository.UserRepository;
import org.springframework.stereotype.Service;

@Service
public class UserRegistrationService {

    private final UserRepository userRepository;

    public UserRegistrationService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public UserResponse registerNewUser(UserRegistrationRequest request) {

        User newUser = new User();
        newUser.setUsername(request.getUsername());
        newUser.setEmail(request.getEmail());
        newUser.setPassword(encryptPassword(request.getPassword()));

        User savedUser = userRepository.save(newUser);

        return mapToResponse(savedUser);
    }

    private String encryptPassword(String password){
        return password;
    }

    private UserResponse mapToResponse(User user){
        return new UserResponse(user.getUsername(), user.getEmail());
    }
}