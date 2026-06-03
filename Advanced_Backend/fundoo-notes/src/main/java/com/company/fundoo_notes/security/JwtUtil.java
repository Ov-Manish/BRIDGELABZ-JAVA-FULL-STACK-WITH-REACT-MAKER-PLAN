package com.company.fundoo_notes.security;



import com.company.fundoo_notes.constants.AppConstants;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwt;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import java.security.Key;
import java.util.Date;


//  JWT is a @Component - a Spring bean that generates and validates JWT TTOEN
//  JWT = Header.Payload.Signature
//  Header : algorithm type
//  Payload : Claims (UserId, Email , expiry)
//  Signature : HMAC-SHA256 of Header + Payload using secret key
//  No Database lookup needed to validate - Signature verification is enough

@Slf4j
@Component
public class JwtUtil {

    @Value("${jwt.secret}")
    private String jwtSecret;


//    Generate a signin key from the secret
    public Key getSigninKey(){  // Generates secret key used for signing JWT
        return Keys.hmacShaKeyFor(jwtSecret.getBytes());
    }

//    Generate JWT TOKEN for a User
    public String generateToken(String email , Long userId){
        return Jwts.builder()
                .setSubject(email) // Stores Email in TOKEN
                .claim("userId", userId) // Adding Custome data like userID
                .setIssuedAt(new Date()) // this value is Stored when TOKEN was created
                .setExpiration(new Date(System.currentTimeMillis() + AppConstants.JWT_EXPIRY_MS))   // When Token Expires
                .signWith(getSigninKey() , SignatureAlgorithm.HS256) // Its create the signature part of JWT without signature anyone can modify Token
                .compact();

    }

//    Extraacts Email from Token
    public String extractEmail(String token ){
        return extractClaims(token).getSubject();
    }

//    Extract userId from token
    public Long extractUserId(String token){
        return extractClaims(token).get("userId" , Long.class);
    }


//    Validate token - checks signature _ expiry

    public boolean validateToken(String token){
        try{
            extractClaims(token);
            return true;
        }catch (Exception ex){
            return  false;
        }
    }

//    Checking If Token is Expired
    public boolean isTokenExpired(String token){
        return extractClaims(token).getExpiration().before(new Date());
    }

    private Claims  extractClaims(String token){
        return  Jwts.parserBuilder()
                .setSigningKey(getSigninKey())
                .build()
                .parseClaimsJws(token)
                .getBody();
    }



}