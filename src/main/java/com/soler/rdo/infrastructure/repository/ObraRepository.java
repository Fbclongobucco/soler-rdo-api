package com.soler.rdo.infrastructure.repository;

import com.soler.rdo.core.domain.enums.StatusObra;
import com.soler.rdo.infrastructure.entities_repository.ObraInfraEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface ObraRepository extends JpaRepository<ObraInfraEntity, Long> {
    List<ObraInfraEntity> findByEmpresaId(Long empresaId);
    List<ObraInfraEntity> findByStatus(StatusObra status);
}
