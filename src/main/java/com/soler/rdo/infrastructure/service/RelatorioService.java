package com.soler.rdo.infrastructure.service;

import com.soler.rdo.core.domain.entity.Relatorio;
import com.soler.rdo.core.domain.enums.StatusRelatorio;
import com.soler.rdo.core.exception.DomainException;
import com.soler.rdo.core.exception.EntidadeNaoEncontradaException;
import com.soler.rdo.core.usecases.RelatorioUseCase;
import com.soler.rdo.infrastructure.entities_repository.RelatorioInfraEntity;
import com.soler.rdo.infrastructure.mapper.RelatorioMapper;
import com.soler.rdo.infrastructure.repository.ObraRepository;
import com.soler.rdo.infrastructure.repository.RelatorioRepository;
import com.soler.rdo.infrastructure.repository.UsuarioRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
public class RelatorioService implements RelatorioUseCase {

    private final RelatorioRepository relatorioRepository;
    private final ObraRepository obraRepository;
    private final UsuarioRepository usuarioRepository;
    private final RelatorioMapper relatorioMapper;

    public RelatorioService(RelatorioRepository relatorioRepository,
                            ObraRepository obraRepository,
                            UsuarioRepository usuarioRepository,
                            RelatorioMapper relatorioMapper) {
        this.relatorioRepository = relatorioRepository;
        this.obraRepository = obraRepository;
        this.usuarioRepository = usuarioRepository;
        this.relatorioMapper = relatorioMapper;
    }

    @Override
    @Transactional
    public Relatorio criar(Relatorio relatorio) throws DomainException {
        if (relatorio.getObra() != null && relatorio.getObra().getId() != null) {
            obraRepository.findById(relatorio.getObra().getId())
                    .orElseThrow(() -> new EntidadeNaoEncontradaException("Obra", relatorio.getObra().getId()));
        }
        if (relatorio.getCriadoPor() != null && relatorio.getCriadoPor().getId() != null) {
            usuarioRepository.findById(relatorio.getCriadoPor().getId())
                    .orElseThrow(() -> new EntidadeNaoEncontradaException("Usuario", relatorio.getCriadoPor().getId()));
        }
        var infra = toInfra(relatorio);
        infra.setStatus(StatusRelatorio.RASCUNHO);
        infra.setCriadoEm(LocalDateTime.now());
        var saved = relatorioRepository.save(infra);
        return toDomain(saved);
    }

    @Override
    @Transactional
    public Relatorio atualizar(Relatorio relatorio) throws DomainException {
        var infra = relatorioRepository.findById(relatorio.getId())
                .orElseThrow(() -> new EntidadeNaoEncontradaException("Relatorio", relatorio.getId()));
        relatorioMapper.mergeIntoInfra(relatorio, infra);
        var saved = relatorioRepository.save(infra);
        return toDomain(saved);
    }

    @Override
    @Transactional
    public void deletarPorId(Long id) {
        var infra = relatorioRepository.findById(id)
                .orElseThrow(() -> new EntidadeNaoEncontradaException("Relatorio", id));
        relatorioRepository.delete(infra);
    }

    @Override
    public Relatorio buscarPorId(Long id) {
        return relatorioRepository.findById(id)
                .map(this::toDomain)
                .orElseThrow(() -> new EntidadeNaoEncontradaException("Relatorio", id));
    }

    @Override
    public List<Relatorio> listarPorObraId(Long obraId) {
        return relatorioRepository.findByObraId(obraId).stream().map(this::toDomain).toList();
    }

    @Override
    public List<Relatorio> listarPorObraIdEPeriodo(Long obraId, LocalDate inicio, LocalDate fim) {
        return relatorioRepository.findByObraIdAndDataBetween(obraId, inicio, fim).stream()
                .map(this::toDomain).toList();
    }

    @Override
    public Optional<Relatorio> buscarPorObraIdENumero(Long obraId, Integer numero) {
        return relatorioRepository.findByObraIdAndNumero(obraId, numero).map(this::toDomain);
    }

    @Override
    public List<Relatorio> listarPorStatus(String status) {
        return relatorioRepository.findByStatus(StatusRelatorio.valueOf(status)).stream().map(this::toDomain).toList();
    }

    @Override
    public List<Relatorio> listarPorUsuarioId(Long usuarioId) {
        return relatorioRepository.findByCriadoPorId(usuarioId).stream().map(this::toDomain).toList();
    }

    @Override
    @Transactional
    public Relatorio salvar(Relatorio relatorio) throws DomainException {
        var saved = relatorioRepository.save(toInfra(relatorio));
        return toDomain(saved);
    }

    private RelatorioInfraEntity toInfra(Relatorio relatorio) {
        return relatorioMapper.toInfra(relatorio);
    }

    private Relatorio toDomain(RelatorioInfraEntity infra) {
        return relatorioMapper.toDomain(infra);
    }
}
