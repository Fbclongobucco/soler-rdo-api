package com.soler.rdo.infrastructure.entities_repository;

import com.soler.rdo.core.domain.enums.StatusTarefa;

import jakarta.persistence.*;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "tarefas")
public class TarefaInfraEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column
    private String nome;

    @Column
    private String codigoItem;

    @Column
    private Integer posicao;

    @Column
    private String descricao;

    @Column
    private String unidade;

    @Column
    private BigDecimal qtdEstimada;

    @Enumerated(EnumType.STRING)
    @Column
    private StatusTarefa status;

    @Column
    private Integer porcentagem;

    @Column(name = "controle_ativo")
    private Boolean controleAtivo = false;

    @Column(name = "controle_unidade")
    private String controleUnidade;

    @Column(name = "controle_quantidade")
    private BigDecimal controleQuantidade;

    @Column(name = "controle_realizado")
    private BigDecimal controleRealizado;

    @Column(name = "controle_realizado_anterior")
    private BigDecimal controleRealizadoAnterior;

    @Column(name = "controle_acumulado")
    private BigDecimal controleAcumulado;

    @Column
    private Integer totalFotos;

    @Column
    private String totalHoras;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "etapa_id")
    private EtapaInfraEntity etapa;

    @CreationTimestamp
    @Column
    private LocalDateTime criadoEm;

    @UpdateTimestamp
    @Column
    private LocalDateTime atualizadoEm;

    public TarefaInfraEntity() {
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

    public EtapaInfraEntity getEtapa() {
        return etapa;
    }

    public void setEtapa(EtapaInfraEntity etapa) {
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
