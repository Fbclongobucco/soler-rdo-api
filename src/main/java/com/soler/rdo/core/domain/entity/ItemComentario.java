package com.soler.rdo.core.domain.entity;

import java.time.LocalDateTime;

public class ItemComentario {

    private String descricao;
    private LocalDateTime criadoEm;
    private String nomeAutor;
    private Boolean perfilClienteAutor;
    private Long autorId;

    public ItemComentario() {
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public LocalDateTime getCriadoEm() {
        return criadoEm;
    }

    public void setCriadoEm(LocalDateTime criadoEm) {
        this.criadoEm = criadoEm;
    }

    public String getNomeAutor() {
        return nomeAutor;
    }

    public void setNomeAutor(String nomeAutor) {
        this.nomeAutor = nomeAutor;
    }

    public Boolean getPerfilClienteAutor() {
        return perfilClienteAutor;
    }

    public void setPerfilClienteAutor(Boolean perfilClienteAutor) {
        this.perfilClienteAutor = perfilClienteAutor;
    }

    public Long getAutorId() {
        return autorId;
    }

    public void setAutorId(Long autorId) {
        this.autorId = autorId;
    }
}
