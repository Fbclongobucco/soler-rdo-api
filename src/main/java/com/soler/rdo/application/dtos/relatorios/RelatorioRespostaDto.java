package com.soler.rdo.application.dtos.relatorios;

import java.time.LocalDate;
import java.time.LocalDateTime;

public record RelatorioRespostaDto(
        Long id,
        LocalDate data,
        LocalDate dataFim,
        Integer numero,
        String status,
        String modeloRelatorio,
        Long obraId,
        Long criadoPorId,
        LocalDateTime criadoEm
) {
}
