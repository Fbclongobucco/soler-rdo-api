package com.soler.rdo.core.usecases;

import com.soler.rdo.core.domain.entity.Empresa;
import com.soler.rdo.core.exception.DomainException;

import java.util.List;
import java.util.Optional;

public interface EmpresaUseCase {

    Empresa criar(Empresa empresa) throws DomainException;

    Empresa atualizar(Empresa empresa) throws DomainException;

    void deletarPorId(Long id);

    Empresa buscarPorId(Long id);

    List<Empresa> listarTodos();

    Optional<Empresa> buscarPorCnpj(String cnpj);

    Empresa salvar(Empresa empresa) throws DomainException;
}
