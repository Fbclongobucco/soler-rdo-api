package com.soler.rdo.application.gateway;

import java.util.List;

import com.soler.rdo.application.dtos.etapas.AtualizaEtapaDto;
import com.soler.rdo.application.dtos.etapas.CriaEtapaDto;
import com.soler.rdo.application.dtos.etapas.EtapaRespostaDto;
import com.soler.rdo.core.domain.entity.Etapa;
import com.soler.rdo.core.exception.DadosInvalidosException;
import com.soler.rdo.core.usecases.EtapaUseCase;
import com.soler.rdo.core.usecases.ObraUseCase;

public class EtapaGateway {
    private final EtapaUseCase etapaUseCase;
    private final ObraUseCase obraUseCase;

    public EtapaGateway(EtapaUseCase etapaUseCase, ObraUseCase obraUseCase) {
        this.etapaUseCase = etapaUseCase;
        this.obraUseCase = obraUseCase;
    }

    public EtapaRespostaDto criar(CriaEtapaDto dto) {
        validarCriacao(dto);
        var obra = obraUseCase.buscarPorId(dto.obraId());

        var etapa = new Etapa();
        etapa.setNome(dto.nome());
        etapa.setCodigoItem(dto.codigoItem());
        etapa.setPosicao(dto.posicao());
        etapa.setPorcentagem(dto.porcentagem());
        etapa.setObra(obra);

        var criada = etapaUseCase.criar(etapa);
        return toRespostaDto(criada);
    }

    public EtapaRespostaDto atualizar(AtualizaEtapaDto dto) {
        if (dto.id() == null) {
            throw new DadosInvalidosException("id", "obrigatório para atualização");
        }
        var existente = etapaUseCase.buscarPorId(dto.id());

        existente.setNome(dto.nome());
        existente.setCodigoItem(dto.codigoItem());
        existente.setPosicao(dto.posicao());
        existente.setPorcentagem(dto.porcentagem());

        var atualizada = etapaUseCase.atualizar(existente);
        return toRespostaDto(atualizada);
    }

    public void deletar(Long id) {
        if (id == null) {
            throw new DadosInvalidosException("id", "obrigatório");
        }
        etapaUseCase.buscarPorId(id);
        etapaUseCase.deletarPorId(id);
    }

    public EtapaRespostaDto buscarPorId(Long id) {
        if (id == null) {
            throw new DadosInvalidosException("id", "obrigatório");
        }
        return toRespostaDto(etapaUseCase.buscarPorId(id));
    }

    public List<EtapaRespostaDto> listarPorObra(Long obraId) {
        if (obraId == null) {
            throw new DadosInvalidosException("obraId", "obrigatório");
        }
        obraUseCase.buscarPorId(obraId);
        return etapaUseCase.listarPorObraId(obraId).stream()
                .map(this::toRespostaDto)
                .toList();
    }

    private void validarCriacao(CriaEtapaDto dto) {
        if (dto.nome() == null || dto.nome().isBlank()) {
            throw new DadosInvalidosException("nome", "obrigatório");
        }
        if (dto.obraId() == null) {
            throw new DadosInvalidosException("obraId", "obrigatório");
        }
    }

    private EtapaRespostaDto toRespostaDto(Etapa etapa) {
        return new EtapaRespostaDto(
                etapa.getId(),
                etapa.getNome(),
                etapa.getCodigoItem(),
                etapa.getPosicao(),
                etapa.getPorcentagem(),
                etapa.getObra() != null ? etapa.getObra().getId() : null,
                etapa.getCriadoEm()
        );
    }
}
