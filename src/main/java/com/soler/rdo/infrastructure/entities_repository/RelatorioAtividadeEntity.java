package com.soler.rdo.infrastructure.entities_repository;

import java.math.BigDecimal;

import jakarta.persistence.*;

@Entity
@Table(name = "relatorio_atividades")
public class RelatorioAtividadeEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "relatorio_id")
    private RelatorioInfraEntity relatorio;

    @Column
    private Boolean exibirDetalhes;

    @Column
    private Boolean cronograma;

    @Column
    private String tarefaId;

    @Column
    private String item;

    @Column
    private String descricao;

    @Column
    private String observacoes;

    @Column
    private Integer porcentagem;

    @Column
    private Integer porcentagemAnterior;

    @Column
    private Boolean controleAtivo;

    @Column
    private String controleUnidade;

    @Column
    private BigDecimal controleQuantidade;

    @Column
    private BigDecimal controleRealizado;

    @Column
    private BigDecimal controleRealizadoAnterior;

    @Column
    private BigDecimal controleAcumulado;

    @Column
    private String status;

    @Column
    private String itemEtapa;

    @Column
    private String descricaoEtapa;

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

    public RelatorioAtividadeEntity() {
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

    public Boolean getControleAtivo() {
        return controleAtivo;
    }

    public void setControleAtivo(Boolean controleAtivo) {
        this.controleAtivo = controleAtivo;
    }

    public String getControleUnidade() {
        return controleUnidade;
    }

    public void setControleUnidade(String controleUnidade) {
        this.controleUnidade = controleUnidade;
    }

    public BigDecimal getControleQuantidade() {
        return controleQuantidade;
    }

    public void setControleQuantidade(BigDecimal controleQuantidade) {
        this.controleQuantidade = controleQuantidade;
    }

    public BigDecimal getControleRealizado() {
        return controleRealizado;
    }

    public void setControleRealizado(BigDecimal controleRealizado) {
        this.controleRealizado = controleRealizado;
    }

    public BigDecimal getControleRealizadoAnterior() {
        return controleRealizadoAnterior;
    }

    public void setControleRealizadoAnterior(BigDecimal controleRealizadoAnterior) {
        this.controleRealizadoAnterior = controleRealizadoAnterior;
    }

    public BigDecimal getControleAcumulado() {
        return controleAcumulado;
    }

    public void setControleAcumulado(BigDecimal controleAcumulado) {
        this.controleAcumulado = controleAcumulado;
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
}
