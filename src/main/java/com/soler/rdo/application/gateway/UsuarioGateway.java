package com.soler.rdo.application.gateway;

import java.util.List;

import com.soler.rdo.application.dtos.usuarios.AtualizaUsuarioDto;
import com.soler.rdo.application.dtos.usuarios.CriaUsuarioDto;
import com.soler.rdo.application.dtos.usuarios.UsuarioRespostaDto;
import com.soler.rdo.core.domain.entity.Usuario;
import com.soler.rdo.core.usecases.UsuarioUseCase;

public class UsuarioGateway {
    private final UsuarioUseCase usuarioUseCase;

    public UsuarioGateway(UsuarioUseCase usuarioUseCase) {
        this.usuarioUseCase = usuarioUseCase;
    }

    public UsuarioRespostaDto criar(CriaUsuarioDto dto) {
        var usuario = new Usuario();
        usuario.setNome(dto.nome());
        usuario.setEmail(dto.email());
        usuario.setSenha(dto.senha());
        usuario.setTelefone(dto.telefone());
        var criado = usuarioUseCase.criar(usuario);
        return new UsuarioRespostaDto(criado.getId(), criado.getNome(), criado.getEmail(), criado.getTelefone(), Boolean.TRUE.equals(criado.getAtivo()), criado.getPapel() != null ? criado.getPapel().name() : null);
    }

    public Usuario atualizar(Long id, AtualizaUsuarioDto dto) {
        var usuario = usuarioUseCase.buscarPorId(id);
        usuario.setNome(dto.nome());
        usuario.setTelefone(dto.telefone());
        return usuarioUseCase.atualizar(usuario);
    }

    public void deletarPorId(Long id) {
        usuarioUseCase.deletarPorId(id);
    }

    public Usuario buscarPorId(Long id) {
        return usuarioUseCase.buscarPorId(id);
    }

    public List<Usuario> listarTodos() {
        return usuarioUseCase.listarTodos();
    }
}
