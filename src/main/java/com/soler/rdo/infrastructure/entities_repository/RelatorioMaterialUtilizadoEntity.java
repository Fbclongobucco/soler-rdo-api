package com.soler.rdo.infrastructure.entities_repository;

import jakarta.persistence.*;

@Entity
@Table(name = "relatorio_materiais_utilizados")
public class RelatorioMaterialUtilizadoEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "relatorio_id")
    private RelatorioInfraEntity relatorio;

    @Column
    private String descricao;

    @Column
    private Integer quantidade;

    public RelatorioMaterialUtilizadoEntity() {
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

    public Integer getQuantidade() {
        return quantidade;
    }

    public void setQuantidade(Integer quantidade) {
        this.quantidade = quantidade;
    }
}
