package com.megamart.auth_service.controller;

import com.megamart.auth_service.dto.AuthResponse;
import com.megamart.auth_service.dto.LoginRequest;
import com.megamart.auth_service.dto.RegisterRequest;
import com.megamart.auth_service.service.AuthService;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/auth")
@AllArgsConstructor
public class AuthController {
    @Autowired
     private final AuthService authService;

    @PostMapping("/register")
    public ResponseEntity<String> userRegister(@Valid @RequestBody RegisterRequest registerRequest){
        String message = authService.register(registerRequest);
        return ResponseEntity.status(HttpStatus.CREATED).body(message);
    }

    @PostMapping("/login")
    public ResponseEntity<AuthResponse> userLogin(@Valid @RequestBody LoginRequest loginRequest){
        AuthResponse authResponse=authService.login(loginRequest);
        return ResponseEntity.ok(authResponse);
    }


}
