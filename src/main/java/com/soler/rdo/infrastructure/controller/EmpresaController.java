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

import com.soler.rdo.application.dtos.empresas.AtualizaEmpresaDto;
import com.soler.rdo.application.dtos.empresas.CriaEmpresaDto;
import com.soler.rdo.application.dtos.empresas.EmpresaRespostaDto;
import com.soler.rdo.application.gateway.EmpresaGateway;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/empresas")
public class EmpresaController {

    private final EmpresaGateway empresaGateway;

    public EmpresaController(EmpresaGateway empresaGateway) {
        this.empresaGateway = empresaGateway;
    }

    @PreAuthorize("hasRole('ADMIN')")
    @PostMapping
    public ResponseEntity<EmpresaRespostaDto> criar(@Valid @RequestBody CriaEmpresaDto dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(empresaGateway.criar(dto));
    }

    @PreAuthorize("hasRole('ADMIN')")
    @PutMapping("/{id}")
    public ResponseEntity<EmpresaRespostaDto> atualizar(@PathVariable Long id, @Valid @RequestBody AtualizaEmpresaDto dto) {
        var dtoComId = new AtualizaEmpresaDto(id, dto.nome(), dto.nomeFantasia(), dto.endereco(), dto.telefone(), dto.email(), dto.urlLogo());
        return ResponseEntity.ok(empresaGateway.atualizar(dtoComId));
    }

    @PreAuthorize("hasRole('ADMIN')")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletar(@PathVariable Long id) {
        empresaGateway.deletar(id);
        return ResponseEntity.noContent().build();
    }

    @PreAuthorize("hasRole('ADMIN')")
    @GetMapping("/{id}")
    public ResponseEntity<EmpresaRespostaDto> buscarPorId(@PathVariable Long id) {
        return ResponseEntity.ok(empresaGateway.buscarPorId(id));
    }

    @PreAuthorize("hasRole('ADMIN')")
    @GetMapping
    public ResponseEntity<List<EmpresaRespostaDto>> listarTodas() {
        return ResponseEntity.ok(empresaGateway.listarTodas());
    }
}
