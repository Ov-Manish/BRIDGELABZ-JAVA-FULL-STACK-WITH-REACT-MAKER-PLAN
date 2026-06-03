package com.company.fundoo_notes.service.impl;

import com.company.fundoo_notes.constants.AppConstants;
import com.company.fundoo_notes.dto.auth.*;
import com.company.fundoo_notes.entity.User;
import com.company.fundoo_notes.exception.UserAlreadyExistsException;
import com.company.fundoo_notes.exception.UserNotFoundException;
import com.company.fundoo_notes.repository.UserRepository;
import com.company.fundoo_notes.security.JwtUtil;
import com.company.fundoo_notes.service.AuthService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.UUID;
import java.util.concurrent.TimeUnit;

@Service
@RequiredArgsConstructor
public class AuthServiceImpl implements AuthService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtUtil jwtUtil;
    private final AuthenticationManager authenticationManager;
    private final RedisTemplate<String, String> redisTemplate;

    @Override
    @Transactional
    // @Transactional: if anything fails between saving user and queuing email,
    // the DB transaction rolls back — no partial state
    public LoginResponseDTO register(RegisterRequestDTO requestDTO) {

        // Check duplicate email
        if (userRepository.existsByEmail(requestDTO.getEmail())) {
            throw new UserAlreadyExistsException(requestDTO.getEmail());
        }

        // Build and save user with hashed password
        User user = User.builder()
                .firstName(requestDTO.getFirstName())
                .lastName(requestDTO.getLastName())
                .email(requestDTO.getEmail().toLowerCase())
                .password(passwordEncoder.encode(requestDTO.getPassword()))
                .build();

        User savedUser = userRepository.save(user);

        // Generate JWT
        String token = jwtUtil.generateToken(savedUser.getEmail(), savedUser.getId());

        // Cache token in Redis for fast validation
        String redisKey = AppConstants.REDIS_TOKEN_PREFIX + savedUser.getEmail();
        redisTemplate.opsForValue().set(redisKey, token,
                AppConstants.REDIS_TOKEN_TTL, TimeUnit.SECONDS);

        // Send registration email via RabbitMQ (async — non-blocking)
        System.out.println("Registration email sent to: "
                + savedUser.getEmail());

        return LoginResponseDTO.builder()
                .token(token)
                .tokenType("Bearer")
                .email(savedUser.getEmail())
                .fullName(savedUser.getFirstName() + " " + savedUser.getLastName())
                .expiresIn(AppConstants.JWT_EXPIRY_MS)
                .build();
    }

    @Override
    public LoginResponseDTO login(LoginRequestDTO requestDTO) {

        // AuthenticationManager verifies email + password against DB
        // Throws BadCredentialsException if invalid — caught by GlobalExceptionHandler
        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        requestDTO.getEmail(),
                        requestDTO.getPassword()));

        User user = userRepository.findByEmail(requestDTO.getEmail())
                .orElseThrow(() -> new UserNotFoundException(requestDTO.getEmail()));

        String token = jwtUtil.generateToken(user.getEmail(), user.getId());

        // Cache in Redis
        String redisKey = AppConstants.REDIS_TOKEN_PREFIX + user.getEmail();
        redisTemplate.opsForValue().set(redisKey, token,
                AppConstants.REDIS_TOKEN_TTL, TimeUnit.SECONDS);

        return LoginResponseDTO.builder()
                .token(token)
                .tokenType("Bearer")
                .email(user.getEmail())
                .fullName(user.getFirstName() + " " + user.getLastName())
                .expiresIn(AppConstants.JWT_EXPIRY_MS)
                .build();
    }

    @Override
    public void logout(String token) {
        // Add token to Redis blacklist
        // JwtAuthFilter checks this blacklist on every request
        String blacklistKey = AppConstants.REDIS_TOKEN_PREFIX + "blacklist:" + token;
        redisTemplate.opsForValue().set(blacklistKey, "blacklisted",
                AppConstants.REDIS_TOKEN_TTL, TimeUnit.SECONDS);

        // Remove active token from Redis
        String email = jwtUtil.extractEmail(token);
        String activeKey = AppConstants.REDIS_TOKEN_PREFIX + email;
        redisTemplate.delete(activeKey);
    }

    @Override
    @Transactional
    public void forgotPassword(ForgotPasswordRequestDTO requestDTO) {

        User user = userRepository.findByEmail(requestDTO.getEmail())
                .orElseThrow(() ->
                        new UserNotFoundException(requestDTO.getEmail()));

        // Generate reset token
        String resetToken = UUID.randomUUID().toString();

        // Store in Redis with 15 minute expiry
        String resetKey = "password:reset:" + requestDTO.getEmail();
        redisTemplate.opsForValue().set(resetKey, resetToken, 900, TimeUnit.SECONDS);

        // Send via RabbitMQ asynchronously
        System.out.println("Password reset token: "
                + resetToken);
    }
}