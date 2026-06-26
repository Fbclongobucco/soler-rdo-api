package com.soler.rdo.infrastructure.entities_repository;

import jakarta.persistence.*;

@Entity
@Table(name = "relatorio_fotos")
public class RelatorioFotoEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "relatorio_id")
    private RelatorioInfraEntity relatorio;

    @Column
    private String nomeArquivo;

    @Column
    private Long tamanho;

    @Column
    private String descricao;

    @Column
    private String tarefaId;

    @Column
    private String ocorrenciaId;

    @Column
    private Long timestamp;

    @Column
    private String url;

    @Column
    private String urlMiniatura;

    public RelatorioFotoEntity() {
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

    public String getNomeArquivo() {
        return nomeArquivo;
    }

    public void setNomeArquivo(String nomeArquivo) {
        this.nomeArquivo = nomeArquivo;
    }

    public Long getTamanho() {
        return tamanho;
    }

    public void setTamanho(Long tamanho) {
        this.tamanho = tamanho;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public String getTarefaId() {
        return tarefaId;
    }

    public void setTarefaId(String tarefaId) {
        this.tarefaId = tarefaId;
    }

    public String getOcorrenciaId() {
        return ocorrenciaId;
    }

    public void setOcorrenciaId(String ocorrenciaId) {
        this.ocorrenciaId = ocorrenciaId;
    }

    public Long getTimestamp() {
        return timestamp;
    }

    public void setTimestamp(Long timestamp) {
        this.timestamp = timestamp;
    }

    public String getUrl() {
        return url;
    }

    public void setUrl(String url) {
        this.url = url;
    }

    public String getUrlMiniatura() {
        return urlMiniatura;
    }

    public void setUrlMiniatura(String urlMiniatura) {
        this.urlMiniatura = urlMiniatura;
    }
}
