package com.megamart.auth_service.service;

import com.megamart.auth_service.dto.AuthResponse;
import com.megamart.auth_service.dto.LoginRequest;
import com.megamart.auth_service.dto.RegisterRequest;
import com.megamart.auth_service.entity.User;
import com.megamart.auth_service.entity.Role;
import com.megamart.auth_service.exception.UserAlreadyExistsException;
import com.megamart.auth_service.repo.UserRepo;
import com.megamart.auth_service.security.JwtUtil;
import jakarta.validation.Valid;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class AuthService {

    private static final Logger logger = LoggerFactory.getLogger(AuthService.class);

    private final UserRepo userRepo;
    private final PasswordEncoder passwordEncoder;
    private final JwtUtil jwtUtil;

    // 🔥 MANUAL CONSTRUCTOR (required because Lombok not working)
    public AuthService(UserRepo userRepo,
                       PasswordEncoder passwordEncoder,
                       JwtUtil jwtUtil) {
        this.userRepo = userRepo;
        this.passwordEncoder = passwordEncoder;
        this.jwtUtil = jwtUtil;
    }

    public String register(@Valid RegisterRequest registerRequest) {
        logger.info("User attempting to register: {}", registerRequest.getUserName());

        if (userRepo.existsByUserName(registerRequest.getUserName())) {
            logger.warn("Username already exists: {}", registerRequest.getUserName());
            throw new UserAlreadyExistsException("Username already present");
        }

        // Default role assignment if null → USER
        Role role = registerRequest.getRole() != null ? registerRequest.getRole() : Role.USER;

        User user = User.builder()
                .userName(registerRequest.getUserName())
                .password(passwordEncoder.encode(registerRequest.getPassword()))
                .role(role)
                .build();

        userRepo.save(user);

        logger.info("User registered successfully: {}", user.getUserName());

        return "User Created";
    }

    public AuthResponse login(@Valid LoginRequest loginRequest) {
        logger.info("User attempting to login: {}", loginRequest.getUserName());

        User user = userRepo.findByUserName(loginRequest.getUserName())
                .orElseThrow(() -> new RuntimeException("User Not Found"));

        if (!passwordEncoder.matches(loginRequest.getPassword(), user.getPassword())) {
            throw new RuntimeException("Invalid Credentials");
        }

        String token = jwtUtil.generateToken(user.getUserName(), user.getRole());

        logger.info("User logged in successfully: {}", user.getUserName());

        return AuthResponse.builder()
                .token(token)
                .userName(user.getUserName())
                .role(user.getRole())
                .build();
    }
}
