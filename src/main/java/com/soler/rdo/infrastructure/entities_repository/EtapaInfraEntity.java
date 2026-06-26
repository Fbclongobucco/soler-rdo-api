package com.soler.rdo.infrastructure.entities_repository;

import jakarta.persistence.*;
import org.hibernate.annotations.CreationTimestamp;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "etapas")
public class EtapaInfraEntity {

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
    private BigDecimal porcentagem;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "obra_id")
    private ObraInfraEntity obra;

    @OneToMany(mappedBy = "etapa", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<TarefaInfraEntity> tarefas = new ArrayList<>();

    @CreationTimestamp
    @Column
    private LocalDateTime criadoEm;

    public EtapaInfraEntity() {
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

    public BigDecimal getPorcentagem() {
        return porcentagem;
    }

    public void setPorcentagem(BigDecimal porcentagem) {
        this.porcentagem = porcentagem;
    }

    public ObraInfraEntity getObra() {
        return obra;
    }

    public void setObra(ObraInfraEntity obra) {
        this.obra = obra;
    }

    public List<TarefaInfraEntity> getTarefas() {
        return tarefas;
    }

    public void setTarefas(List<TarefaInfraEntity> tarefas) {
        this.tarefas = tarefas;
    }

    public LocalDateTime getCriadoEm() {
        return criadoEm;
    }

    public void setCriadoEm(LocalDateTime criadoEm) {
        this.criadoEm = criadoEm;
    }
}
