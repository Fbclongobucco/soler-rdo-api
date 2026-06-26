package com.soler.rdo.core.domain.entity;

public class ItemOcorrencia {

    private String descricao;
    private Boolean exibirDetalhes;
    private RegistroTempo registroTempo;
    private String tarefaId;
    private String descricaoTarefa;
    private String tags;

    public ItemOcorrencia() {
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public Boolean getExibirDetalhes() {
        return exibirDetalhes;
    }

    public void setExibirDetalhes(Boolean exibirDetalhes) {
        this.exibirDetalhes = exibirDetalhes;
    }

    public RegistroTempo getRegistroTempo() {
        return registroTempo;
    }

    public void setRegistroTempo(RegistroTempo registroTempo) {
        this.registroTempo = registroTempo;
    }

    public String getTarefaId() {
        return tarefaId;
    }

    public void setTarefaId(String tarefaId) {
        this.tarefaId = tarefaId;
    }

    public String getDescricaoTarefa() {
        return descricaoTarefa;
    }

    public void setDescricaoTarefa(String descricaoTarefa) {
        this.descricaoTarefa = descricaoTarefa;
    }

    public String getTags() {
        return tags;
    }

    public void setTags(String tags) {
        this.tags = tags;
    }
}
