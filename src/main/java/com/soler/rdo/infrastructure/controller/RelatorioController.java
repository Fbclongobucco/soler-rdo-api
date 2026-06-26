package com.soler.rdo.infrastructure.controller;

import java.time.LocalDate;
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
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;

import com.soler.rdo.application.dtos.relatorios.AtualizaRelatorioDto;
import com.soler.rdo.application.dtos.relatorios.CriaRelatorioDto;
import com.soler.rdo.application.dtos.relatorios.RelatorioRespostaDto;
import com.soler.rdo.application.gateway.RelatorioGateway;
import com.soler.rdo.infrastructure.security.UserDetailsImpl;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/relatorios")
public class RelatorioController {

    private final RelatorioGateway relatorioGateway;

    public RelatorioController(RelatorioGateway relatorioGateway) {
        this.relatorioGateway = relatorioGateway;
    }

    @PreAuthorize("hasAnyRole('ADMIN', 'GERENTE')")
    @PostMapping
    public ResponseEntity<RelatorioRespostaDto> criar(
            @Valid @RequestBody CriaRelatorioDto dto,
            @AuthenticationPrincipal UserDetailsImpl userDetails) {
        var dtoComCriador = new CriaRelatorioDto(
                dto.data(), dto.dataFim(), dto.obraId(), userDetails.getId(),
                dto.diaSemana(),
                dto.jornadaInicioExpediente(), dto.jornadaFimExpediente(),
                dto.jornadaInicioIntervalo(), dto.jornadaFimIntervalo(),
                dto.jornadaHorasTrabalhadas(),
                dto.climaManhaCondicao(), dto.climaManhaTemperatura(), dto.climaManhaPrecipitacao(),
                dto.climaTardeCondicao(), dto.climaTardeTemperatura(), dto.climaTardePrecipitacao(),
                dto.climaNoiteCondicao(), dto.climaNoiteTemperatura(), dto.climaNoitePrecipitacao(),
                dto.indicePluviometrico(), dto.opcaoMaoDeObra(),
                dto.maoDeObra(), dto.equipamentos(), dto.atividades(),
                dto.ocorrencias(), dto.materiaisRecebidos(), dto.materiaisUtilizados(),
                dto.comentarios()
        );
        return ResponseEntity.status(HttpStatus.CREATED).body(relatorioGateway.criar(dtoComCriador));
    }

    @PreAuthorize("hasAnyRole('ADMIN', 'GERENTE')")
    @PutMapping("/{id}")
    public ResponseEntity<RelatorioRespostaDto> atualizar(@PathVariable Long id, @Valid @RequestBody AtualizaRelatorioDto dto) {
        return ResponseEntity.ok(relatorioGateway.atualizar(dto));
    }

    @PreAuthorize("hasAnyRole('ADMIN', 'GERENTE')")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletar(@PathVariable Long id) {
        relatorioGateway.deletar(id);
        return ResponseEntity.noContent().build();
    }

    @PreAuthorize("hasAnyRole('ADMIN', 'GERENTE', 'VISUALIZADOR')")
    @GetMapping("/{id}")
    public ResponseEntity<RelatorioRespostaDto> buscarPorId(@PathVariable Long id) {
        return ResponseEntity.ok(relatorioGateway.buscarPorId(id));
    }

    @PreAuthorize("hasAnyRole('ADMIN', 'GERENTE', 'VISUALIZADOR')")
    @GetMapping("/obra/{obraId}")
    public ResponseEntity<List<RelatorioRespostaDto>> listarPorObra(@PathVariable Long obraId) {
        return ResponseEntity.ok(relatorioGateway.listarPorObra(obraId));
    }

    @PreAuthorize("hasAnyRole('ADMIN', 'GERENTE', 'VISUALIZADOR')")
    @GetMapping("/obra/{obraId}/periodo")
    public ResponseEntity<List<RelatorioRespostaDto>> listarPorObraEPeriodo(
            @PathVariable Long obraId,
            @RequestParam LocalDate inicio,
            @RequestParam LocalDate fim) {
        return ResponseEntity.ok(relatorioGateway.listarPorObraEPeriodo(obraId, inicio, fim));
    }

    @PreAuthorize("hasAnyRole('ADMIN', 'GERENTE', 'VISUALIZADOR')")
    @GetMapping("/status/{status}")
    public ResponseEntity<List<RelatorioRespostaDto>> listarPorStatus(@PathVariable String status) {
        return ResponseEntity.ok(relatorioGateway.listarPorStatus(status));
    }
}
