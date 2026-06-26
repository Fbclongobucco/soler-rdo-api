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

import com.soler.rdo.application.dtos.etapas.AtualizaEtapaDto;
import com.soler.rdo.application.dtos.etapas.CriaEtapaDto;
import com.soler.rdo.application.dtos.etapas.EtapaRespostaDto;
import com.soler.rdo.application.gateway.EtapaGateway;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/obras/{obraId}/etapas")
public class EtapaController {

    private final EtapaGateway etapaGateway;

    public EtapaController(EtapaGateway etapaGateway) {
        this.etapaGateway = etapaGateway;
    }

    @PreAuthorize("hasAnyRole('ADMIN', 'GERENTE')")
    @PostMapping
    public ResponseEntity<EtapaRespostaDto> criar(@PathVariable Long obraId, @Valid @RequestBody CriaEtapaDto dto) {
        var dtoComObra = new CriaEtapaDto(dto.nome(), dto.codigoItem(), dto.posicao(), dto.porcentagem(), obraId);
        return ResponseEntity.status(HttpStatus.CREATED).body(etapaGateway.criar(dtoComObra));
    }

    @PreAuthorize("hasAnyRole('ADMIN', 'GERENTE')")
    @PutMapping("/{id}")
    public ResponseEntity<EtapaRespostaDto> atualizar(@PathVariable Long id, @Valid @RequestBody AtualizaEtapaDto dto) {
        var dtoComId = new AtualizaEtapaDto(id, dto.nome(), dto.codigoItem(), dto.posicao(), dto.porcentagem());
        return ResponseEntity.ok(etapaGateway.atualizar(dtoComId));
    }

    @PreAuthorize("hasAnyRole('ADMIN', 'GERENTE')")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletar(@PathVariable Long id) {
        etapaGateway.deletar(id);
        return ResponseEntity.noContent().build();
    }

    @PreAuthorize("hasAnyRole('ADMIN', 'GERENTE', 'VISUALIZADOR')")
    @GetMapping("/{id}")
    public ResponseEntity<EtapaRespostaDto> buscarPorId(@PathVariable Long id) {
        return ResponseEntity.ok(etapaGateway.buscarPorId(id));
    }

    @PreAuthorize("hasAnyRole('ADMIN', 'GERENTE', 'VISUALIZADOR')")
    @GetMapping
    public ResponseEntity<List<EtapaRespostaDto>> listarPorObra(@PathVariable Long obraId) {
        return ResponseEntity.ok(etapaGateway.listarPorObra(obraId));
    }
}
