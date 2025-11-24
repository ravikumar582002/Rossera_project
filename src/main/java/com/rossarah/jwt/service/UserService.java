package com.rossarah.jwt.service;

import com.rossarah.jwt.dto.SignupRequest;
import com.rossarah.jwt.entity.User;
import com.rossarah.jwt.repository.UserRepository;
import java.nio.charset.StandardCharsets;
import java.time.LocalDateTime;
import java.util.Base64;
import org.springframework.stereotype.Service;

@Service
public class UserService {

    private final UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public User registerUser(SignupRequest signupRequest) {
        if (userRepository.existsByUserName(signupRequest.getUsername())) {
            throw new RuntimeException("Username is already taken!");
        }

        if (userRepository.existsByEmailId(signupRequest.getEmail())) {
            throw new RuntimeException("Email is already in use!");
        }

        User user = new User();
        user.setUserName(signupRequest.getUsername());
        user.setFullName(signupRequest.getUsername());
        user.setEmailId(signupRequest.getEmail());
        user.setPwd(encodePassword(signupRequest.getPassword()));
        user.setIsActive(true);
        user.setCreatedOn(LocalDateTime.now());
        user.setCreateBy("API");

        return userRepository.save(user);
    }

    public User findByUsername(String username) {
        return userRepository.findByUserName(username)
                .orElseThrow(() -> new RuntimeException("User not found with username: " + username));
    }

    public User validateCredentials(String username, String password) {
        String encodedPassword = encodePassword(password);
        return userRepository.findByUserNameAndPwd(username, encodedPassword)
                .filter(User::isActive)
                .orElseThrow(() -> new RuntimeException("Invalid username or password"));
    }

    private String encodePassword(String rawPassword) {
        return Base64.getEncoder().encodeToString(rawPassword.getBytes(StandardCharsets.UTF_8));
    }
}

