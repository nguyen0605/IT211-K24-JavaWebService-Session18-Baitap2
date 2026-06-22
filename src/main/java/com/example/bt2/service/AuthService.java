package com.example.bt2.service;

import com.example.bt2.domain.User;
import com.example.bt2.domain.UserRole;
import com.example.bt2.dto.auth.LoginRequest;
import com.example.bt2.dto.auth.RegisterRequest;
import com.example.bt2.dto.auth.TokenResponse;
import com.example.bt2.dto.user.UserResponse;
import com.example.bt2.exception.BadRequestException;
import com.example.bt2.repository.UserRepository;
import com.example.bt2.security.JwtService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Slf4j
@Service
@RequiredArgsConstructor
public class AuthService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final AuthenticationManager authenticationManager;
    private final JwtService jwtService;

    public UserResponse register(RegisterRequest request) {
        if (userRepository.existsByEmail(request.getEmail())) {
            throw new BadRequestException("Email Ä‘Ã£ tá»“n táº¡i");
        }
        if (userRepository.existsByPhone(request.getPhone())) {
            throw new BadRequestException("Sá»‘ Ä‘iá»‡n thoáº¡i Ä‘Ã£ tá»“n táº¡i");
        }

        UserRole role = resolveRegisterRole(request.getRole());
        User user = userRepository.save(User.builder()
            .phone(request.getPhone())
            .email(request.getEmail())
            .password(passwordEncoder.encode(request.getPassword()))
            .role(role)
            .build());

        log.info("ÄÃ£ Ä‘Äƒng kÃ½ tÃ i khoáº£n má»›i: email={}, role={}", user.getEmail(), user.getRole().name());
        return toUserResponse(user);
    }

    public TokenResponse login(LoginRequest request) {
        authenticationManager.authenticate(
            new UsernamePasswordAuthenticationToken(request.getEmail(), request.getPassword())
        );

        User user = userRepository.findByEmail(request.getEmail())
            .orElseThrow(() -> new BadRequestException("ThÃ´ng tin Ä‘Äƒng nháº­p khÃ´ng há»£p lá»‡"));

        log.info("NgÆ°á»i dÃ¹ng Ä‘Äƒng nháº­p thÃ nh cÃ´ng: email={}, role={}", user.getEmail(), user.getRole().name());

        return TokenResponse.builder()
            .accessToken(jwtService.generateAccessToken(user))
            .refreshToken(jwtService.generateRefreshToken(user))
            .tokenType("Bearer")
            .user(toUserResponse(user))
            .build();
    }

    private UserRole resolveRegisterRole(String requestedRole) {
        if (requestedRole == null || requestedRole.isBlank()) {
            return UserRole.ROLE_USER;
        }
        try {
            UserRole role = UserRole.valueOf(requestedRole.trim().toUpperCase());
            if (role == UserRole.ROLE_ADMIN || role == UserRole.ROLE_STAFF) {
                throw new BadRequestException("KhÃ´ng Ä‘Æ°á»£c tá»± Ä‘Äƒng kÃ½ tÃ i khoáº£n ADMIN hoáº·c STAFF");
            }
            return role;
        } catch (IllegalArgumentException ex) {
            throw new BadRequestException("Role khÃ´ng há»£p lá»‡");
        }
    }

    public UserResponse toUserResponse(User user) {
        return UserResponse.builder()
            .id(user.getId())
            .phone(user.getPhone())
            .email(user.getEmail())
            .role(user.getRole().name())
            .build();
    }
}

