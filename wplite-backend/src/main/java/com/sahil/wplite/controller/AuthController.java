package com.sahil.wplite.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.sahil.wplite.dto.LoginRequest;
import com.sahil.wplite.dto.LoginResponse;
import com.sahil.wplite.dto.RegisterRequest;
import com.sahil.wplite.dto.RegisterResponse;
import com.sahil.wplite.service.AuthService;

@RestController
@RequestMapping("/api/auth")
@CrossOrigin(
        origins = "http://localhost:5173"
)
public class AuthController {
    private final AuthService authService;
    public AuthController(
            AuthService authService
    ) {
        this.authService = authService;
    }
    @PostMapping("/register")
    public ResponseEntity<RegisterResponse>
    register(
            @RequestBody
            RegisterRequest request
    ) {
        return ResponseEntity.ok(
                authService.register(
                        request
                )
        );
    }
    @PostMapping("/login")
    public ResponseEntity<LoginResponse>
    login(
            @RequestBody
            LoginRequest request
    ) {
        return ResponseEntity.ok(
                authService.login(
                        request
                )
        );
    }
}