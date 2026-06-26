package com.soler.rdo.core.usecases;

import com.soler.rdo.core.domain.entity.Relatorio;
import com.soler.rdo.core.exception.DomainException;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface RelatorioUseCase {

    Relatorio criar(Relatorio relatorio) throws DomainException;

    Relatorio atualizar(Relatorio relatorio) throws DomainException;

    void deletarPorId(Long id);

    Relatorio buscarPorId(Long id);

    List<Relatorio> listarPorObraId(Long obraId);

    List<Relatorio> listarPorObraIdEPeriodo(Long obraId, LocalDate inicio, LocalDate fim);

    Optional<Relatorio> buscarPorObraIdENumero(Long obraId, Integer numero);

    List<Relatorio> listarPorStatus(String status);

    List<Relatorio> listarPorUsuarioId(Long usuarioId);

    Relatorio salvar(Relatorio relatorio) throws DomainException;
}
