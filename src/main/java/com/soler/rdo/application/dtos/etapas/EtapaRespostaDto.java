package com.soler.rdo.application.dtos.etapas;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public record EtapaRespostaDto(
        Long id,
        String nome,
        String codigoItem,
        Integer posicao,
        BigDecimal porcentagem,
        Long obraId,
        LocalDateTime criadoEm
) {
}
