package com.soler.rdo.core.domain.entity;

import com.soler.rdo.core.domain.enums.StatusRelatorio;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class Relatorio {

    private Long id;

    private LocalDate data;

    private LocalDate dataFim;

    private String diaSemana;

    private Integer numero;

    private StatusRelatorio status;

    private String modeloRelatorio;

    private Obra obra;

    private Prazo prazo;

    private JornadaTrabalho jornadaTrabalho;

    private CondicaoClimatica climaManha;

    private CondicaoClimatica climaTarde;

    private CondicaoClimatica climaNoite;

    private String indicePluviometrico;

    private String opcaoMaoDeObra;

    private List<ItemMaoDeObra> maoDeObra = new ArrayList<>();

    private List<ItemEquipamento> equipamentos = new ArrayList<>();

    private List<ItemAtividade> atividades = new ArrayList<>();

    private List<ItemOcorrencia> ocorrencias = new ArrayList<>();

    private List<RegistroMaterial> materiaisRecebidos = new ArrayList<>();

    private List<RegistroMaterial> materiaisUtilizados = new ArrayList<>();

    private List<ItemComentario> comentarios = new ArrayList<>();

    private List<ItemFoto> fotos = new ArrayList<>();

    private List<ItemVideo> videos = new ArrayList<>();

    private List<ItemAnexo> anexos = new ArrayList<>();

    private String linkPdf;

    private Usuario criadoPor;

    private Usuario revisadoPor;

    private Usuario aprovadoPor;

    private LocalDateTime revisadoEm;

    private LocalDateTime aprovadoEm;

    private LocalDateTime criadoEm;

    private LocalDateTime atualizadoEm;

    public Relatorio() {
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

    public Obra getObra() {
        return obra;
    }

    public void setObra(Obra obra) {
        this.obra = obra;
    }

    public Prazo getPrazo() {
        return prazo;
    }

    public void setPrazo(Prazo prazo) {
        this.prazo = prazo;
    }

    public JornadaTrabalho getJornadaTrabalho() {
        return jornadaTrabalho;
    }

    public void setJornadaTrabalho(JornadaTrabalho jornadaTrabalho) {
        this.jornadaTrabalho = jornadaTrabalho;
    }

    public CondicaoClimatica getClimaManha() {
        return climaManha;
    }

    public void setClimaManha(CondicaoClimatica climaManha) {
        this.climaManha = climaManha;
    }

    public CondicaoClimatica getClimaTarde() {
        return climaTarde;
    }

    public void setClimaTarde(CondicaoClimatica climaTarde) {
        this.climaTarde = climaTarde;
    }

    public CondicaoClimatica getClimaNoite() {
        return climaNoite;
    }

    public void setClimaNoite(CondicaoClimatica climaNoite) {
        this.climaNoite = climaNoite;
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

    public List<ItemMaoDeObra> getMaoDeObra() {
        return maoDeObra;
    }

    public void setMaoDeObra(List<ItemMaoDeObra> maoDeObra) {
        this.maoDeObra = maoDeObra;
    }

    public List<ItemEquipamento> getEquipamentos() {
        return equipamentos;
    }

    public void setEquipamentos(List<ItemEquipamento> equipamentos) {
        this.equipamentos = equipamentos;
    }

    public List<ItemAtividade> getAtividades() {
        return atividades;
    }

    public void setAtividades(List<ItemAtividade> atividades) {
        this.atividades = atividades;
    }

    public List<ItemOcorrencia> getOcorrencias() {
        return ocorrencias;
    }

    public void setOcorrencias(List<ItemOcorrencia> ocorrencias) {
        this.ocorrencias = ocorrencias;
    }

    public List<RegistroMaterial> getMateriaisRecebidos() {
        return materiaisRecebidos;
    }

    public void setMateriaisRecebidos(List<RegistroMaterial> materiaisRecebidos) {
        this.materiaisRecebidos = materiaisRecebidos;
    }

    public List<RegistroMaterial> getMateriaisUtilizados() {
        return materiaisUtilizados;
    }

    public void setMateriaisUtilizados(List<RegistroMaterial> materiaisUtilizados) {
        this.materiaisUtilizados = materiaisUtilizados;
    }

    public List<ItemComentario> getComentarios() {
        return comentarios;
    }

    public void setComentarios(List<ItemComentario> comentarios) {
        this.comentarios = comentarios;
    }

    public List<ItemFoto> getFotos() {
        return fotos;
    }

    public void setFotos(List<ItemFoto> fotos) {
        this.fotos = fotos;
    }

    public List<ItemVideo> getVideos() {
        return videos;
    }

    public void setVideos(List<ItemVideo> videos) {
        this.videos = videos;
    }

    public List<ItemAnexo> getAnexos() {
        return anexos;
    }

    public void setAnexos(List<ItemAnexo> anexos) {
        this.anexos = anexos;
    }

    public String getLinkPdf() {
        return linkPdf;
    }

    public void setLinkPdf(String linkPdf) {
        this.linkPdf = linkPdf;
    }

    public Usuario getCriadoPor() {
        return criadoPor;
    }

    public void setCriadoPor(Usuario criadoPor) {
        this.criadoPor = criadoPor;
    }

    public Usuario getRevisadoPor() {
        return revisadoPor;
    }

    public void setRevisadoPor(Usuario revisadoPor) {
        this.revisadoPor = revisadoPor;
    }

    public Usuario getAprovadoPor() {
        return aprovadoPor;
    }

    public void setAprovadoPor(Usuario aprovadoPor) {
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
