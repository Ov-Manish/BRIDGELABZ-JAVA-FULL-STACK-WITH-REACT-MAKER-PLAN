package com.example.user_service.controller;

import com.example.user_service.model.User;
import com.example.user_service.service.UserService;
import com.example.user_service.util.JwtUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/user")
public class UserController {

    @Autowired
    private UserService userService;

    @Autowired
    private JwtUtil jwtUtil;

//    GET CURRECT USER PROFILE DETAILS SAFELY

    @GetMapping("/profile")
    public ResponseEntity<?> getUserProfile(
            @RequestHeader(value = "Authorization", required = false) String tokenHeader,
            jakarta.servlet.http.HttpServletRequest request) {

        System.out.println("==== DEBUGGING HEADERS IN USER-SERVICE ====");
        java.util.Collections.list(request.getHeaderNames()).forEach(headerName -> {
            System.out.println("  " + headerName + " = " + request.getHeader(headerName));
        });
        System.out.println("=========================================");

        if (tokenHeader == null || !tokenHeader.startsWith("Bearer")){
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                    .body("Token is Missing or Token in Invalid. Received tokenHeader: " + tokenHeader);
        }

//        Extracting the token
        String token = tokenHeader.substring(7);
        if (!jwtUtil.validToken(token)){
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                    .body("Unauthorized Token : Invalid Token");
        }

//        Extracting Email

        try {
            String email = jwtUtil.extracEmail(token);
            User userProfile = userService.getProfileByEmail(email);
            return ResponseEntity.ok(userProfile);
        }catch (RuntimeException e){
            return  ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body(e.getMessage());
        }
    }

    // 📝 Update profile details
    @PutMapping("/update")
    public ResponseEntity<?> updateUserProfile(
            @RequestHeader("Authorization") String tokenHeader,
            @RequestBody User updatedDetails) {

        if (tokenHeader == null || !tokenHeader.startsWith("Bearer ")) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Missing or Invalid Authorization Header");
        }

        String token = tokenHeader.substring(7);
        if (!jwtUtil.validToken(token)) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Token has Expired or is Invalid");
        }

        try {
            String email = jwtUtil.extracEmail(token);
            User user = userService.updateUserProfile(email, updatedDetails);
            return ResponseEntity.ok(user);
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(e.getMessage());
        }
    }
}

