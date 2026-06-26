package com.soler.rdo.infrastructure.security;

import com.soler.rdo.application.dtos.auth.LoginRequestDto;
import com.soler.rdo.application.dtos.auth.LoginResponseDto;
import com.soler.rdo.application.dtos.auth.RefreshTokenRequestDto;
import com.soler.rdo.application.dtos.auth.RegisterRequestDto;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final AuthService authService;

    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    @PostMapping("/login")
    public ResponseEntity<LoginResponseDto> login(@Valid @RequestBody LoginRequestDto dto) {
        var response = authService.authenticate(dto.email(), dto.senha());
        return ResponseEntity.ok(toDto(response));
    }

    @PostMapping("/refresh")
    public ResponseEntity<LoginResponseDto> refresh(@Valid @RequestBody RefreshTokenRequestDto dto) {
        var response = authService.refreshToken(dto.refreshToken());
        return ResponseEntity.ok(toDto(response));
    }

    @PostMapping("/logout")
    public ResponseEntity<Void> logout(@Valid @RequestBody RefreshTokenRequestDto dto) {
        authService.logout(dto.refreshToken());
        return ResponseEntity.noContent().build();
    }

    @PostMapping("/register")
    public ResponseEntity<Void> register(@Valid @RequestBody RegisterRequestDto dto) {
        authService.registrar(dto.nome(), dto.email(), dto.senha(), dto.telefone());
        return ResponseEntity.status(HttpStatus.CREATED).build();
    }

    private LoginResponseDto toDto(AuthService.LoginResponse response) {
        return new LoginResponseDto(
                response.accessToken(),
                response.refreshToken(),
                response.tipo(),
                response.expiresAt()
        );
    }
}
