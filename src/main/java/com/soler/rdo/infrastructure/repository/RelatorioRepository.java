package com.soler.rdo.infrastructure.repository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.soler.rdo.core.domain.enums.StatusRelatorio;
import com.soler.rdo.infrastructure.entities_repository.RelatorioInfraEntity;

public interface RelatorioRepository extends JpaRepository<RelatorioInfraEntity, Long> {
    List<RelatorioInfraEntity> findByObraId(Long obraId);
    List<RelatorioInfraEntity> findByObraIdAndDataBetween(Long obraId, LocalDate inicio, LocalDate fim);
    Optional<RelatorioInfraEntity> findByObraIdAndNumero(Long obraId, Integer numero);
    List<RelatorioInfraEntity> findByStatus(StatusRelatorio status);
    List<RelatorioInfraEntity> findByCriadoPorId(Long usuarioId);
}
