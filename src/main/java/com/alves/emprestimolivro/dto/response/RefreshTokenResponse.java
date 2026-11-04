package com.alves.emprestimolivro.dto.response;

public record RefreshTokenResponse(
        String accessToken,
        String refreshToken
) {
}
