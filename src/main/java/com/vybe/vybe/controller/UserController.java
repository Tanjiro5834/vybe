package com.vybe.vybe.controller;

import java.security.Principal;
import java.util.Map;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.vybe.vybe.model.User;
import com.vybe.vybe.service.UserService;

@RestController
@RequestMapping("/api/users/me")
public class UserController {
    private final UserService userService;

    public UserController(UserService userService){
        this.userService = userService;
    }

    @GetMapping
    public User getUserProfile(Principal principal){
        return userService.getCurrentUser(principal.getName());
    }

    @PutMapping
    public User updateProfile(
        Principal principal,
        @RequestBody Map<String, String> payload
    ) {
        return userService.updateProfile(
            principal.getName(),
            payload.get("username")
        );
    }

    @PostMapping("/avatar")
    public User updateAvatar(
        Principal principal,
        @RequestBody Map<String, String> payload
    ) {
        return userService.updateAvatar(
            principal.getName(),
            payload.get("avatarUrl")
        );
    }
}
