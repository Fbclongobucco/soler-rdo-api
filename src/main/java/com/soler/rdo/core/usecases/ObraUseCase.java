package com.soler.rdo.core.usecases;

import com.soler.rdo.core.domain.entity.Obra;
import com.soler.rdo.core.exception.DomainException;

import java.util.List;
import java.util.Optional;

public interface ObraUseCase {

    Obra criar(Obra obra) throws DomainException;

    Obra atualizar(Obra obra) throws DomainException;

    void deletarPorId(Long id);

    Obra buscarPorId(Long id);

    List<Obra> listarTodos();

    List<Obra> listarPorEmpresaId(Long empresaId);

    List<Obra> listarPorStatus(String status);

    Obra salvar(Obra obra) throws DomainException;
}
