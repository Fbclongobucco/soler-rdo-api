package com.soler.rdo.application.dtos.obras;

import java.time.LocalDate;

public record AtualizaObraDto(
        Long id,
        String nome,
        String descricao,
        String numeroContrato,
        String endereco,
        String cidade,
        String estado,
        LocalDate dataInicio,
        LocalDate dataFimPrevista,
        LocalDate dataFimReal,
        String engenheiroResponsavel,
        String numeroCrea,
        String nomeCliente,
        String status,
        String observacoes,
        String modeloRelatorio,
        String urlFoto
) {
}
