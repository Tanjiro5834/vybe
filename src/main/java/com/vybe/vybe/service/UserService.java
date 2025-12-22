package com.vybe.vybe.service;

import org.springframework.stereotype.Service;

import com.vybe.vybe.model.User;
import com.vybe.vybe.repository.UserRepository;

@Service
public class UserService {
    private final UserRepository userRepository;

    public UserService(UserRepository userRepository){
        this.userRepository = userRepository;
    }

    public User getCurrentUser(String email){
        return userRepository.findByEmail(email).orElseThrow(() -> new RuntimeException("User not found"));
    }

    public User updateProfile(String email, String username) {
        User user = getCurrentUser(email);
        user.setUsername(username);
        return userRepository.save(user);
    }

    public User updateAvatar(String email, String avatarUrl) {
        User user = getCurrentUser(email);
        user.setAvatarUrl(avatarUrl);
        return userRepository.save(user);
    }
}
