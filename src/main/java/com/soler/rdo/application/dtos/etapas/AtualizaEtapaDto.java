package com.soler.rdo.application.dtos.etapas;

import java.math.BigDecimal;

public record AtualizaEtapaDto(
        Long id,
        String nome,
        String codigoItem,
        Integer posicao,
        BigDecimal porcentagem
) {
}
