package com.vybe.vybe.controller;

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

    // ✅ REGISTER ONLY
    @PostMapping("/register")
    public User register(@RequestBody RegisterRequest request) {
        return authService.register(request);
    }

    // ✅ OPTIONAL: get current logged-in user
    @GetMapping("/me")
    public User me() {
        return authService.getCurrentUser();
    }
}
