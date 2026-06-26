package com.soler.rdo.application.gateway;

import java.util.List;

import com.soler.rdo.application.dtos.obras.AtualizaObraDto;
import com.soler.rdo.application.dtos.obras.CriaObraDto;
import com.soler.rdo.application.dtos.obras.ObraRespostaDto;
import com.soler.rdo.core.domain.entity.Obra;
import com.soler.rdo.core.domain.enums.StatusObra;
import com.soler.rdo.core.exception.DadosInvalidosException;
import com.soler.rdo.core.usecases.EmpresaUseCase;
import com.soler.rdo.core.usecases.ObraUseCase;

public class ObraGateway {
    private final ObraUseCase obraUseCase;
    private final EmpresaUseCase empresaUseCase;

    public ObraGateway(ObraUseCase obraUseCase, EmpresaUseCase empresaUseCase) {
        this.obraUseCase = obraUseCase;
        this.empresaUseCase = empresaUseCase;
    }

    public ObraRespostaDto criar(CriaObraDto dto) {
        validarCriacao(dto);
        var empresa = empresaUseCase.buscarPorId(dto.empresaId());

        var obra = new Obra();
        obra.setNome(dto.nome());
        obra.setDescricao(dto.descricao());
        obra.setNumeroContrato(dto.numeroContrato());
        obra.setEndereco(dto.endereco());
        obra.setCidade(dto.cidade());
        obra.setEstado(dto.estado());
        obra.setDataInicio(dto.dataInicio());
        obra.setDataFimPrevista(dto.dataFimPrevista());
        obra.setEngenheiroResponsavel(dto.engenheiroResponsavel());
        obra.setNumeroCrea(dto.numeroCrea());
        obra.setNomeCliente(dto.nomeCliente());
        obra.setEmpresa(empresa);
        obra.setObservacoes(dto.observacoes());
        obra.setModeloRelatorio(dto.modeloRelatorio());

        var criada = obraUseCase.criar(obra);
        return toRespostaDto(criada);
    }

    public ObraRespostaDto atualizar(AtualizaObraDto dto) {
        if (dto.id() == null) {
            throw new DadosInvalidosException("id", "obrigatório para atualização");
        }
        var existente = obraUseCase.buscarPorId(dto.id());

        existente.setNome(dto.nome());
        existente.setDescricao(dto.descricao());
        existente.setNumeroContrato(dto.numeroContrato());
        existente.setEndereco(dto.endereco());
        existente.setCidade(dto.cidade());
        existente.setEstado(dto.estado());
        existente.setDataInicio(dto.dataInicio());
        existente.setDataFimPrevista(dto.dataFimPrevista());
        existente.setDataFimReal(dto.dataFimReal());
        existente.setEngenheiroResponsavel(dto.engenheiroResponsavel());
        existente.setNumeroCrea(dto.numeroCrea());
        existente.setNomeCliente(dto.nomeCliente());
        existente.setObservacoes(dto.observacoes());
        existente.setModeloRelatorio(dto.modeloRelatorio());
        existente.setUrlFoto(dto.urlFoto());

        if (dto.status() != null) {
            existente.setStatus(StatusObra.valueOf(dto.status()));
        }

        var atualizada = obraUseCase.atualizar(existente);
        return toRespostaDto(atualizada);
    }

    public void deletar(Long id) {
        if (id == null) {
            throw new DadosInvalidosException("id", "obrigatório");
        }
        obraUseCase.buscarPorId(id);
        obraUseCase.deletarPorId(id);
    }

    public ObraRespostaDto buscarPorId(Long id) {
        if (id == null) {
            throw new DadosInvalidosException("id", "obrigatório");
        }
        return toRespostaDto(obraUseCase.buscarPorId(id));
    }

    public List<ObraRespostaDto> listarTodas() {
        return obraUseCase.listarTodos().stream()
                .map(this::toRespostaDto)
                .toList();
    }

    public List<ObraRespostaDto> listarPorEmpresa(Long empresaId) {
        if (empresaId == null) {
            throw new DadosInvalidosException("empresaId", "obrigatório");
        }
        empresaUseCase.buscarPorId(empresaId);
        return obraUseCase.listarPorEmpresaId(empresaId).stream()
                .map(this::toRespostaDto)
                .toList();
    }

    public List<ObraRespostaDto> listarPorStatus(String status) {
        if (status == null || status.isBlank()) {
            throw new DadosInvalidosException("status", "obrigatório");
        }
        StatusObra.valueOf(status);
        return obraUseCase.listarPorStatus(status).stream()
                .map(this::toRespostaDto)
                .toList();
    }

    private void validarCriacao(CriaObraDto dto) {
        if (dto.nome() == null || dto.nome().isBlank()) {
            throw new DadosInvalidosException("nome", "obrigatório");
        }
        if (dto.empresaId() == null) {
            throw new DadosInvalidosException("empresaId", "obrigatório");
        }
        if (dto.dataInicio() == null) {
            throw new DadosInvalidosException("dataInicio", "obrigatório");
        }
    }

    private ObraRespostaDto toRespostaDto(Obra obra) {
        return new ObraRespostaDto(
                obra.getId(),
                obra.getNome(),
                obra.getDescricao(),
                obra.getNumeroContrato(),
                obra.getEndereco(),
                obra.getCidade(),
                obra.getEstado(),
                obra.getDataInicio(),
                obra.getDataFimPrevista(),
                obra.getDataFimReal(),
                obra.getEngenheiroResponsavel(),
                obra.getNumeroCrea(),
                obra.getNomeCliente(),
                obra.getStatus() != null ? obra.getStatus().name() : null,
                obra.getEmpresa() != null ? obra.getEmpresa().getId() : null,
                obra.getUrlFoto(),
                obra.getObservacoes(),
                obra.getModeloRelatorio(),
                obra.getLinkPdf(),
                obra.getCriadoEm()
        );
    }
}
