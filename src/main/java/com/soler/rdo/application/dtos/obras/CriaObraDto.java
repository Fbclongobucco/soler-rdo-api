package com.soler.rdo.application.dtos.obras;

import java.time.LocalDate;

public record CriaObraDto(
        String nome,
        String descricao,
        String numeroContrato,
        String endereco,
        String cidade,
        String estado,
        LocalDate dataInicio,
        LocalDate dataFimPrevista,
        String engenheiroResponsavel,
        String numeroCrea,
        String nomeCliente,
        Long empresaId,
        String observacoes,
        String modeloRelatorio
) {
}
