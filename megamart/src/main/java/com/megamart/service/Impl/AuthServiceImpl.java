package com.megamart.service.Impl;

import com.megamart.dto.LoginRequest;
import com.megamart.dto.SignupRequest;
import com.megamart.dto.UserDTO;
import com.megamart.entity.Role;
import com.megamart.entity.User;
import com.megamart.exception.UserNotFoundException;
import com.megamart.repository.UserRepository;
import com.megamart.security.JwtService;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthServiceImpl
        implements com.megamart.service.AuthService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;
    private final AuthenticationManager
            authenticationManager;
    private final ModelMapper modelMapper;

    @Override
    public UserDTO register(SignupRequest request) {
        if (userRepository.existsByEmail(
                request.getEmail())) {
            throw new RuntimeException(
                    "Email already exists!");
        }

        User user = new User();
        user.setName(request.getName());
        user.setEmail(request.getEmail());
        user.setPassword(passwordEncoder.encode(
                request.getPassword()));
        user.setPhone(request.getPhone());
        user.setAddress(request.getAddress());
        user.setRole(Role.ROLE_USER);

        User savedUser = userRepository.save(user);
        return modelMapper.map(savedUser,
                UserDTO.class);
    }

    @Override
    public String login(LoginRequest request) {
        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        request.getEmail(),
                        request.getPassword()));

        User user = userRepository
                .findByEmail(request.getEmail())
                .orElseThrow(() ->
                        new UserNotFoundException(
                                "User not found!"));

        return jwtService.generateToken(
                new org.springframework.security
                        .core.userdetails.User(
                        user.getEmail(),
                        user.getPassword(),
                        java.util.Collections
                                .singletonList(
                                        new org.springframework
                                                .security.core.authority
                                                .SimpleGrantedAuthority(
                                                user.getRole().name()))));
    }
}
