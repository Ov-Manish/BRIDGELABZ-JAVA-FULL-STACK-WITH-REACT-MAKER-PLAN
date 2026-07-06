package com.fundoo.auth.service;

import com.fundoo.auth.config.JwtUtil;
import com.fundoo.auth.model.User;
import com.fundoo.auth.repository.UserRepository;
import com.fundoo.auth.exception.UserAlreadyExistsException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class AuthService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private JwtUtil jwtUtil;

    public User registerUser(User user) {
        if (userRepository.findByEmail(user.getEmail()).isPresent()) {
            throw new UserAlreadyExistsException("This email already exists, try different one");
        }
        // Encrypting password using the PasswordEncoder bean from AuthConfig
        user.setPassword(passwordEncoder.encode(user.getPassword()));
        return userRepository.save(user);
    }

    public String loginUser(String email, String plainPassword) {
        Optional<User> foundUser = userRepository.findByEmail(email);

        if (foundUser.isPresent()) {
            // Check if the input plain password matches the BCrypt hash in DB
            if (passwordEncoder.matches(plainPassword, foundUser.get().getPassword())) {
                // If yes, hand them a freshly minted JWT token
                return jwtUtil.generateToken(email);
            }
        }
        throw new RuntimeException("Invalid email or password credentials provided");
    }
}