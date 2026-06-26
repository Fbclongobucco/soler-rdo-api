package com.soler.rdo.infrastructure.service;

import com.soler.rdo.core.domain.entity.Etapa;
import com.soler.rdo.core.exception.DomainException;
import com.soler.rdo.core.exception.EntidadeNaoEncontradaException;
import com.soler.rdo.core.usecases.EtapaUseCase;
import com.soler.rdo.infrastructure.mapper.EtapaMapper;
import com.soler.rdo.infrastructure.repository.EtapaRepository;
import com.soler.rdo.infrastructure.repository.ObraRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class EtapaService implements EtapaUseCase {

    private final EtapaRepository etapaRepository;
    private final ObraRepository obraRepository;
    private final EtapaMapper etapaMapper;

    public EtapaService(EtapaRepository etapaRepository, ObraRepository obraRepository,
                        EtapaMapper etapaMapper) {
        this.etapaRepository = etapaRepository;
        this.obraRepository = obraRepository;
        this.etapaMapper = etapaMapper;
    }

    @Override
    @Transactional
    public Etapa criar(Etapa etapa) throws DomainException {
        if (etapa.getObra() != null && etapa.getObra().getId() != null) {
            obraRepository.findById(etapa.getObra().getId())
                    .orElseThrow(() -> new EntidadeNaoEncontradaException("Obra", etapa.getObra().getId()));
        }
        var infra = etapaMapper.toInfra(etapa);
        infra.setCriadoEm(LocalDateTime.now());
        var saved = etapaRepository.save(infra);
        return etapaMapper.toDomain(saved);
    }

    @Override
    @Transactional
    public Etapa atualizar(Etapa etapa) throws DomainException {
        var infra = etapaRepository.findById(etapa.getId())
                .orElseThrow(() -> new EntidadeNaoEncontradaException("Etapa", etapa.getId()));
        etapaMapper.mergeIntoInfra(etapa, infra);
        var saved = etapaRepository.save(infra);
        return etapaMapper.toDomain(saved);
    }

    @Override
    @Transactional
    public void deletarPorId(Long id) {
        var infra = etapaRepository.findById(id)
                .orElseThrow(() -> new EntidadeNaoEncontradaException("Etapa", id));
        etapaRepository.delete(infra);
    }

    @Override
    public Etapa buscarPorId(Long id) {
        return etapaRepository.findById(id)
                .map(etapaMapper::toDomain)
                .orElseThrow(() -> new EntidadeNaoEncontradaException("Etapa", id));
    }

    @Override
    public List<Etapa> listarPorObraId(Long obraId) {
        return etapaRepository.findByObraId(obraId).stream().map(etapaMapper::toDomain).toList();
    }

    @Override
    @Transactional
    public Etapa salvar(Etapa etapa) throws DomainException {
        var saved = etapaRepository.save(etapaMapper.toInfra(etapa));
        return etapaMapper.toDomain(saved);
    }
}
