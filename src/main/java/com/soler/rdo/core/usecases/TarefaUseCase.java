package com.soler.rdo.core.usecases;

import com.soler.rdo.core.domain.entity.Tarefa;
import com.soler.rdo.core.exception.DomainException;

import java.util.List;
import java.util.Optional;

public interface TarefaUseCase {

    Tarefa criar(Tarefa tarefa) throws DomainException;

    Tarefa atualizar(Tarefa tarefa) throws DomainException;

    void deletarPorId(Long id);

    Tarefa buscarPorId(Long id);

    List<Tarefa> listarPorEtapaId(Long etapaId);

    Tarefa salvar(Tarefa tarefa) throws DomainException;
}
