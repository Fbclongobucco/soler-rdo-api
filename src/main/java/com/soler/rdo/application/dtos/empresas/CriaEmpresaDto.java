package com.soler.rdo.application.dtos.empresas;

public record CriaEmpresaDto(
        String nome,
        String nomeFantasia,
        String cnpj,
        String endereco,
        String telefone,
        String email,
        String urlLogo
) {
}
