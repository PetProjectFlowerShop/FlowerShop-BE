package com.flowershop.authservice.controller;

import com.flowershop.authservice.dto.auth.LoginRequest;
import com.flowershop.authservice.dto.auth.LoginResponseDto;
import com.flowershop.authservice.dto.auth.PasswordRecoveryRequest;
import com.flowershop.authservice.dto.auth.PasswordResetDto;
import com.flowershop.authservice.dto.auth.RegisterRequest;
import com.flowershop.authservice.dto.auth.AuthResponse;
import com.flowershop.authservice.dto.auth.GoogleLoginRequest;
import com.flowershop.authservice.service.auth.PasswordRecoveryService;
import com.flowershop.authservice.service.auth.AuthService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
public class AuthController {
    private final AuthService authService;
    private final PasswordRecoveryService passwordRecoveryService;

    @PostMapping("/register")
    @ResponseStatus(HttpStatus.CREATED)
    public AuthResponse register(@Valid @RequestBody RegisterRequest registerRequest) {
        return authService.register(registerRequest);
    }

    @PostMapping("/login")
    public LoginResponseDto login(@Valid @RequestBody LoginRequest request) {
        return authService.login(request);
    }

    @PostMapping("/google")
    public ResponseEntity<AuthResponse> loginWithGoogle(@RequestBody GoogleLoginRequest request) {
        return ResponseEntity.ok(authService.loginOrRegisterWithGoogle(request.credential()));
    }

    @PostMapping("/password-recovery/request")
    @ResponseStatus(HttpStatus.OK)
    public void requestPasswordRecovery(@Valid @RequestBody PasswordRecoveryRequest request) {
        passwordRecoveryService.requestPasswordRecovery(request.email());
    }

    @PostMapping("/password-recovery/confirm")
    @ResponseStatus(HttpStatus.OK)
    public void confirmPasswordRecovery(@RequestParam String token, @RequestBody @Valid PasswordResetDto passwordResetDto){
        passwordRecoveryService.confirmPassword(token, passwordResetDto);
    }
}
