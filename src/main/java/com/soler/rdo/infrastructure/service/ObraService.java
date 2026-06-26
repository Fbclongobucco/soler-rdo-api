package com.soler.rdo.infrastructure.service;

import com.soler.rdo.core.domain.entity.Obra;
import com.soler.rdo.core.domain.enums.StatusObra;
import com.soler.rdo.core.exception.DomainException;
import com.soler.rdo.core.exception.EntidadeNaoEncontradaException;
import com.soler.rdo.core.usecases.ObraUseCase;
import com.soler.rdo.infrastructure.mapper.ObraMapper;
import com.soler.rdo.infrastructure.repository.EmpresaRepository;
import com.soler.rdo.infrastructure.repository.ObraRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class ObraService implements ObraUseCase {

    private final ObraRepository obraRepository;
    private final EmpresaRepository empresaRepository;
    private final ObraMapper obraMapper;

    public ObraService(ObraRepository obraRepository, EmpresaRepository empresaRepository,
                       ObraMapper obraMapper) {
        this.obraRepository = obraRepository;
        this.empresaRepository = empresaRepository;
        this.obraMapper = obraMapper;
    }

    @Override
    @Transactional
    public Obra criar(Obra obra) throws DomainException {
        if (obra.getEmpresa() != null && obra.getEmpresa().getId() != null) {
            empresaRepository.findById(obra.getEmpresa().getId())
                    .orElseThrow(() -> new EntidadeNaoEncontradaException("Empresa", obra.getEmpresa().getId()));
        }
        var infra = obraMapper.toInfra(obra);
        infra.setStatus(StatusObra.NAO_INICIADA);
        infra.setCriadoEm(LocalDateTime.now());
        var saved = obraRepository.save(infra);
        return obraMapper.toDomain(saved);
    }

    @Override
    @Transactional
    public Obra atualizar(Obra obra) throws DomainException {
        var infra = obraRepository.findById(obra.getId())
                .orElseThrow(() -> new EntidadeNaoEncontradaException("Obra", obra.getId()));
        obraMapper.mergeIntoInfra(obra, infra);
        infra.setAtualizadoEm(LocalDateTime.now());
        var saved = obraRepository.save(infra);
        return obraMapper.toDomain(saved);
    }

    @Override
    @Transactional
    public void deletarPorId(Long id) {
        var infra = obraRepository.findById(id)
                .orElseThrow(() -> new EntidadeNaoEncontradaException("Obra", id));
        obraRepository.delete(infra);
    }

    @Override
    public Obra buscarPorId(Long id) {
        return obraRepository.findById(id)
                .map(obraMapper::toDomain)
                .orElseThrow(() -> new EntidadeNaoEncontradaException("Obra", id));
    }

    @Override
    public List<Obra> listarTodos() {
        return obraRepository.findAll().stream().map(obraMapper::toDomain).toList();
    }

    @Override
    public List<Obra> listarPorEmpresaId(Long empresaId) {
        return obraRepository.findByEmpresaId(empresaId).stream().map(obraMapper::toDomain).toList();
    }

    @Override
    public List<Obra> listarPorStatus(String status) {
        return obraRepository.findByStatus(StatusObra.valueOf(status)).stream().map(obraMapper::toDomain).toList();
    }

    @Override
    @Transactional
    public Obra salvar(Obra obra) throws DomainException {
        var infra = obraMapper.toInfra(obra);
        return obraMapper.toDomain(obraRepository.save(infra));
    }
}
