package com.soler.rdo.infrastructure.entities_repository;

import jakarta.persistence.*;

@Entity
@Table(name = "relatorio_ocorrencias")
public class RelatorioOcorrenciaEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "relatorio_id")
    private RelatorioInfraEntity relatorio;

    @Column
    private String descricao;

    @Column
    private Boolean exibirDetalhes;

    @Column
    private String tempoDescricao;

    @Column
    private String tempoInicio;

    @Column
    private String tempoFim;

    @Column
    private String tempoTotal;

    @Column
    private Long tempoSegundos;

    @Column
    private String tarefaId;

    @Column
    private String descricaoTarefa;

    @Column
    private String tags;

    public RelatorioOcorrenciaEntity() {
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

    public String getTempoDescricao() {
        return tempoDescricao;
    }

    public void setTempoDescricao(String tempoDescricao) {
        this.tempoDescricao = tempoDescricao;
    }

    public String getTempoInicio() {
        return tempoInicio;
    }

    public void setTempoInicio(String tempoInicio) {
        this.tempoInicio = tempoInicio;
    }

    public String getTempoFim() {
        return tempoFim;
    }

    public void setTempoFim(String tempoFim) {
        this.tempoFim = tempoFim;
    }

    public String getTempoTotal() {
        return tempoTotal;
    }

    public void setTempoTotal(String tempoTotal) {
        this.tempoTotal = tempoTotal;
    }

    public Long getTempoSegundos() {
        return tempoSegundos;
    }

    public void setTempoSegundos(Long tempoSegundos) {
        this.tempoSegundos = tempoSegundos;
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
