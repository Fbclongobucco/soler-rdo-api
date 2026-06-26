package com.soler.rdo.core.domain.entity;

public class RegistroTempo {

    private String inicio;
    private String fim;
    private String total;
    private Long segundos;
    private String descricao;

    public RegistroTempo() {
    }

    public String getInicio() {
        return inicio;
    }

    public void setInicio(String inicio) {
        this.inicio = inicio;
    }

    public String getFim() {
        return fim;
    }

    public void setFim(String fim) {
        this.fim = fim;
    }

    public String getTotal() {
        return total;
    }

    public void setTotal(String total) {
        this.total = total;
    }

    public Long getSegundos() {
        return segundos;
    }

    public void setSegundos(Long segundos) {
        this.segundos = segundos;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }
}
