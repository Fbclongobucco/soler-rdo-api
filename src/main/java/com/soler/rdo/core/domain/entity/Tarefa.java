package com.soler.rdo.core.domain.entity;

import com.soler.rdo.core.domain.enums.StatusTarefa;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public class Tarefa {

    private Long id;

    private String nome;

    private String codigoItem;

    private Integer posicao;

    private String descricao;

    private String unidade;

    private BigDecimal qtdEstimada;

    private StatusTarefa status;

    private Integer porcentagem;

    private ControleProducao controleProducao;

    private Integer totalFotos;

    private String totalHoras;

    private Etapa etapa;

    private LocalDateTime criadoEm;

    private LocalDateTime atualizadoEm;

    public Tarefa() {
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getCodigoItem() {
        return codigoItem;
    }

    public void setCodigoItem(String codigoItem) {
        this.codigoItem = codigoItem;
    }

    public Integer getPosicao() {
        return posicao;
    }

    public void setPosicao(Integer posicao) {
        this.posicao = posicao;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public String getUnidade() {
        return unidade;
    }

    public void setUnidade(String unidade) {
        this.unidade = unidade;
    }

    public BigDecimal getQtdEstimada() {
        return qtdEstimada;
    }

    public void setQtdEstimada(BigDecimal qtdEstimada) {
        this.qtdEstimada = qtdEstimada;
    }

    public StatusTarefa getStatus() {
        return status;
    }

    public void setStatus(StatusTarefa status) {
        this.status = status;
    }

    public Integer getPorcentagem() {
        return porcentagem;
    }

    public void setPorcentagem(Integer porcentagem) {
        this.porcentagem = porcentagem;
    }

    public ControleProducao getControleProducao() {
        return controleProducao;
    }

    public void setControleProducao(ControleProducao controleProducao) {
        this.controleProducao = controleProducao;
    }

    public Integer getTotalFotos() {
        return totalFotos;
    }

    public void setTotalFotos(Integer totalFotos) {
        this.totalFotos = totalFotos;
    }

    public String getTotalHoras() {
        return totalHoras;
    }

    public void setTotalHoras(String totalHoras) {
        this.totalHoras = totalHoras;
    }

    public Etapa getEtapa() {
        return etapa;
    }

    public void setEtapa(Etapa etapa) {
        this.etapa = etapa;
    }

    public LocalDateTime getCriadoEm() {
        return criadoEm;
    }

    public void setCriadoEm(LocalDateTime criadoEm) {
        this.criadoEm = criadoEm;
    }

    public LocalDateTime getAtualizadoEm() {
        return atualizadoEm;
    }

    public void setAtualizadoEm(LocalDateTime atualizadoEm) {
        this.atualizadoEm = atualizadoEm;
    }
}
