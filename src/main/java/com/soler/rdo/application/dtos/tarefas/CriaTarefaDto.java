package com.soler.rdo.application.dtos.tarefas;

import java.math.BigDecimal;

public record CriaTarefaDto(
        String nome,
        String codigoItem,
        Integer posicao,
        String descricao,
        String unidade,
        BigDecimal qtdEstimada,
        Long etapaId
) {
}
