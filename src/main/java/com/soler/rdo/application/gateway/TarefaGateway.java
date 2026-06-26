package com.soler.rdo.application.gateway;

import java.util.List;

import com.soler.rdo.application.dtos.tarefas.AtualizaTarefaDto;
import com.soler.rdo.application.dtos.tarefas.CriaTarefaDto;
import com.soler.rdo.application.dtos.tarefas.TarefaRespostaDto;
import com.soler.rdo.core.domain.entity.Tarefa;
import com.soler.rdo.core.domain.enums.StatusTarefa;
import com.soler.rdo.core.exception.DadosInvalidosException;
import com.soler.rdo.core.usecases.EtapaUseCase;
import com.soler.rdo.core.usecases.TarefaUseCase;

public class TarefaGateway {
    private final TarefaUseCase tarefaUseCase;
    private final EtapaUseCase etapaUseCase;

    public TarefaGateway(TarefaUseCase tarefaUseCase, EtapaUseCase etapaUseCase) {
        this.tarefaUseCase = tarefaUseCase;
        this.etapaUseCase = etapaUseCase;
    }

    public TarefaRespostaDto criar(CriaTarefaDto dto) {
        validarCriacao(dto);
        var etapa = etapaUseCase.buscarPorId(dto.etapaId());

        var tarefa = new Tarefa();
        tarefa.setNome(dto.nome());
        tarefa.setCodigoItem(dto.codigoItem());
        tarefa.setPosicao(dto.posicao());
        tarefa.setDescricao(dto.descricao());
        tarefa.setUnidade(dto.unidade());
        tarefa.setQtdEstimada(dto.qtdEstimada());
        tarefa.setEtapa(etapa);

        var criada = tarefaUseCase.criar(tarefa);
        return toRespostaDto(criada);
    }

    public TarefaRespostaDto atualizar(AtualizaTarefaDto dto) {
        if (dto.id() == null) {
            throw new DadosInvalidosException("id", "obrigatório para atualização");
        }
        var existente = tarefaUseCase.buscarPorId(dto.id());

        existente.setNome(dto.nome());
        existente.setCodigoItem(dto.codigoItem());
        existente.setPosicao(dto.posicao());
        existente.setDescricao(dto.descricao());
        existente.setUnidade(dto.unidade());
        existente.setQtdEstimada(dto.qtdEstimada());

        if (dto.status() != null) {
            existente.setStatus(StatusTarefa.valueOf(dto.status()));
        }

        var atualizada = tarefaUseCase.atualizar(existente);
        return toRespostaDto(atualizada);
    }

    public void deletar(Long id) {
        if (id == null) {
            throw new DadosInvalidosException("id", "obrigatório");
        }
        tarefaUseCase.buscarPorId(id);
        tarefaUseCase.deletarPorId(id);
    }

    public TarefaRespostaDto buscarPorId(Long id) {
        if (id == null) {
            throw new DadosInvalidosException("id", "obrigatório");
        }
        return toRespostaDto(tarefaUseCase.buscarPorId(id));
    }

    public List<TarefaRespostaDto> listarPorEtapa(Long etapaId) {
        if (etapaId == null) {
            throw new DadosInvalidosException("etapaId", "obrigatório");
        }
        etapaUseCase.buscarPorId(etapaId);
        return tarefaUseCase.listarPorEtapaId(etapaId).stream()
                .map(this::toRespostaDto)
                .toList();
    }

    private void validarCriacao(CriaTarefaDto dto) {
        if (dto.nome() == null || dto.nome().isBlank()) {
            throw new DadosInvalidosException("nome", "obrigatório");
        }
        if (dto.etapaId() == null) {
            throw new DadosInvalidosException("etapaId", "obrigatório");
        }
    }

    private TarefaRespostaDto toRespostaDto(Tarefa tarefa) {
        return new TarefaRespostaDto(
                tarefa.getId(),
                tarefa.getNome(),
                tarefa.getCodigoItem(),
                tarefa.getPosicao(),
                tarefa.getDescricao(),
                tarefa.getUnidade(),
                tarefa.getQtdEstimada(),
                tarefa.getStatus() != null ? tarefa.getStatus().name() : null,
                tarefa.getPorcentagem(),
                tarefa.getEtapa() != null ? tarefa.getEtapa().getId() : null,
                tarefa.getCriadoEm()
        );
    }
}
