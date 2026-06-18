package com.sahil.wplite.service;

import java.time.LocalDateTime;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.sahil.wplite.dto.LoginRequest;
import com.sahil.wplite.dto.LoginResponse;
import com.sahil.wplite.dto.RegisterRequest;
import com.sahil.wplite.dto.RegisterResponse;
import com.sahil.wplite.entity.User;
import com.sahil.wplite.repository.UserRepository;

@Service
public class AuthService {
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    public AuthService(
            UserRepository userRepository,
            PasswordEncoder passwordEncoder
    ) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }
    public RegisterResponse register(
            RegisterRequest request
    ) {
        if (userRepository.existsByUsername(
                request.getUsername()
        )) {
            throw new RuntimeException(
                    "Username already exists"
            );
        }
        if (userRepository.existsByEmail(
                request.getEmail()
        )) {
            throw new RuntimeException(
                    "Email already exists"
            );
        }
        User user = new User();
        user.setUsername(
                request.getUsername()
        );
        user.setEmail(
                request.getEmail()
        );
        user.setPassword(
                passwordEncoder.encode(
                        request.getPassword()
                )
        );
        user.setCreatedAt(
                LocalDateTime.now()
        );
        User savedUser =
                userRepository.save(user);
        return new RegisterResponse(
                savedUser.getId(),
                savedUser.getUsername(),
                savedUser.getEmail()
        );
    }
    public LoginResponse login(
            LoginRequest request
    ) {
        User user =
                userRepository
                        .findByEmail(
                                request.getEmail()
                        )
                        .orElseThrow(() ->
                                new RuntimeException(
                                        "Invalid credentials"
                                ));
        boolean passwordMatches =
                passwordEncoder.matches(
                        request.getPassword(),
                        user.getPassword()
                );
        if (!passwordMatches) {
            throw new RuntimeException(
                    "Invalid credentials"
            );
        }
        return new LoginResponse(
                user.getId(),
                user.getUsername()
        );
    }
}