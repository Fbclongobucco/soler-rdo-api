package com.soler.rdo.infrastructure.service;

import com.soler.rdo.core.domain.entity.Empresa;
import com.soler.rdo.core.exception.DadosInvalidosException;
import com.soler.rdo.core.exception.DomainException;
import com.soler.rdo.core.exception.EntidadeNaoEncontradaException;
import com.soler.rdo.core.usecases.EmpresaUseCase;
import com.soler.rdo.infrastructure.mapper.EmpresaMapper;
import com.soler.rdo.infrastructure.repository.EmpresaRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
public class EmpresaService implements EmpresaUseCase {

    private final EmpresaRepository empresaRepository;
    private final EmpresaMapper empresaMapper;

    public EmpresaService(EmpresaRepository empresaRepository, EmpresaMapper empresaMapper) {
        this.empresaRepository = empresaRepository;
        this.empresaMapper = empresaMapper;
    }

    @Override
    @Transactional
    public Empresa criar(Empresa empresa) throws DomainException {
        if (empresa.getCnpj() != null && empresaRepository.existsByCnpj(empresa.getCnpj())) {
            throw new DadosInvalidosException("cnpj", "CNPJ já cadastrado");
        }
        if (empresa.getEmail() != null && empresaRepository.existsByEmail(empresa.getEmail())) {
            throw new DadosInvalidosException("email", "E-mail já cadastrado");
        }
        empresa.setAtivo(true);
        empresa.setCriadoEm(LocalDateTime.now());
        var infra = empresaMapper.toInfra(empresa);
        var saved = empresaRepository.save(infra);
        return empresaMapper.toDomain(saved);
    }

    @Override
    @Transactional
    public Empresa atualizar(Empresa empresa) throws DomainException {
        var infra = empresaRepository.findById(empresa.getId())
                .orElseThrow(() -> new EntidadeNaoEncontradaException("Empresa", empresa.getId()));
        empresaMapper.mergeIntoInfra(empresa, infra);
        var saved = empresaRepository.save(infra);
        return empresaMapper.toDomain(saved);
    }

    @Override
    @Transactional
    public void deletarPorId(Long id) {
        var infra = empresaRepository.findById(id)
                .orElseThrow(() -> new EntidadeNaoEncontradaException("Empresa", id));
        empresaRepository.delete(infra);
    }

    @Override
    public Empresa buscarPorId(Long id) {
        var infra = empresaRepository.findById(id)
                .orElseThrow(() -> new EntidadeNaoEncontradaException("Empresa", id));
        return empresaMapper.toDomain(infra);
    }

    @Override
    public List<Empresa> listarTodos() {
        return empresaRepository.findAll().stream().map(empresaMapper::toDomain).toList();
    }

    @Override
    public Optional<Empresa> buscarPorCnpj(String cnpj) {
        return empresaRepository.findByCnpj(cnpj).map(empresaMapper::toDomain);
    }

    @Override
    @Transactional
    public Empresa salvar(Empresa empresa) throws DomainException {
        var infra = empresaMapper.toInfra(empresa);
        return empresaMapper.toDomain(empresaRepository.save(infra));
    }
}
