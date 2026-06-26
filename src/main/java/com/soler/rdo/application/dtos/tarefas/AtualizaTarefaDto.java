package com.soler.rdo.application.dtos.tarefas;

import java.math.BigDecimal;

public record AtualizaTarefaDto(
        Long id,
        String nome,
        String codigoItem,
        Integer posicao,
        String descricao,
        String unidade,
        BigDecimal qtdEstimada,
        String status
) {
}
