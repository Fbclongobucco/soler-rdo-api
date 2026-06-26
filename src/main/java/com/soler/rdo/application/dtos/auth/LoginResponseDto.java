package com.soler.rdo.application.dtos.auth;

import java.time.LocalDateTime;

public record LoginResponseDto(
        String accessToken,
        String refreshToken,
        String tipo,
        LocalDateTime expiresAt
) {
}
