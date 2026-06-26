package com.soler.rdo.application.dtos.obras;

import java.time.LocalDate;
import java.time.LocalDateTime;

public record ObraRespostaDto(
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
        Long empresaId,
        String urlFoto,
        String observacoes,
        String modeloRelatorio,
        String linkPdf,
        LocalDateTime criadoEm
) {
}
