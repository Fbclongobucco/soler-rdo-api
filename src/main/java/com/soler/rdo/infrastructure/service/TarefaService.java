package com.soler.rdo.infrastructure.service;

import com.soler.rdo.core.domain.entity.Tarefa;
import com.soler.rdo.core.domain.enums.StatusTarefa;
import com.soler.rdo.core.exception.DomainException;
import com.soler.rdo.core.exception.EntidadeNaoEncontradaException;
import com.soler.rdo.core.usecases.TarefaUseCase;
import com.soler.rdo.infrastructure.mapper.TarefaMapper;
import com.soler.rdo.infrastructure.repository.EtapaRepository;
import com.soler.rdo.infrastructure.repository.TarefaRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class TarefaService implements TarefaUseCase {

    private final TarefaRepository tarefaRepository;
    private final EtapaRepository etapaRepository;
    private final TarefaMapper tarefaMapper;

    public TarefaService(TarefaRepository tarefaRepository, EtapaRepository etapaRepository,
                         TarefaMapper tarefaMapper) {
        this.tarefaRepository = tarefaRepository;
        this.etapaRepository = etapaRepository;
        this.tarefaMapper = tarefaMapper;
    }

    @Override
    @Transactional
    public Tarefa criar(Tarefa tarefa) throws DomainException {
        if (tarefa.getEtapa() != null && tarefa.getEtapa().getId() != null) {
            etapaRepository.findById(tarefa.getEtapa().getId())
                    .orElseThrow(() -> new EntidadeNaoEncontradaException("Etapa", tarefa.getEtapa().getId()));
        }
        var infra = tarefaMapper.toInfra(tarefa);
        infra.setStatus(StatusTarefa.PENDENTE);
        infra.setCriadoEm(LocalDateTime.now());
        var saved = tarefaRepository.save(infra);
        return tarefaMapper.toDomain(saved);
    }

    @Override
    @Transactional
    public Tarefa atualizar(Tarefa tarefa) throws DomainException {
        var infra = tarefaRepository.findById(tarefa.getId())
                .orElseThrow(() -> new EntidadeNaoEncontradaException("Tarefa", tarefa.getId()));
        tarefaMapper.mergeIntoInfra(tarefa, infra);
        infra.setAtualizadoEm(LocalDateTime.now());
        var saved = tarefaRepository.save(infra);
        return tarefaMapper.toDomain(saved);
    }

    @Override
    @Transactional
    public void deletarPorId(Long id) {
        var infra = tarefaRepository.findById(id)
                .orElseThrow(() -> new EntidadeNaoEncontradaException("Tarefa", id));
        tarefaRepository.delete(infra);
    }

    @Override
    public Tarefa buscarPorId(Long id) {
        return tarefaRepository.findById(id)
                .map(tarefaMapper::toDomain)
                .orElseThrow(() -> new EntidadeNaoEncontradaException("Tarefa", id));
    }

    @Override
    public List<Tarefa> listarPorEtapaId(Long etapaId) {
        return tarefaRepository.findByEtapaId(etapaId).stream().map(tarefaMapper::toDomain).toList();
    }

    @Override
    @Transactional
    public Tarefa salvar(Tarefa tarefa) throws DomainException {
        var saved = tarefaRepository.save(tarefaMapper.toInfra(tarefa));
        return tarefaMapper.toDomain(saved);
    }
}
