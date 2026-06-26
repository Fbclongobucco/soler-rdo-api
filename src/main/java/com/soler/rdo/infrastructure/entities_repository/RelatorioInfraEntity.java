package com.soler.rdo.infrastructure.entities_repository;

import com.soler.rdo.core.domain.enums.StatusRelatorio;

import jakarta.persistence.*;
import org.hibernate.annotations.BatchSize;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "relatorios")
public class RelatorioInfraEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column
    private LocalDate data;

    @Column
    private LocalDate dataFim;

    @Column
    private String diaSemana;

    @Column
    private Integer numero;

    @Enumerated(EnumType.STRING)
    @Column
    private StatusRelatorio status;

    @Column
    private String modeloRelatorio;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "obra_id")
    private ObraInfraEntity obra;

    @Column(name = "prazo_contratual")
    private Integer prazoContratual;

    @Column(name = "prazo_decorrido")
    private Integer prazoDecorrido;

    @Column(name = "prazo_restante")
    private Integer prazoRestante;

    @Column(name = "jornada_inicio_expediente")
    private String jornadaInicioExpediente;

    @Column(name = "jornada_fim_expediente")
    private String jornadaFimExpediente;

    @Column(name = "jornada_inicio_intervalo")
    private String jornadaInicioIntervalo;

    @Column(name = "jornada_fim_intervalo")
    private String jornadaFimIntervalo;

    @Column(name = "jornada_horas_trabalhadas")
    private String jornadaHorasTrabalhadas;

    @Column(name = "clima_manha_condicao")
    private String climaManhaCondicao;

    @Column(name = "clima_manha_temperatura")
    private Double climaManhaTemperatura;

    @Column(name = "clima_manha_precipitacao")
    private String climaManhaPrecipitacao;

    @Column(name = "clima_tarde_condicao")
    private String climaTardeCondicao;

    @Column(name = "clima_tarde_temperatura")
    private Double climaTardeTemperatura;

    @Column(name = "clima_tarde_precipitacao")
    private String climaTardePrecipitacao;

    @Column(name = "clima_noite_condicao")
    private String climaNoiteCondicao;

    @Column(name = "clima_noite_temperatura")
    private Double climaNoiteTemperatura;

    @Column(name = "clima_noite_precipitacao")
    private String climaNoitePrecipitacao;

    @Column
    private String indicePluviometrico;

    @Column
    private String opcaoMaoDeObra;

    @BatchSize(size = 20)
    @OneToMany(mappedBy = "relatorio", cascade = CascadeType.ALL, orphanRemoval = true)
    @OrderColumn(name = "ordem")
    private List<RelatorioMaoDeObraEntity> maoDeObra = new ArrayList<>();

    @BatchSize(size = 20)
    @OneToMany(mappedBy = "relatorio", cascade = CascadeType.ALL, orphanRemoval = true)
    @OrderColumn(name = "ordem")
    private List<RelatorioEquipamentoEntity> equipamentos = new ArrayList<>();

    @BatchSize(size = 20)
    @OneToMany(mappedBy = "relatorio", cascade = CascadeType.ALL, orphanRemoval = true)
    @OrderColumn(name = "ordem")
    private List<RelatorioAtividadeEntity> atividades = new ArrayList<>();

    @BatchSize(size = 20)
    @OneToMany(mappedBy = "relatorio", cascade = CascadeType.ALL, orphanRemoval = true)
    @OrderColumn(name = "ordem")
    private List<RelatorioOcorrenciaEntity> ocorrencias = new ArrayList<>();

    @BatchSize(size = 20)
    @OneToMany(mappedBy = "relatorio", cascade = CascadeType.ALL, orphanRemoval = true)
    @OrderColumn(name = "ordem")
    private List<RelatorioMaterialRecebidoEntity> materiaisRecebidos = new ArrayList<>();

    @BatchSize(size = 20)
    @OneToMany(mappedBy = "relatorio", cascade = CascadeType.ALL, orphanRemoval = true)
    @OrderColumn(name = "ordem")
    private List<RelatorioMaterialUtilizadoEntity> materiaisUtilizados = new ArrayList<>();

    @BatchSize(size = 20)
    @OneToMany(mappedBy = "relatorio", cascade = CascadeType.ALL, orphanRemoval = true)
    @OrderColumn(name = "ordem")
    private List<RelatorioComentarioEntity> comentarios = new ArrayList<>();

    @BatchSize(size = 20)
    @OneToMany(mappedBy = "relatorio", cascade = CascadeType.ALL, orphanRemoval = true)
    @OrderColumn(name = "ordem")
    private List<RelatorioFotoEntity> fotos = new ArrayList<>();

    @BatchSize(size = 20)
    @OneToMany(mappedBy = "relatorio", cascade = CascadeType.ALL, orphanRemoval = true)
    @OrderColumn(name = "ordem")
    private List<RelatorioVideoEntity> videos = new ArrayList<>();

    @BatchSize(size = 20)
    @OneToMany(mappedBy = "relatorio", cascade = CascadeType.ALL, orphanRemoval = true)
    @OrderColumn(name = "ordem")
    private List<RelatorioAnexoEntity> anexos = new ArrayList<>();

    @Column
    private String linkPdf;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "criado_por_id")
    private UsuarioInfraEntity criadoPor;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "revisado_por_id")
    private UsuarioInfraEntity revisadoPor;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "aprovado_por_id")
    private UsuarioInfraEntity aprovadoPor;

    @Column
    private LocalDateTime revisadoEm;

    @Column
    private LocalDateTime aprovadoEm;

    @CreationTimestamp
    @Column
    private LocalDateTime criadoEm;

    @UpdateTimestamp
    @Column
    private LocalDateTime atualizadoEm;

    public RelatorioInfraEntity() {
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public LocalDate getData() {
        return data;
    }

    public void setData(LocalDate data) {
        this.data = data;
    }

    public LocalDate getDataFim() {
        return dataFim;
    }

    public void setDataFim(LocalDate dataFim) {
        this.dataFim = dataFim;
    }

    public String getDiaSemana() {
        return diaSemana;
    }

    public void setDiaSemana(String diaSemana) {
        this.diaSemana = diaSemana;
    }

    public Integer getNumero() {
        return numero;
    }

    public void setNumero(Integer numero) {
        this.numero = numero;
    }

    public StatusRelatorio getStatus() {
        return status;
    }

    public void setStatus(StatusRelatorio status) {
        this.status = status;
    }

    public String getModeloRelatorio() {
        return modeloRelatorio;
    }

    public void setModeloRelatorio(String modeloRelatorio) {
        this.modeloRelatorio = modeloRelatorio;
    }

    public ObraInfraEntity getObra() {
        return obra;
    }

    public void setObra(ObraInfraEntity obra) {
        this.obra = obra;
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

    public String getJornadaInicioExpediente() {
        return jornadaInicioExpediente;
    }

    public void setJornadaInicioExpediente(String jornadaInicioExpediente) {
        this.jornadaInicioExpediente = jornadaInicioExpediente;
    }

    public String getJornadaFimExpediente() {
        return jornadaFimExpediente;
    }

    public void setJornadaFimExpediente(String jornadaFimExpediente) {
        this.jornadaFimExpediente = jornadaFimExpediente;
    }

    public String getJornadaInicioIntervalo() {
        return jornadaInicioIntervalo;
    }

    public void setJornadaInicioIntervalo(String jornadaInicioIntervalo) {
        this.jornadaInicioIntervalo = jornadaInicioIntervalo;
    }

    public String getJornadaFimIntervalo() {
        return jornadaFimIntervalo;
    }

    public void setJornadaFimIntervalo(String jornadaFimIntervalo) {
        this.jornadaFimIntervalo = jornadaFimIntervalo;
    }

    public String getJornadaHorasTrabalhadas() {
        return jornadaHorasTrabalhadas;
    }

    public void setJornadaHorasTrabalhadas(String jornadaHorasTrabalhadas) {
        this.jornadaHorasTrabalhadas = jornadaHorasTrabalhadas;
    }

    public String getClimaManhaCondicao() {
        return climaManhaCondicao;
    }

    public void setClimaManhaCondicao(String climaManhaCondicao) {
        this.climaManhaCondicao = climaManhaCondicao;
    }

    public Double getClimaManhaTemperatura() {
        return climaManhaTemperatura;
    }

    public void setClimaManhaTemperatura(Double climaManhaTemperatura) {
        this.climaManhaTemperatura = climaManhaTemperatura;
    }

    public String getClimaManhaPrecipitacao() {
        return climaManhaPrecipitacao;
    }

    public void setClimaManhaPrecipitacao(String climaManhaPrecipitacao) {
        this.climaManhaPrecipitacao = climaManhaPrecipitacao;
    }

    public String getClimaTardeCondicao() {
        return climaTardeCondicao;
    }

    public void setClimaTardeCondicao(String climaTardeCondicao) {
        this.climaTardeCondicao = climaTardeCondicao;
    }

    public Double getClimaTardeTemperatura() {
        return climaTardeTemperatura;
    }

    public void setClimaTardeTemperatura(Double climaTardeTemperatura) {
        this.climaTardeTemperatura = climaTardeTemperatura;
    }

    public String getClimaTardePrecipitacao() {
        return climaTardePrecipitacao;
    }

    public void setClimaTardePrecipitacao(String climaTardePrecipitacao) {
        this.climaTardePrecipitacao = climaTardePrecipitacao;
    }

    public String getClimaNoiteCondicao() {
        return climaNoiteCondicao;
    }

    public void setClimaNoiteCondicao(String climaNoiteCondicao) {
        this.climaNoiteCondicao = climaNoiteCondicao;
    }

    public Double getClimaNoiteTemperatura() {
        return climaNoiteTemperatura;
    }

    public void setClimaNoiteTemperatura(Double climaNoiteTemperatura) {
        this.climaNoiteTemperatura = climaNoiteTemperatura;
    }

    public String getClimaNoitePrecipitacao() {
        return climaNoitePrecipitacao;
    }

    public void setClimaNoitePrecipitacao(String climaNoitePrecipitacao) {
        this.climaNoitePrecipitacao = climaNoitePrecipitacao;
    }

    public String getIndicePluviometrico() {
        return indicePluviometrico;
    }

    public void setIndicePluviometrico(String indicePluviometrico) {
        this.indicePluviometrico = indicePluviometrico;
    }

    public String getOpcaoMaoDeObra() {
        return opcaoMaoDeObra;
    }

    public void setOpcaoMaoDeObra(String opcaoMaoDeObra) {
        this.opcaoMaoDeObra = opcaoMaoDeObra;
    }

    public List<RelatorioMaoDeObraEntity> getMaoDeObra() {
        return maoDeObra;
    }

    public void setMaoDeObra(List<RelatorioMaoDeObraEntity> maoDeObra) {
        this.maoDeObra = maoDeObra;
    }

    public List<RelatorioEquipamentoEntity> getEquipamentos() {
        return equipamentos;
    }

    public void setEquipamentos(List<RelatorioEquipamentoEntity> equipamentos) {
        this.equipamentos = equipamentos;
    }

    public List<RelatorioAtividadeEntity> getAtividades() {
        return atividades;
    }

    public void setAtividades(List<RelatorioAtividadeEntity> atividades) {
        this.atividades = atividades;
    }

    public List<RelatorioOcorrenciaEntity> getOcorrencias() {
        return ocorrencias;
    }

    public void setOcorrencias(List<RelatorioOcorrenciaEntity> ocorrencias) {
        this.ocorrencias = ocorrencias;
    }

    public List<RelatorioMaterialRecebidoEntity> getMateriaisRecebidos() {
        return materiaisRecebidos;
    }

    public void setMateriaisRecebidos(List<RelatorioMaterialRecebidoEntity> materiaisRecebidos) {
        this.materiaisRecebidos = materiaisRecebidos;
    }

    public List<RelatorioMaterialUtilizadoEntity> getMateriaisUtilizados() {
        return materiaisUtilizados;
    }

    public void setMateriaisUtilizados(List<RelatorioMaterialUtilizadoEntity> materiaisUtilizados) {
        this.materiaisUtilizados = materiaisUtilizados;
    }

    public List<RelatorioComentarioEntity> getComentarios() {
        return comentarios;
    }

    public void setComentarios(List<RelatorioComentarioEntity> comentarios) {
        this.comentarios = comentarios;
    }

    public List<RelatorioFotoEntity> getFotos() {
        return fotos;
    }

    public void setFotos(List<RelatorioFotoEntity> fotos) {
        this.fotos = fotos;
    }

    public List<RelatorioVideoEntity> getVideos() {
        return videos;
    }

    public void setVideos(List<RelatorioVideoEntity> videos) {
        this.videos = videos;
    }

    public List<RelatorioAnexoEntity> getAnexos() {
        return anexos;
    }

    public void setAnexos(List<RelatorioAnexoEntity> anexos) {
        this.anexos = anexos;
    }

    public String getLinkPdf() {
        return linkPdf;
    }

    public void setLinkPdf(String linkPdf) {
        this.linkPdf = linkPdf;
    }

    public UsuarioInfraEntity getCriadoPor() {
        return criadoPor;
    }

    public void setCriadoPor(UsuarioInfraEntity criadoPor) {
        this.criadoPor = criadoPor;
    }

    public UsuarioInfraEntity getRevisadoPor() {
        return revisadoPor;
    }

    public void setRevisadoPor(UsuarioInfraEntity revisadoPor) {
        this.revisadoPor = revisadoPor;
    }

    public UsuarioInfraEntity getAprovadoPor() {
        return aprovadoPor;
    }

    public void setAprovadoPor(UsuarioInfraEntity aprovadoPor) {
        this.aprovadoPor = aprovadoPor;
    }

    public LocalDateTime getRevisadoEm() {
        return revisadoEm;
    }

    public void setRevisadoEm(LocalDateTime revisadoEm) {
        this.revisadoEm = revisadoEm;
    }

    public LocalDateTime getAprovadoEm() {
        return aprovadoEm;
    }

    public void setAprovadoEm(LocalDateTime aprovadoEm) {
        this.aprovadoEm = aprovadoEm;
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
