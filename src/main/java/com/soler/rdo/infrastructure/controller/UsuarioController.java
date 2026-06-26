package com.soler.rdo.infrastructure.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.soler.rdo.application.dtos.usuarios.AtualizaUsuarioDto;
import com.soler.rdo.application.dtos.usuarios.CriaUsuarioDto;
import com.soler.rdo.application.dtos.usuarios.UsuarioRespostaDto;
import com.soler.rdo.application.gateway.UsuarioGateway;
import com.soler.rdo.core.domain.entity.Usuario;
import com.soler.rdo.core.exception.EntidadeNaoEncontradaException;
import com.soler.rdo.infrastructure.repository.UsuarioRepository;
import com.soler.rdo.infrastructure.security.UserDetailsImpl;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/usuarios")
public class UsuarioController {

    private final UsuarioGateway usuarioGateway;
    private final UsuarioRepository usuarioRepository;

    public UsuarioController(UsuarioGateway usuarioGateway, UsuarioRepository usuarioRepository) {
        this.usuarioGateway = usuarioGateway;
        this.usuarioRepository = usuarioRepository;
    }

    @GetMapping("/me")
    public ResponseEntity<UsuarioRespostaDto> me() {
        var auth = SecurityContextHolder.getContext().getAuthentication();
        var userDetails = (UserDetailsImpl) auth.getPrincipal();
        var usuario = usuarioRepository.findByEmail(userDetails.getUsername())
                .orElseThrow(() -> new EntidadeNaoEncontradaException("Usuario", userDetails.getUsername()));
        return ResponseEntity.ok(toRespostaDto(usuarioGateway.buscarPorId(usuario.getId())));
    }

    @PreAuthorize("hasRole('ADMIN')")
    @PostMapping
    public ResponseEntity<UsuarioRespostaDto> criar(@Valid @RequestBody CriaUsuarioDto dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(usuarioGateway.criar(dto));
    }

    @PreAuthorize("hasRole('ADMIN')")
    @PutMapping("/{id}")
    public ResponseEntity<UsuarioRespostaDto> atualizar(@PathVariable Long id, @Valid @RequestBody AtualizaUsuarioDto dto) {
        var dtoComId = new AtualizaUsuarioDto(id, dto.nome(), dto.telefone());
        var usuario = usuarioGateway.atualizar(id, dtoComId);
        return ResponseEntity.ok(toRespostaDto(usuario));
    }

    @PreAuthorize("hasRole('ADMIN')")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletar(@PathVariable Long id) {
        usuarioGateway.deletarPorId(id);
        return ResponseEntity.noContent().build();
    }

    @PreAuthorize("hasRole('ADMIN')")
    @GetMapping("/{id}")
    public ResponseEntity<UsuarioRespostaDto> buscarPorId(@PathVariable Long id) {
        return ResponseEntity.ok(toRespostaDto(usuarioGateway.buscarPorId(id)));
    }

    @PreAuthorize("hasRole('ADMIN')")
    @GetMapping
    public ResponseEntity<List<UsuarioRespostaDto>> listar() {
        var lista = usuarioGateway.listarTodos().stream()
                .map(this::toRespostaDto)
                .toList();
        return ResponseEntity.ok(lista);
    }

    private UsuarioRespostaDto toRespostaDto(Usuario usuario) {
        return new UsuarioRespostaDto(
                usuario.getId(),
                usuario.getNome(),
                usuario.getEmail(),
                usuario.getTelefone(),
                Boolean.TRUE.equals(usuario.getAtivo()),
                usuario.getPapel() != null ? usuario.getPapel().name() : null
        );
    }
}
