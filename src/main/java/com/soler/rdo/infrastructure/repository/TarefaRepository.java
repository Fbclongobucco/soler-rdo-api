package com.soler.rdo.infrastructure.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.soler.rdo.infrastructure.entities_repository.TarefaInfraEntity;

public interface TarefaRepository extends JpaRepository<TarefaInfraEntity, Long> {
    List<TarefaInfraEntity> findByEtapaId(Long etapaId);
}
