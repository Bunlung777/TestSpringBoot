package com.Napat.temp.utils;

import java.util.Date;

import javax.crypto.SecretKey;
import javax.crypto.spec.SecretKeySpec;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;

@Component
public class JwTUtils {
    @Value("${jwt.secret:myVeryLongSecretKeyForJWTTokenHere1234567890abcdef}")
    private String jwtSecret;

    @Value("${jwt.expiration:86400000}")
    private Long jwtExpiration;

    private SecretKey getSigningKey(){
        byte[] keyBytes = jwtSecret.getBytes();
        return new SecretKeySpec(keyBytes,"HmacSHA256");
    }
    public String generateToken(String email){
        Date now = new Date();
        Date expiryDate = new Date(now.getTime() + jwtExpiration);

        return Jwts.builder()  
                .subject(email)
                .issuedAt(now)
                .expiration(expiryDate)
                .signWith(getSigningKey())
                .compact();
    }
    // Extract email from token 
    public String getEmailFromToken(String token){
        Claims claims = Jwts.parser()
                .verifyWith(getSigningKey())
                .build()
                .parseSignedClaims(token)
                .getPayload();
        return claims.getSubject();
    }
    public boolean isTokenValid(String token){
        try {
            Jwts.parser()
                .verifyWith(getSigningKey())
                .build()
                .parseSignedClaims(token);
            return true;
        } catch (Exception e) { 
            return false;
        }
    }
    // check token expired
    public boolean isTokenExpired(String token){
        try{
        Claims claims = Jwts.parser()
                .verifyWith(getSigningKey())
                .build()
                .parseSignedClaims(token)           
                .getPayload();
            return claims.getExpiration().before(new Date());
        } catch (Exception e){
            return true;
        }
    }
}
