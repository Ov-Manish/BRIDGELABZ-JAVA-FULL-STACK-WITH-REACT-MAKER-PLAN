package com.fundoo.auth.controller;

import com.fundoo.auth.dto.LoginRequest;
import com.fundoo.auth.model.User;
import com.fundoo.auth.service.AuthService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/auth")
public class AuthController {

    @Autowired
    private AuthService authService;

    @PostMapping("/register")
    public ResponseEntity<?> registerUser(@RequestBody User user) {
        User registeredUser = authService.registerUser(user);
        return ResponseEntity.ok(registeredUser);
    }

    @PostMapping("/login")
    public ResponseEntity<?> loginUser(@RequestBody LoginRequest loginRequest) {
        String token = authService.loginUser(loginRequest.getEmail(), loginRequest.getPassword());

        // Wrap token nicely inside a JSON response map
        Map<String, String> response = new HashMap<>();
        response.put("token", token);
        response.put("message", "Login successful!");

        return ResponseEntity.ok(response);
    }
}