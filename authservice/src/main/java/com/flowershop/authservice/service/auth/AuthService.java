package com.flowershop.authservice.service.auth;

import com.flowershop.authservice.dto.auth.AuthResponse;
import com.flowershop.authservice.dto.auth.GoogleLoginOrRegisterDTO;
import com.flowershop.authservice.dto.auth.RegisterRequest;
import com.flowershop.authservice.dto.auth.LoginRequest;
import com.flowershop.authservice.dto.auth.LoginResponseDto;
import com.flowershop.authservice.entity.User;
import com.flowershop.authservice.entity.AuthProvider;
import com.flowershop.authservice.entity.Role;
import com.flowershop.authservice.exceptions.BadCredentialsException;
import com.flowershop.authservice.exceptions.EmailAlreadyExistsException;
import com.flowershop.authservice.exceptions.InvalidGoogleTokenException;
import com.flowershop.authservice.exceptions.TooManyAttemptsException;
import com.flowershop.authservice.exceptions.constrains.ApiErrorMessage;
import com.flowershop.authservice.repository.UserRepository;
import com.flowershop.authservice.utils.JwtUtils;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;

import java.util.Locale;
import java.util.Objects;
import java.util.Optional;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthService {
    private final JwtUtils jwtUtils;
    private final PasswordEncoder passwordEncoder;
    private final UserRepository userRepository;
    private final GoogleAuthService googleAuthService;
    private final RateLimitingService rateLimitingService;

    @Transactional
    public AuthResponse register(RegisterRequest request) {
        String normalizedEmail = normalizeEmail(request.getEmail());

        if (userRepository.existsByEmail(normalizedEmail)) {
            throw new EmailAlreadyExistsException(
                String.format("Email '%s' is already registered",
                    normalizedEmail));
        }

        User user = User.builder()
            .email(normalizedEmail)
            .password(passwordEncoder.encode(request.getPassword()))
            .authProvider(AuthProvider.LOCAL)
            .role(Role.ROLE_USER)
            .isMarketingAllowed(request.getIsMarketingAllow())
            .build();
        userRepository.save(user);
        return new AuthResponse(jwtUtils.generateToken(normalizedEmail, user.getRole().name()));
    }

    public LoginResponseDto login(LoginRequest request) {
        String email = normalizeEmail(request.getEmail());

        if (rateLimitingService.isBlocked(email)) {
            throw new TooManyAttemptsException();
        }

        User user = userRepository.findByEmail(email)
            .orElseThrow(() -> failedLogin(email));

        if (user.getPassword() == null ||
            !passwordEncoder.matches(request.getPassword(), user.getPassword())) {
            throw failedLogin(email);
        }

        rateLimitingService.resetAttempts(email);

        String role = user.getRole().name();
        String jwtToken = jwtUtils.generateToken(email, role);

        return new LoginResponseDto(jwtToken, role);
    }

    private BadCredentialsException failedLogin(String email) {
        rateLimitingService.recordFailedAttempts(email);
        return new BadCredentialsException(ApiErrorMessage.INVALID_CREDENTIALS.getMessage());
    }

    @Transactional
    public AuthResponse loginOrRegisterWithGoogle(String credential) {
        GoogleLoginOrRegisterDTO request = googleAuthService.loginWithGoogle(credential);
        if (request == null) {
            throw new InvalidGoogleTokenException("Unauthorized");
        }
        Optional<User> user = userRepository.findByProviderIdAndEmail(request.providerId(), request.email());
        if (user.isPresent()) {
            return new AuthResponse(jwtUtils.generateToken(user.get().getEmail(), user.get().getRole().name()));
        }
        String fullName = Stream.of(request.firstName(), request.lastName())
            .filter(Objects::nonNull)
            .map(String::trim)
            .filter(name -> !name.isEmpty())
            .collect(Collectors.joining(" "));

        User newUser = User.builder()
            .fullName(fullName)
            .email(request.email())
            .providerId(request.providerId())
            .authProvider(AuthProvider.GOOGLE)
            .role(Role.ROLE_USER)
            .isMarketingAllowed(true)
            .build();
        userRepository.save(newUser);
        return new AuthResponse(jwtUtils.generateToken(newUser.getEmail(), newUser.getRole().name()));
    }

    private String normalizeEmail(String email) {
        return email == null ? null : email.trim().toLowerCase(Locale.ROOT);
    }
}
