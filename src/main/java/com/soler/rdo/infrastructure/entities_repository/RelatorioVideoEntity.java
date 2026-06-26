package com.soler.rdo.infrastructure.entities_repository;

import jakarta.persistence.*;

@Entity
@Table(name = "relatorio_videos")
public class RelatorioVideoEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "relatorio_id")
    private RelatorioInfraEntity relatorio;

    @Column
    private String nomeArquivo;

    @Column
    private String nomeArquivoMiniatura;

    @Column
    private String extensaoArquivo;

    @Column
    private String duracao;

    @Column
    private Long tamanho;

    @Column
    private String descricao;

    @Column
    private String origemApp;

    @Column
    private Long timestamp;

    @Column
    private String url;

    @Column
    private String urlMiniatura;

    public RelatorioVideoEntity() {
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

    public String getNomeArquivoMiniatura() {
        return nomeArquivoMiniatura;
    }

    public void setNomeArquivoMiniatura(String nomeArquivoMiniatura) {
        this.nomeArquivoMiniatura = nomeArquivoMiniatura;
    }

    public String getExtensaoArquivo() {
        return extensaoArquivo;
    }

    public void setExtensaoArquivo(String extensaoArquivo) {
        this.extensaoArquivo = extensaoArquivo;
    }

    public String getDuracao() {
        return duracao;
    }

    public void setDuracao(String duracao) {
        this.duracao = duracao;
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

    public String getOrigemApp() {
        return origemApp;
    }

    public void setOrigemApp(String origemApp) {
        this.origemApp = origemApp;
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
