package com.soler.rdo.core.domain.entity;

public class ItemVideo {

    private String nomeArquivo;
    private String nomeArquivoMiniatura;
    private String extensaoArquivo;
    private String duracao;
    private Long tamanho;
    private String descricao;
    private String origemApp;
    private Long timestamp;
    private String url;
    private String urlMiniatura;

    public ItemVideo() {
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
