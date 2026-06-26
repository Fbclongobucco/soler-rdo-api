package com.soler.rdo.infrastructure.repository;

import com.soler.rdo.infrastructure.entities_repository.EmpresaInfraEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface EmpresaRepository extends JpaRepository<EmpresaInfraEntity, Long> {
    Optional<EmpresaInfraEntity> findByCnpj(String cnpj);
    Optional<EmpresaInfraEntity> findByEmail(String email);
    boolean existsByCnpj(String cnpj);
    boolean existsByEmail(String email);
}
