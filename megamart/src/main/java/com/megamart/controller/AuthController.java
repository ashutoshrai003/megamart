package com.megamart.controller;

import com.megamart.dto.LoginRequest;
import com.megamart.dto.SignupRequest;
import com.megamart.payload.ApiResponse;
import com.megamart.service.AuthService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthService authService;

    @PostMapping("/register")
    public ResponseEntity<ApiResponse> register(
            @Valid @RequestBody
            SignupRequest request) {
        return new ResponseEntity<>(
                new ApiResponse(
                        "User registered successfully!",
                        true,
                        authService.register(request)),
                HttpStatus.CREATED);
    }

    @PostMapping("/login")
    public ResponseEntity<ApiResponse> login(
            @Valid @RequestBody
            LoginRequest request) {
        return ResponseEntity.ok(
                new ApiResponse(
                        "Login successful!",
                        true,
                        authService.login(request)));
    }
}