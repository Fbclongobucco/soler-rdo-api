package com.soler.rdo.infrastructure.security;

import com.soler.rdo.core.domain.entity.Usuario;
import com.soler.rdo.core.domain.enums.PapelUsuario;
import com.soler.rdo.core.exception.AcessoNegadoException;
import com.soler.rdo.core.exception.EntidadeNaoEncontradaException;
import com.soler.rdo.core.usecases.UsuarioUseCase;
import com.soler.rdo.infrastructure.entities_repository.RefreshTokenEntity;
import com.soler.rdo.infrastructure.entities_repository.UsuarioInfraEntity;
import com.soler.rdo.infrastructure.repository.RefreshTokenRepository;
import com.soler.rdo.infrastructure.repository.UsuarioRepository;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.time.LocalDateTime;

@Service
public class AuthService {

    private final AuthenticationManager authenticationManager;
    private final JwtTokenProvider jwtTokenProvider;
    private final RefreshTokenRepository refreshTokenRepository;
    private final UsuarioRepository usuarioRepository;
    private final UsuarioUseCase usuarioUseCase;

    public AuthService(AuthenticationManager authenticationManager,
                       JwtTokenProvider jwtTokenProvider,
                       RefreshTokenRepository refreshTokenRepository,
                       UsuarioRepository usuarioRepository,
                       UsuarioUseCase usuarioUseCase) {
        this.authenticationManager = authenticationManager;
        this.jwtTokenProvider = jwtTokenProvider;
        this.refreshTokenRepository = refreshTokenRepository;
        this.usuarioRepository = usuarioRepository;
        this.usuarioUseCase = usuarioUseCase;
    }

    @Transactional
    public LoginResponse authenticate(String email, String senha) {
        try {
            authenticationManager.authenticate(
                    new UsernamePasswordAuthenticationToken(email, senha));
        } catch (BadCredentialsException e) {
            throw new AcessoNegadoException("E-mail ou senha inválidos");
        }

        var usuario = usuarioRepository.findByEmail(email)
                .orElseThrow(() -> new EntidadeNaoEncontradaException("Usuario", email));

        String role = usuario.getPapel() != null ? usuario.getPapel().name() : "VISUALIZADOR";
        String accessToken = jwtTokenProvider.generateAccessToken(email, role);
        String refreshToken = jwtTokenProvider.generateRefreshToken(email);
        LocalDateTime expiresAt = jwtTokenProvider.getExpirationFromToken(refreshToken);

        limparTokensAntigos(usuario.getId());
        salvarRefreshToken(usuario, refreshToken, expiresAt);

        return new LoginResponse(accessToken, refreshToken, "Bearer",
                jwtTokenProvider.getExpirationFromToken(accessToken));
    }

    @Transactional
    public LoginResponse refreshToken(String rawRefreshToken) {
        if (!jwtTokenProvider.isTokenValid(rawRefreshToken)) {
            throw new AcessoNegadoException("Refresh token inválido ou expirado");
        }

        String tokenHash = hashToken(rawRefreshToken);
        var storedToken = refreshTokenRepository.findByTokenHash(tokenHash)
                .orElseThrow(() -> new AcessoNegadoException("Refresh token não encontrado"));

        if (storedToken.getRevogado()) {
            throw new AcessoNegadoException("Refresh token revogado");
        }

        if (storedToken.getExpiresAt().isBefore(LocalDateTime.now())) {
            throw new AcessoNegadoException("Refresh token expirado");
        }

        storedToken.setRevogado(true);
        refreshTokenRepository.save(storedToken);

        String email = jwtTokenProvider.getEmailFromToken(rawRefreshToken);
        var usuario = usuarioRepository.findByEmail(email)
                .orElseThrow(() -> new EntidadeNaoEncontradaException("Usuario", email));

        String role = usuario.getPapel() != null ? usuario.getPapel().name() : "VISUALIZADOR";
        String newAccessToken = jwtTokenProvider.generateAccessToken(email, role);
        String newRefreshToken = jwtTokenProvider.generateRefreshToken(email);
        LocalDateTime newExpiresAt = jwtTokenProvider.getExpirationFromToken(newRefreshToken);

        salvarRefreshToken(usuario, newRefreshToken, newExpiresAt);

        return new LoginResponse(newAccessToken, newRefreshToken, "Bearer",
                jwtTokenProvider.getExpirationFromToken(newAccessToken));
    }

    @Transactional
    public void logout(String rawRefreshToken) {
        String tokenHash = hashToken(rawRefreshToken);
        refreshTokenRepository.findByTokenHash(tokenHash).ifPresent(token -> {
            token.setRevogado(true);
            refreshTokenRepository.save(token);
        });
    }

    @Transactional
    public Usuario registrar(String nome, String email, String senha, String telefone) {
        if (usuarioRepository.existsByEmail(email)) {
            throw new AcessoNegadoException("E-mail já cadastrado");
        }

        var usuario = new Usuario();
        usuario.setNome(nome);
        usuario.setEmail(email);
        usuario.setSenha(senha);
        usuario.setTelefone(telefone);
        usuario.setAtivo(true);
        usuario.setPapel(PapelUsuario.VISUALIZADOR);

        try {
            return usuarioUseCase.criar(usuario);
        } catch (com.soler.rdo.core.exception.DomainException e) {
            throw new AcessoNegadoException(e.getMessage());
        }
    }

    private void salvarRefreshToken(UsuarioInfraEntity usuario, String rawToken, LocalDateTime expiresAt) {
        var entity = new RefreshTokenEntity();
        entity.setTokenHash(hashToken(rawToken));
        entity.setUsuario(usuario);
        entity.setExpiresAt(expiresAt);
        entity.setRevogado(false);
        entity.setCriadoEm(LocalDateTime.now());
        refreshTokenRepository.save(entity);
    }

    private void limparTokensAntigos(Long usuarioId) {
        refreshTokenRepository.deleteByUsuarioId(usuarioId);
    }

    private String hashToken(String token) {
        try {
            MessageDigest digest = MessageDigest.getInstance("SHA-256");
            byte[] hash = digest.digest(token.getBytes(StandardCharsets.UTF_8));
            StringBuilder hex = new StringBuilder();
            for (byte b : hash) {
                hex.append(String.format("%02x", b));
            }
            return hex.toString();
        } catch (NoSuchAlgorithmException e) {
            throw new RuntimeException("SHA-256 não disponível", e);
        }
    }

    public record LoginResponse(String accessToken, String refreshToken, String tipo,
                                 LocalDateTime expiresAt) {
    }
}
