package com.soler.rdo.application.gateway;

import java.time.LocalDate;
import java.util.List;

import com.soler.rdo.application.dtos.relatorios.AtualizaRelatorioDto;
import com.soler.rdo.application.dtos.relatorios.CriaRelatorioDto;
import com.soler.rdo.application.dtos.relatorios.RelatorioRespostaDto;
import com.soler.rdo.core.domain.entity.Relatorio;
import com.soler.rdo.core.domain.enums.StatusRelatorio;
import com.soler.rdo.core.exception.DadosInvalidosException;
import com.soler.rdo.core.usecases.ObraUseCase;
import com.soler.rdo.core.usecases.RelatorioUseCase;
import com.soler.rdo.core.usecases.UsuarioUseCase;

public class RelatorioGateway {
    private final RelatorioUseCase relatorioUseCase;
    private final ObraUseCase obraUseCase;
    private final UsuarioUseCase usuarioUseCase;

    public RelatorioGateway(RelatorioUseCase relatorioUseCase, ObraUseCase obraUseCase, UsuarioUseCase usuarioUseCase) {
        this.relatorioUseCase = relatorioUseCase;
        this.obraUseCase = obraUseCase;
        this.usuarioUseCase = usuarioUseCase;
    }

    public RelatorioRespostaDto criar(CriaRelatorioDto dto) {
        validarCriacao(dto);
        var obra = obraUseCase.buscarPorId(dto.obraId());
        var criadoPor = usuarioUseCase.buscarPorId(dto.criadoPorId());

        var relatorio = new Relatorio();
        relatorio.setData(dto.data());
        relatorio.setDataFim(dto.dataFim());
        relatorio.setObra(obra);
        relatorio.setCriadoPor(criadoPor);
        relatorio.setStatus(StatusRelatorio.RASCUNHO);

        var criado = relatorioUseCase.criar(relatorio);
        return toRespostaDto(criado);
    }

    public RelatorioRespostaDto atualizar(AtualizaRelatorioDto dto) {
        if (dto.id() == null) {
            throw new DadosInvalidosException("id", "obrigatório para atualização");
        }
        var existente = relatorioUseCase.buscarPorId(dto.id());

        existente.setData(dto.data());
        existente.setDataFim(dto.dataFim());
        existente.setModeloRelatorio(dto.modeloRelatorio());

        if (dto.status() != null) {
            existente.setStatus(StatusRelatorio.valueOf(dto.status()));
        }
        if (dto.obraId() != null) {
            var obra = obraUseCase.buscarPorId(dto.obraId());
            existente.setObra(obra);
        }

        var atualizado = relatorioUseCase.atualizar(existente);
        return toRespostaDto(atualizado);
    }

    public void deletar(Long id) {
        if (id == null) {
            throw new DadosInvalidosException("id", "obrigatório");
        }
        relatorioUseCase.buscarPorId(id);
        relatorioUseCase.deletarPorId(id);
    }

    public RelatorioRespostaDto buscarPorId(Long id) {
        if (id == null) {
            throw new DadosInvalidosException("id", "obrigatório");
        }
        return toRespostaDto(relatorioUseCase.buscarPorId(id));
    }

    public List<RelatorioRespostaDto> listarPorObra(Long obraId) {
        if (obraId == null) {
            throw new DadosInvalidosException("obraId", "obrigatório");
        }
        obraUseCase.buscarPorId(obraId);
        return relatorioUseCase.listarPorObraId(obraId).stream()
                .map(this::toRespostaDto)
                .toList();
    }

    public List<RelatorioRespostaDto> listarPorObraEPeriodo(Long obraId, LocalDate inicio, LocalDate fim) {
        if (obraId == null) {
            throw new DadosInvalidosException("obraId", "obrigatório");
        }
        if (inicio == null || fim == null) {
            throw new DadosInvalidosException("período", "data inicial e final são obrigatórias");
        }
        if (inicio.isAfter(fim)) {
            throw new DadosInvalidosException("período", "data inicial não pode ser posterior à data final");
        }
        obraUseCase.buscarPorId(obraId);
        return relatorioUseCase.listarPorObraIdEPeriodo(obraId, inicio, fim).stream()
                .map(this::toRespostaDto)
                .toList();
    }

    public List<RelatorioRespostaDto> listarPorStatus(String status) {
        if (status == null || status.isBlank()) {
            throw new DadosInvalidosException("status", "obrigatório");
        }
        StatusRelatorio.valueOf(status);
        return relatorioUseCase.listarPorStatus(status).stream()
                .map(this::toRespostaDto)
                .toList();
    }

    private void validarCriacao(CriaRelatorioDto dto) {
        if (dto.obraId() == null) {
            throw new DadosInvalidosException("obraId", "obrigatório");
        }
        if (dto.criadoPorId() == null) {
            throw new DadosInvalidosException("criadoPorId", "obrigatório");
        }
    }

    private RelatorioRespostaDto toRespostaDto(Relatorio relatorio) {
        return new RelatorioRespostaDto(
                relatorio.getId(),
                relatorio.getData(),
                relatorio.getDataFim(),
                relatorio.getNumero(),
                relatorio.getStatus() != null ? relatorio.getStatus().name() : null,
                relatorio.getModeloRelatorio(),
                relatorio.getObra() != null ? relatorio.getObra().getId() : null,
                relatorio.getCriadoPor() != null ? relatorio.getCriadoPor().getId() : null,
                relatorio.getCriadoEm()
        );
    }
}
