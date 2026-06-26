package com.soler.rdo.core.domain.entity;

public class Prazo {

    private Integer contratual;
    private Integer decorrido;
    private Integer restante;

    public Prazo() {
    }

    public Integer getContratual() {
        return contratual;
    }

    public void setContratual(Integer contratual) {
        this.contratual = contratual;
    }

    public Integer getDecorrido() {
        return decorrido;
    }

    public void setDecorrido(Integer decorrido) {
        this.decorrido = decorrido;
    }

    public Integer getRestante() {
        return restante;
    }

    public void setRestante(Integer restante) {
        this.restante = restante;
    }
}
