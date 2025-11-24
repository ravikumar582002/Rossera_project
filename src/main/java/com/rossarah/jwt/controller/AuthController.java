package com.rossarah.jwt.controller;

import com.rossarah.jwt.dto.JwtResponse;
import com.rossarah.jwt.dto.LoginRequest;
import com.rossarah.jwt.dto.SignupRequest;
import com.rossarah.jwt.entity.User;
import com.rossarah.jwt.service.UserService;
import com.rossarah.jwt.util.JwtUtil;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
@CrossOrigin(origins = "*")
public class AuthController {
    
    @Autowired
    private UserService userService;
    
    @Autowired
    private JwtUtil jwtUtil;
    
    @PostMapping("/signup")
    public ResponseEntity<?> registerUser(@Valid @RequestBody SignupRequest signupRequest) {
        try {
            User user = userService.registerUser(signupRequest);
            String token = jwtUtil.generateToken(user.getUserName());
            
            JwtResponse jwtResponse = new JwtResponse(
                token,
                user.getUserName(),
                user.getEmailId()
            );
            
            return ResponseEntity.ok(jwtResponse);
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body("Error: " + e.getMessage());
        }
    }
    
    @PostMapping("/login")
    public ResponseEntity<?> authenticateUser(@Valid @RequestBody LoginRequest loginRequest) {
        try {
            User user = userService.validateCredentials(
                    loginRequest.getUsername(),
                    loginRequest.getPassword()
            );
            
            String token = jwtUtil.generateToken(user.getUserName());
            
            JwtResponse jwtResponse = new JwtResponse(
                token,
                user.getUserName(),
                user.getEmailId()
            );
            
            return ResponseEntity.ok(jwtResponse);
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                    .body("Error: Invalid username or password");
        }
    }
    
    @GetMapping("/test")
    public ResponseEntity<String> test() {
        return ResponseEntity.ok("JWT Auth API is working!");
    }
}

