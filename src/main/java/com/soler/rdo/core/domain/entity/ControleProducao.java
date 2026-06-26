package com.soler.rdo.core.domain.entity;

import java.math.BigDecimal;

public class ControleProducao {

    private Boolean ativo = false;
    private String unidade;
    private BigDecimal quantidade;
    private BigDecimal realizado;
    private BigDecimal realizadoAnterior;
    private BigDecimal acumulado;

    public ControleProducao() {
    }

    public Boolean getAtivo() {
        return ativo;
    }

    public void setAtivo(Boolean ativo) {
        this.ativo = ativo;
    }

    public String getUnidade() {
        return unidade;
    }

    public void setUnidade(String unidade) {
        this.unidade = unidade;
    }

    public BigDecimal getQuantidade() {
        return quantidade;
    }

    public void setQuantidade(BigDecimal quantidade) {
        this.quantidade = quantidade;
    }

    public BigDecimal getRealizado() {
        return realizado;
    }

    public void setRealizado(BigDecimal realizado) {
        this.realizado = realizado;
    }

    public BigDecimal getRealizadoAnterior() {
        return realizadoAnterior;
    }

    public void setRealizadoAnterior(BigDecimal realizadoAnterior) {
        this.realizadoAnterior = realizadoAnterior;
    }

    public BigDecimal getAcumulado() {
        return acumulado;
    }

    public void setAcumulado(BigDecimal acumulado) {
        this.acumulado = acumulado;
    }
}
