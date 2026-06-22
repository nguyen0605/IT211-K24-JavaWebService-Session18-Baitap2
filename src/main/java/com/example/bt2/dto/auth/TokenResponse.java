package com.example.bt2.dto.auth;

import com.example.bt2.dto.user.UserResponse;
import lombok.Builder;

@Builder
public record TokenResponse(
    String accessToken,
    String refreshToken,
    String tokenType,
    UserResponse user
) {
}

