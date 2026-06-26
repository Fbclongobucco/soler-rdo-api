package com.soler.rdo.core.domain.entity;

public class ItemEquipamento {

    private String descricao;
    private Integer quantidade;
    private String horasUtilizadas;

    public ItemEquipamento() {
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

    public String getHorasUtilizadas() {
        return horasUtilizadas;
    }

    public void setHorasUtilizadas(String horasUtilizadas) {
        this.horasUtilizadas = horasUtilizadas;
    }
}
