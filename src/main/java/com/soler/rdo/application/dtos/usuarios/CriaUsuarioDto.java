package com.soler.rdo.application.dtos.usuarios;

public record CriaUsuarioDto(
        String nome,
        String email,
        String senha,
        String telefone
) {
}
