package com.soler.rdo.application.dtos.tarefas;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public record TarefaRespostaDto(
        Long id,
        String nome,
        String codigoItem,
        Integer posicao,
        String descricao,
        String unidade,
        BigDecimal qtdEstimada,
        String status,
        Integer porcentagem,
        Long etapaId,
        LocalDateTime criadoEm
) {
}
