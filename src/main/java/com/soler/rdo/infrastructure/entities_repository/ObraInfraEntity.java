package com.soler.rdo.infrastructure.entities_repository;

import com.soler.rdo.core.domain.enums.StatusObra;

import jakarta.persistence.*;
import org.hibernate.annotations.BatchSize;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "obras")
public class ObraInfraEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column
    private String nome;

    @Column
    private String descricao;

    @Column
    private String numeroContrato;

    @Column
    private String endereco;

    @Column
    private String cidade;

    @Column
    private String estado;

    @Column
    private LocalDate dataInicio;

    @Column
    private LocalDate dataFimPrevista;

    @Column
    private LocalDate dataFimReal;

    @Column
    private String engenheiroResponsavel;

    @Column
    private String numeroCrea;

    @Column
    private String nomeCliente;

    @Enumerated(EnumType.STRING)
    @Column
    private StatusObra status;

    @Column(name = "prazo_contratual")
    private Integer prazoContratual;

    @Column(name = "prazo_decorrido")
    private Integer prazoDecorrido;

    @Column(name = "prazo_restante")
    private Integer prazoRestante;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "empresa_id")
    private EmpresaInfraEntity empresa;

    @Column
    private String urlFoto;

    @Column
    private String observacoes;

    @Column
    private String modeloRelatorio;

    @Column
    private String linkPdf;

    @BatchSize(size = 20)
    @OneToMany(mappedBy = "obra", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<EtapaInfraEntity> etapas = new ArrayList<>();

    @CreationTimestamp
    @Column
    private LocalDateTime criadoEm;

    @UpdateTimestamp
    @Column
    private LocalDateTime atualizadoEm;

    public ObraInfraEntity() {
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

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public String getNumeroContrato() {
        return numeroContrato;
    }

    public void setNumeroContrato(String numeroContrato) {
        this.numeroContrato = numeroContrato;
    }

    public String getEndereco() {
        return endereco;
    }

    public void setEndereco(String endereco) {
        this.endereco = endereco;
    }

    public String getCidade() {
        return cidade;
    }

    public void setCidade(String cidade) {
        this.cidade = cidade;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public LocalDate getDataInicio() {
        return dataInicio;
    }

    public void setDataInicio(LocalDate dataInicio) {
        this.dataInicio = dataInicio;
    }

    public LocalDate getDataFimPrevista() {
        return dataFimPrevista;
    }

    public void setDataFimPrevista(LocalDate dataFimPrevista) {
        this.dataFimPrevista = dataFimPrevista;
    }

    public LocalDate getDataFimReal() {
        return dataFimReal;
    }

    public void setDataFimReal(LocalDate dataFimReal) {
        this.dataFimReal = dataFimReal;
    }

    public String getEngenheiroResponsavel() {
        return engenheiroResponsavel;
    }

    public void setEngenheiroResponsavel(String engenheiroResponsavel) {
        this.engenheiroResponsavel = engenheiroResponsavel;
    }

    public String getNumeroCrea() {
        return numeroCrea;
    }

    public void setNumeroCrea(String numeroCrea) {
        this.numeroCrea = numeroCrea;
    }

    public String getNomeCliente() {
        return nomeCliente;
    }

    public void setNomeCliente(String nomeCliente) {
        this.nomeCliente = nomeCliente;
    }

    public StatusObra getStatus() {
        return status;
    }

    public void setStatus(StatusObra status) {
        this.status = status;
    }

    public Integer getPrazoContratual() {
        return prazoContratual;
    }

    public void setPrazoContratual(Integer prazoContratual) {
        this.prazoContratual = prazoContratual;
    }

    public Integer getPrazoDecorrido() {
        return prazoDecorrido;
    }

    public void setPrazoDecorrido(Integer prazoDecorrido) {
        this.prazoDecorrido = prazoDecorrido;
    }

    public Integer getPrazoRestante() {
        return prazoRestante;
    }

    public void setPrazoRestante(Integer prazoRestante) {
        this.prazoRestante = prazoRestante;
    }

    public EmpresaInfraEntity getEmpresa() {
        return empresa;
    }

    public void setEmpresa(EmpresaInfraEntity empresa) {
        this.empresa = empresa;
    }

    public String getUrlFoto() {
        return urlFoto;
    }

    public void setUrlFoto(String urlFoto) {
        this.urlFoto = urlFoto;
    }

    public String getObservacoes() {
        return observacoes;
    }

    public void setObservacoes(String observacoes) {
        this.observacoes = observacoes;
    }

    public String getModeloRelatorio() {
        return modeloRelatorio;
    }

    public void setModeloRelatorio(String modeloRelatorio) {
        this.modeloRelatorio = modeloRelatorio;
    }

    public String getLinkPdf() {
        return linkPdf;
    }

    public void setLinkPdf(String linkPdf) {
        this.linkPdf = linkPdf;
    }

    public List<EtapaInfraEntity> getEtapas() {
        return etapas;
    }

    public void setEtapas(List<EtapaInfraEntity> etapas) {
        this.etapas = etapas;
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
