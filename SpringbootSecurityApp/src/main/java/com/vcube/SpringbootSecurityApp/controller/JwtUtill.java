package com.vcube.SpringbootSecurityApp.controller;

import java.util.Date;

import javax.crypto.SecretKey;

import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.security.Keys;

public class JwtUtill {

    private static final String SECRET_KEY = "sivareddysivareddysivareddySivareddy";

    private static final SecretKey key = Keys.hmacShaKeyFor(SECRET_KEY.getBytes());

    // ✅ Generate Token
    public static String generateToken(String username) {

        long expTime = System.currentTimeMillis() + (1000 * 60 * 1);

        return Jwts.builder()
                .subject(username)
                .issuedAt(new Date())
                .expiration(new Date(expTime))
                .signWith(key)
                .compact();
    }

    // ✅ Validate Token (FIXED)
    public static boolean validateToken(String token) {
        try {

            Jwts.parser()
                    .verifyWith(key)
                    .build()
                    .parseSignedClaims(token);

            return true;

        } catch (Exception e) {
            System.out.println("Invalid Token: " + e.getMessage());
        }

        return false;
    }

    // ✅ Extract Username (Optional but useful)
    public static String extractUsername(String token) {
        Claims claims = Jwts.parser()
                .verifyWith(key)
                .build()
                .parseSignedClaims(token)
                .getPayload();

        return claims.getSubject();
    }
}