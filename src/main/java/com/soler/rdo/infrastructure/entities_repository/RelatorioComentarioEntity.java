package com.soler.rdo.infrastructure.entities_repository;

import java.time.LocalDateTime;

import jakarta.persistence.*;

@Entity
@Table(name = "relatorio_comentarios")
public class RelatorioComentarioEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "relatorio_id")
    private RelatorioInfraEntity relatorio;

    @Column
    private String descricao;

    @Column
    private LocalDateTime criadoEm;

    @Column
    private String nomeAutor;

    @Column
    private Boolean perfilClienteAutor;

    @Column
    private Long autorId;

    public RelatorioComentarioEntity() {
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public RelatorioInfraEntity getRelatorio() {
        return relatorio;
    }

    public void setRelatorio(RelatorioInfraEntity relatorio) {
        this.relatorio = relatorio;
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
