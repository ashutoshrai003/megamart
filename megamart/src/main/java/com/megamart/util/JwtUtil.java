package com.megamart.util;

import com.megamart.security.JwtService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class JwtUtil {

    private final JwtService jwtService;

    public String generateToken(
            UserDetails userDetails) {
        return jwtService
                .generateToken(userDetails);
    }

    public String extractUsername(String token) {
        return jwtService
                .extractUsername(token);
    }

    public boolean validateToken(
            String token,
            UserDetails userDetails) {
        return jwtService
                .isTokenValid(token, userDetails);
    }
}