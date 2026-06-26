package com.soler.rdo.infrastructure.repository;

import com.soler.rdo.infrastructure.entities_repository.EtapaInfraEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface EtapaRepository extends JpaRepository<EtapaInfraEntity, Long> {
    List<EtapaInfraEntity> findByObraId(Long obraId);
}
