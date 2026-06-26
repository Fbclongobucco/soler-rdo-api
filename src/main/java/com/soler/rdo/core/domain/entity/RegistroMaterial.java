package com.soler.rdo.core.domain.entity;

public class RegistroMaterial {

    private String descricao;
    private Integer quantidade;

    public RegistroMaterial() {
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public Integer getQuantidade() {
        return quantidade;
    }

    public void setQuantidade(Integer quantidade) {
        this.quantidade = quantidade;
    }
}
