package com.company.fundoo_notes.controller;

import com.company.fundoo_notes.constants.AppConstants;
import com.company.fundoo_notes.dto.ApiResponseDTO;
import com.company.fundoo_notes.dto.auth.*;
import com.company.fundoo_notes.service.AuthService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping(AppConstants.AUTH_BASE)
@RequiredArgsConstructor
public class AuthController {

    private final AuthService authService;

    // POST /api/v1/auth/register
    @PostMapping("/register")
    public ResponseEntity<ApiResponseDTO<LoginResponseDTO>> register(
            @Valid @RequestBody RegisterRequestDTO requestDTO) {

        LoginResponseDTO response = authService.register(requestDTO);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponseDTO.success(AppConstants.REGISTER_SUCCESS, response));
    }

    // POST /api/v1/auth/login
    @PostMapping("/login")
    public ResponseEntity<ApiResponseDTO<LoginResponseDTO>> login(
            @Valid @RequestBody LoginRequestDTO requestDTO) {

        LoginResponseDTO response = authService.login(requestDTO);
        return ResponseEntity.ok(
                ApiResponseDTO.success(AppConstants.LOGIN_SUCCESS, response));
    }

    // POST /api/v1/auth/logout
    @PostMapping("/logout")
    public ResponseEntity<ApiResponseDTO<Void>> logout(
            @RequestHeader("Authorization") String authHeader) {

        String token = authHeader.substring(7);
        authService.logout(token);
        return ResponseEntity.ok(
                ApiResponseDTO.success(AppConstants.LOGOUT_SUCCESS));
    }

    // POST /api/v1/auth/forgot-password
    @PostMapping("/forgot-password")
    public ResponseEntity<ApiResponseDTO<Void>> forgotPassword(
            @Valid @RequestBody ForgotPasswordRequestDTO requestDTO) {

        authService.forgotPassword(requestDTO);
        return ResponseEntity.ok(
                ApiResponseDTO.success(AppConstants.PASSWORD_RESET_SENT));
    }
}