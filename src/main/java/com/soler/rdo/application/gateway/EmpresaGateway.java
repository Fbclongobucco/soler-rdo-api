package com.soler.rdo.application.gateway;

import java.util.List;

import com.soler.rdo.application.dtos.empresas.AtualizaEmpresaDto;
import com.soler.rdo.application.dtos.empresas.CriaEmpresaDto;
import com.soler.rdo.application.dtos.empresas.EmpresaRespostaDto;
import com.soler.rdo.core.domain.entity.Empresa;
import com.soler.rdo.core.exception.CnpjInvalidoException;
import com.soler.rdo.core.exception.DadosInvalidosException;
import com.soler.rdo.core.exception.RegraNegocioException;
import com.soler.rdo.core.usecases.EmpresaUseCase;

public class EmpresaGateway {
    private final EmpresaUseCase empresaUseCase;

    public EmpresaGateway(EmpresaUseCase empresaUseCase) {
        this.empresaUseCase = empresaUseCase;
    }

    public EmpresaRespostaDto criar(CriaEmpresaDto dto) {
        validarCriacao(dto);
        validarCnpjUnico(dto.cnpj());

        var empresa = new Empresa();
        empresa.setNome(dto.nome());
        empresa.setNomeFantasia(dto.nomeFantasia());
        empresa.setCnpj(dto.cnpj());
        empresa.setEndereco(dto.endereco());
        empresa.setTelefone(dto.telefone());
        empresa.setEmail(dto.email());
        empresa.setUrlLogo(dto.urlLogo());

        var criada = empresaUseCase.criar(empresa);
        return toRespostaDto(criada);
    }

    public EmpresaRespostaDto atualizar(AtualizaEmpresaDto dto) {
        if (dto.id() == null) {
            throw new DadosInvalidosException("id", "obrigatório para atualização");
        }
        var existente = empresaUseCase.buscarPorId(dto.id());

        existente.setNome(dto.nome());
        existente.setNomeFantasia(dto.nomeFantasia());
        existente.setEndereco(dto.endereco());
        existente.setTelefone(dto.telefone());
        existente.setEmail(dto.email());
        existente.setUrlLogo(dto.urlLogo());

        var atualizada = empresaUseCase.atualizar(existente);
        return toRespostaDto(atualizada);
    }

    public void deletar(Long id) {
        if (id == null) {
            throw new DadosInvalidosException("id", "obrigatório");
        }
        empresaUseCase.buscarPorId(id);
        empresaUseCase.deletarPorId(id);
    }

    public EmpresaRespostaDto buscarPorId(Long id) {
        if (id == null) {
            throw new DadosInvalidosException("id", "obrigatório");
        }
        return toRespostaDto(empresaUseCase.buscarPorId(id));
    }

    public List<EmpresaRespostaDto> listarTodas() {
        return empresaUseCase.listarTodos().stream()
                .map(this::toRespostaDto)
                .toList();
    }

    private void validarCriacao(CriaEmpresaDto dto) {
        if (dto.nome() == null || dto.nome().isBlank()) {
            throw new DadosInvalidosException("nome", "obrigatório");
        }
        if (dto.cnpj() == null || dto.cnpj().isBlank()) {
            throw new DadosInvalidosException("cnpj", "obrigatório");
        }
        if (!dto.cnpj().matches("\\d{14}")) {
            throw new CnpjInvalidoException(dto.cnpj());
        }
        if (dto.email() == null || dto.email().isBlank()) {
            throw new DadosInvalidosException("email", "obrigatório");
        }
    }

    private void validarCnpjUnico(String cnpj) {
        empresaUseCase.buscarPorCnpj(cnpj).ifPresent(e -> {
            throw new RegraNegocioException("CNPJ " + cnpj + " já cadastrado para a empresa " + e.getNome());
        });
    }

    private EmpresaRespostaDto toRespostaDto(Empresa empresa) {
        return new EmpresaRespostaDto(
                empresa.getId(),
                empresa.getNome(),
                empresa.getNomeFantasia(),
                empresa.getCnpj(),
                empresa.getEndereco(),
                empresa.getTelefone(),
                empresa.getEmail(),
                empresa.getUrlLogo(),
                Boolean.TRUE.equals(empresa.getAtivo()),
                empresa.getCriadoEm()
        );
    }
}
