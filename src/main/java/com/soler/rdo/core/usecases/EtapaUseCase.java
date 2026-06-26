package com.soler.rdo.core.usecases;

import com.soler.rdo.core.domain.entity.Etapa;
import com.soler.rdo.core.exception.DomainException;

import java.util.List;
import java.util.Optional;

public interface EtapaUseCase {

    Etapa criar(Etapa etapa) throws DomainException;

    Etapa atualizar(Etapa etapa) throws DomainException;

    void deletarPorId(Long id);

    Etapa buscarPorId(Long id);

    List<Etapa> listarPorObraId(Long obraId);

    Etapa salvar(Etapa etapa) throws DomainException;
}
