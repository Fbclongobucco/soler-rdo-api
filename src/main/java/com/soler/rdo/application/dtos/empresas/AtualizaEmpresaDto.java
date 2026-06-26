package com.soler.rdo.application.dtos.empresas;

public record AtualizaEmpresaDto(
        Long id,
        String nome,
        String nomeFantasia,
        String endereco,
        String telefone,
        String email,
        String urlLogo
) {
}
