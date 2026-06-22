package com.example.bt2.dto.user;

import lombok.Builder;

@Builder
public record UserResponse(
    Long id,
    String phone,
    String email,
    String role
) {
}

