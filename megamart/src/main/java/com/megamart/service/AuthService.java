package com.megamart.service;

import com.megamart.dto.LoginRequest;
import com.megamart.dto.SignupRequest;
import com.megamart.dto.UserDTO;

public interface AuthService {

    UserDTO register(SignupRequest request);

    String login(LoginRequest request);
}