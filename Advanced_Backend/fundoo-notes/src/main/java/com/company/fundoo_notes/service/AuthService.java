package com.company.fundoo_notes.service;

import com.company.fundoo_notes.dto.auth.*;

public interface AuthService {
    LoginResponseDTO register(RegisterRequestDTO requestDTO);
    LoginResponseDTO login(LoginRequestDTO requestDTO);
    void logout(String token);
    void forgotPassword(ForgotPasswordRequestDTO requestDTO);
}