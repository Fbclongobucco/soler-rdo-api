package com.soler.rdo.core.domain.entity;

public class JornadaTrabalho {

    private String inicioExpediente;
    private String fimExpediente;
    private String inicioIntervalo;
    private String fimIntervalo;
    private String horasTrabalhadas;

    public JornadaTrabalho() {
    }

    public String getInicioExpediente() {
        return inicioExpediente;
    }

    public void setInicioExpediente(String inicioExpediente) {
        this.inicioExpediente = inicioExpediente;
    }

    public String getFimExpediente() {
        return fimExpediente;
    }

    public void setFimExpediente(String fimExpediente) {
        this.fimExpediente = fimExpediente;
    }

    public String getInicioIntervalo() {
        return inicioIntervalo;
    }

    public void setInicioIntervalo(String inicioIntervalo) {
        this.inicioIntervalo = inicioIntervalo;
    }

    public String getFimIntervalo() {
        return fimIntervalo;
    }

    public void setFimIntervalo(String fimIntervalo) {
        this.fimIntervalo = fimIntervalo;
    }

    public String getHorasTrabalhadas() {
        return horasTrabalhadas;
    }

    public void setHorasTrabalhadas(String horasTrabalhadas) {
        this.horasTrabalhadas = horasTrabalhadas;
    }
}
