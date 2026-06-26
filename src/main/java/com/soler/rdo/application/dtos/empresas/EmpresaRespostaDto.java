package com.soler.rdo.application.dtos.empresas;

import java.time.LocalDateTime;

public record EmpresaRespostaDto(
        Long id,
        String nome,
        String nomeFantasia,
        String cnpj,
        String endereco,
        String telefone,
        String email,
        String urlLogo,
        boolean ativo,
        LocalDateTime criadoEm
) {
}
