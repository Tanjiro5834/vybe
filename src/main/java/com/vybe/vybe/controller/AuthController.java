package com.vybe.vybe.controller;

import com.vybe.vybe.dto.LoginRequest;
import com.vybe.vybe.dto.RegisterRequest;
import com.vybe.vybe.model.User;
import com.vybe.vybe.service.AuthService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthService authService;

    @PostMapping("/register")
    public User register(@RequestBody RegisterRequest request) {
        return authService.register(request);
    }

    @PostMapping("/login")
    public User login(@RequestBody LoginRequest request) {
        return authService.login(request);
    }
}