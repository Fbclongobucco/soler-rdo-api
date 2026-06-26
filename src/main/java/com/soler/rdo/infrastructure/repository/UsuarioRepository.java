package com.soler.rdo.infrastructure.repository;

import com.soler.rdo.infrastructure.entities_repository.UsuarioInfraEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.Optional;

public interface UsuarioRepository extends JpaRepository<UsuarioInfraEntity, Long> {
    Optional<UsuarioInfraEntity> findByEmail(String email);
    List<UsuarioInfraEntity> findByEmpresaId(Long empresaId);
    boolean existsByEmail(String email);
}
