package com.webtrak.auth.controller;

import com.webtrak.auth.entity.User;
import com.webtrak.auth.payload.AuthResponse;
import com.webtrak.auth.payload.CreateUserRequest;
import com.webtrak.auth.payload.LoginRequest;
import com.webtrak.auth.service.AuthService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthService authService;

    @PostMapping("/login")
    public AuthResponse login(@RequestBody LoginRequest req) {
        try {
            return authService.login(req);
        } catch (Exception e) {
            throw new RuntimeException("Login failed: " + e.getMessage());
        }
    }


    @PostMapping("/users")
    public User createUser(@RequestBody CreateUserRequest req) {
        return authService.createUser(req);
    }
}
