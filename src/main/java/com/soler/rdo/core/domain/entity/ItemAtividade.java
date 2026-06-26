package com.soler.rdo.core.domain.entity;

public class ItemAtividade {

    private Boolean exibirDetalhes;
    private Boolean cronograma;
    private String tarefaId;
    private String item;
    private String descricao;
    private String observacoes;
    private Integer porcentagem;
    private Integer porcentagemAnterior;
    private ControleProducao controleProducao;
    private String status;
    private String itemEtapa;
    private String descricaoEtapa;
    private RegistroTempo registroTempo;

    public ItemAtividade() {
    }

    public Boolean getExibirDetalhes() {
        return exibirDetalhes;
    }

    public void setExibirDetalhes(Boolean exibirDetalhes) {
        this.exibirDetalhes = exibirDetalhes;
    }

    public Boolean getCronograma() {
        return cronograma;
    }

    public void setCronograma(Boolean cronograma) {
        this.cronograma = cronograma;
    }

    public String getTarefaId() {
        return tarefaId;
    }

    public void setTarefaId(String tarefaId) {
        this.tarefaId = tarefaId;
    }

    public String getItem() {
        return item;
    }

    public void setItem(String item) {
        this.item = item;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public String getObservacoes() {
        return observacoes;
    }

    public void setObservacoes(String observacoes) {
        this.observacoes = observacoes;
    }

    public Integer getPorcentagem() {
        return porcentagem;
    }

    public void setPorcentagem(Integer porcentagem) {
        this.porcentagem = porcentagem;
    }

    public Integer getPorcentagemAnterior() {
        return porcentagemAnterior;
    }

    public void setPorcentagemAnterior(Integer porcentagemAnterior) {
        this.porcentagemAnterior = porcentagemAnterior;
    }

    public ControleProducao getControleProducao() {
        return controleProducao;
    }

    public void setControleProducao(ControleProducao controleProducao) {
        this.controleProducao = controleProducao;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getItemEtapa() {
        return itemEtapa;
    }

    public void setItemEtapa(String itemEtapa) {
        this.itemEtapa = itemEtapa;
    }

    public String getDescricaoEtapa() {
        return descricaoEtapa;
    }

    public void setDescricaoEtapa(String descricaoEtapa) {
        this.descricaoEtapa = descricaoEtapa;
    }

    public RegistroTempo getRegistroTempo() {
        return registroTempo;
    }

    public void setRegistroTempo(RegistroTempo registroTempo) {
        this.registroTempo = registroTempo;
    }
}
