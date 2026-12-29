package com.example.bankmanagement.security.api.dto;

public record LoginResponse(
        String accessToken,
        String refreshToken
) {
}
