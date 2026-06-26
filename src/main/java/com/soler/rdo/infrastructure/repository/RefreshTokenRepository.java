package com.soler.rdo.infrastructure.repository;

import com.soler.rdo.infrastructure.entities_repository.RefreshTokenEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;

import java.time.LocalDateTime;
import java.util.Optional;

public interface RefreshTokenRepository extends JpaRepository<RefreshTokenEntity, Long> {

    Optional<RefreshTokenEntity> findByTokenHash(String tokenHash);

    @Modifying
    @Query("delete from RefreshTokenEntity r where r.usuario.id = :usuarioId")
    void deleteByUsuarioId(Long usuarioId);

    @Modifying
    @Query("delete from RefreshTokenEntity r where r.expiresAt < :now or r.revogado = true")
    void deleteAllExpiredOrRevoked(LocalDateTime now);
}
