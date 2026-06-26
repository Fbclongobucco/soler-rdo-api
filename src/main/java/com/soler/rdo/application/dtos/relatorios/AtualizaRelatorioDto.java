package com.soler.rdo.application.dtos.relatorios;

import java.time.LocalDate;

public record AtualizaRelatorioDto(
        Long id,
        LocalDate data,
        LocalDate dataFim,
        String status,
        String modeloRelatorio,
        Long obraId
) {
}
