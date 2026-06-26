package com.soler.rdo.infrastructure.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.security.access.prepost.PreAuthorize;

import com.soler.rdo.application.dtos.tarefas.AtualizaTarefaDto;
import com.soler.rdo.application.dtos.tarefas.CriaTarefaDto;
import com.soler.rdo.application.dtos.tarefas.TarefaRespostaDto;
import com.soler.rdo.application.gateway.TarefaGateway;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/etapas/{etapaId}/tarefas")
public class TarefaController {

    private final TarefaGateway tarefaGateway;

    public TarefaController(TarefaGateway tarefaGateway) {
        this.tarefaGateway = tarefaGateway;
    }

    @PreAuthorize("hasAnyRole('ADMIN', 'GERENTE')")
    @PostMapping
    public ResponseEntity<TarefaRespostaDto> criar(@PathVariable Long etapaId, @Valid @RequestBody CriaTarefaDto dto) {
        var dtoComEtapa = new CriaTarefaDto(dto.nome(), dto.codigoItem(), dto.posicao(), dto.descricao(), dto.unidade(),
                dto.qtdEstimada(), etapaId);
        return ResponseEntity.status(HttpStatus.CREATED).body(tarefaGateway.criar(dtoComEtapa));
    }

    @PreAuthorize("hasAnyRole('ADMIN', 'GERENTE')")
    @PutMapping("/{id}")
    public ResponseEntity<TarefaRespostaDto> atualizar(@PathVariable Long id, @Valid @RequestBody AtualizaTarefaDto dto) {
        var dtoComId = new AtualizaTarefaDto(id, dto.nome(), dto.codigoItem(), dto.posicao(), dto.descricao(),
                dto.unidade(), dto.qtdEstimada(), dto.status());
        return ResponseEntity.ok(tarefaGateway.atualizar(dtoComId));
    }

    @PreAuthorize("hasAnyRole('ADMIN', 'GERENTE')")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletar(@PathVariable Long id) {
        tarefaGateway.deletar(id);
        return ResponseEntity.noContent().build();
    }

    @PreAuthorize("hasAnyRole('ADMIN', 'GERENTE', 'VISUALIZADOR')")
    @GetMapping("/{id}")
    public ResponseEntity<TarefaRespostaDto> buscarPorId(@PathVariable Long id) {
        return ResponseEntity.ok(tarefaGateway.buscarPorId(id));
    }

    @PreAuthorize("hasAnyRole('ADMIN', 'GERENTE', 'VISUALIZADOR')")
    @GetMapping
    public ResponseEntity<List<TarefaRespostaDto>> listarPorEtapa(@PathVariable Long etapaId) {
        return ResponseEntity.ok(tarefaGateway.listarPorEtapa(etapaId));
    }
}
