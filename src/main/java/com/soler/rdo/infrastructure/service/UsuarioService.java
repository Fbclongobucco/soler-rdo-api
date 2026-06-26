package com.soler.rdo.infrastructure.service;

import com.soler.rdo.core.domain.entity.Usuario;
import com.soler.rdo.core.domain.enums.PapelUsuario;
import com.soler.rdo.core.exception.DadosInvalidosException;
import com.soler.rdo.core.exception.DomainException;
import com.soler.rdo.core.exception.EntidadeNaoEncontradaException;
import com.soler.rdo.core.usecases.UsuarioUseCase;
import com.soler.rdo.infrastructure.mapper.UsuarioMapper;
import com.soler.rdo.infrastructure.repository.UsuarioRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
public class UsuarioService implements UsuarioUseCase {

    private final UsuarioRepository usuarioRepository;
    private final PasswordEncoder passwordEncoder;
    private final UsuarioMapper usuarioMapper;

    public UsuarioService(UsuarioRepository usuarioRepository,
                          PasswordEncoder passwordEncoder,
                          UsuarioMapper usuarioMapper) {
        this.usuarioRepository = usuarioRepository;
        this.passwordEncoder = passwordEncoder;
        this.usuarioMapper = usuarioMapper;
    }

    @Override
    @Transactional
    public Usuario criar(Usuario usuario) throws DomainException {
        if (usuario.getEmail() != null && usuarioRepository.existsByEmail(usuario.getEmail())) {
            throw new DadosInvalidosException("email", "E-mail já cadastrado");
        }
        var infra = usuarioMapper.toInfra(usuario);
        infra.setSenha(passwordEncoder.encode(usuario.getSenha()));
        infra.setAtivo(true);
        infra.setPapel(PapelUsuario.VISUALIZADOR);
        infra.setCriadoEm(LocalDateTime.now());
        return usuarioMapper.toDomain(usuarioRepository.save(infra));
    }

    @Override
    @Transactional
    public Usuario atualizar(Usuario usuario) throws DomainException {
        var infra = usuarioRepository.findById(usuario.getId())
                .orElseThrow(() -> new EntidadeNaoEncontradaException("Usuario", usuario.getId()));
        usuarioMapper.mergeIntoInfra(usuario, infra);
        if (usuario.getSenha() != null && !usuario.getSenha().isEmpty()) {
            infra.setSenha(passwordEncoder.encode(usuario.getSenha()));
        }
        return usuarioMapper.toDomain(usuarioRepository.save(infra));
    }

    @Override
    @Transactional
    public void deletarPorId(Long id) {
        var infra = usuarioRepository.findById(id)
                .orElseThrow(() -> new EntidadeNaoEncontradaException("Usuario", id));
        usuarioRepository.delete(infra);
    }

    @Override
    public Usuario buscarPorId(Long id) {
        return usuarioMapper.toDomain(usuarioRepository.findById(id)
                .orElseThrow(() -> new EntidadeNaoEncontradaException("Usuario", id)));
    }

    @Override
    public List<Usuario> listarTodos() {
        return usuarioRepository.findAll().stream().map(usuarioMapper::toDomain).toList();
    }

    @Override
    public Optional<Usuario> buscarPorEmail(String email) {
        return usuarioRepository.findByEmail(email).map(usuarioMapper::toDomain);
    }

    @Override
    public List<Usuario> listarPorEmpresaId(Long empresaId) {
        return usuarioRepository.findByEmpresaId(empresaId).stream().map(usuarioMapper::toDomain).toList();
    }
}
