package com.sahil.wplite.controller;

import java.util.List;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.sahil.wplite.dto.UserResponse;
import com.sahil.wplite.repository.UserRepository;

@RestController
@RequestMapping("/api/users")
@CrossOrigin(origins = "http://localhost:5173")
public class UserController {
    private final UserRepository userRepository;
    public UserController(
            UserRepository userRepository
    ) {
        this.userRepository = userRepository;
    }
    @GetMapping
    public List<UserResponse> getUsers() {
        return userRepository
                .findAll()
                .stream()
                .map(user ->
                        new UserResponse(
                                user.getId(),
                                user.getUsername()
                        )
                )
                .toList();
    }
}