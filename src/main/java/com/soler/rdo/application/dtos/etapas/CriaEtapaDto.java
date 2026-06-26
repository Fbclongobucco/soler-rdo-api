package com.soler.rdo.application.dtos.etapas;

import java.math.BigDecimal;

public record CriaEtapaDto(
        String nome,
        String codigoItem,
        Integer posicao,
        BigDecimal porcentagem,
        Long obraId
) {
}
