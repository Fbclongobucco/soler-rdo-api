package com.soler.rdo.core.usecases;

import com.soler.rdo.core.domain.entity.Usuario;
import com.soler.rdo.core.exception.DomainException;

import java.util.List;
import java.util.Optional;

public interface UsuarioUseCase {

    Usuario criar(Usuario usuario) throws DomainException;

    Usuario atualizar(Usuario usuario) throws DomainException;

    void deletarPorId(Long id);

    Usuario buscarPorId(Long id);

    List<Usuario> listarTodos();

    Optional<Usuario> buscarPorEmail(String email);

    List<Usuario> listarPorEmpresaId(Long empresaId);
}
