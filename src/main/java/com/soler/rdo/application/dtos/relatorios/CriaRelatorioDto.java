package com.soler.rdo.application.dtos.relatorios;

import java.time.LocalDate;

public record CriaRelatorioDto(
        LocalDate data,
        LocalDate dataFim,
        Long obraId,
        Long criadoPorId
) {
}
