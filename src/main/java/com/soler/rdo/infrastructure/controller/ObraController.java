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

import com.soler.rdo.application.dtos.obras.AtualizaObraDto;
import com.soler.rdo.application.dtos.obras.CriaObraDto;
import com.soler.rdo.application.dtos.obras.ObraRespostaDto;
import com.soler.rdo.application.gateway.ObraGateway;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/obras")
public class ObraController {

    private final ObraGateway obraGateway;

    public ObraController(ObraGateway obraGateway) {
        this.obraGateway = obraGateway;
    }

    @PreAuthorize("hasAnyRole('ADMIN', 'GERENTE')")
    @PostMapping
    public ResponseEntity<ObraRespostaDto> criar(@Valid @RequestBody CriaObraDto dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(obraGateway.criar(dto));
    }

    @PreAuthorize("hasAnyRole('ADMIN', 'GERENTE')")
    @PutMapping("/{id}")
    public ResponseEntity<ObraRespostaDto> atualizar(@PathVariable Long id, @Valid @RequestBody AtualizaObraDto dto) {
        var dtoComId = new AtualizaObraDto(id, dto.nome(), dto.descricao(), dto.numeroContrato(), dto.endereco(),
                dto.cidade(), dto.estado(), dto.dataInicio(), dto.dataFimPrevista(), dto.dataFimReal(),
                dto.engenheiroResponsavel(), dto.numeroCrea(), dto.nomeCliente(), dto.status(), dto.observacoes(),
                dto.modeloRelatorio(), dto.urlFoto());
        return ResponseEntity.ok(obraGateway.atualizar(dtoComId));
    }

    @PreAuthorize("hasAnyRole('ADMIN', 'GERENTE')")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletar(@PathVariable Long id) {
        obraGateway.deletar(id);
        return ResponseEntity.noContent().build();
    }

    @PreAuthorize("hasAnyRole('ADMIN', 'GERENTE', 'VISUALIZADOR')")
    @GetMapping("/{id}")
    public ResponseEntity<ObraRespostaDto> buscarPorId(@PathVariable Long id) {
        return ResponseEntity.ok(obraGateway.buscarPorId(id));
    }

    @PreAuthorize("hasAnyRole('ADMIN', 'GERENTE', 'VISUALIZADOR')")
    @GetMapping
    public ResponseEntity<List<ObraRespostaDto>> listarTodas() {
        return ResponseEntity.ok(obraGateway.listarTodas());
    }

    @PreAuthorize("hasAnyRole('ADMIN', 'GERENTE', 'VISUALIZADOR')")
    @GetMapping("/empresa/{empresaId}")
    public ResponseEntity<List<ObraRespostaDto>> listarPorEmpresa(@PathVariable Long empresaId) {
        return ResponseEntity.ok(obraGateway.listarPorEmpresa(empresaId));
    }

    @PreAuthorize("hasAnyRole('ADMIN', 'GERENTE', 'VISUALIZADOR')")
    @GetMapping("/status/{status}")
    public ResponseEntity<List<ObraRespostaDto>> listarPorStatus(@PathVariable String status) {
        return ResponseEntity.ok(obraGateway.listarPorStatus(status));
    }
}
