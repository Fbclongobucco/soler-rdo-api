package com.soler.rdo.core.domain.entity;

import org.junit.jupiter.api.Test;

import java.time.LocalDate;

import static org.assertj.core.api.Assertions.assertThat;

class RelatorioTest {

    @Test
    void deveInicializarListasComoArrayListVazias() {
        var relatorio = new Relatorio();

        assertThat(relatorio.getMaoDeObra()).isNotNull().isEmpty();
        assertThat(relatorio.getEquipamentos()).isNotNull().isEmpty();
        assertThat(relatorio.getAtividades()).isNotNull().isEmpty();
        assertThat(relatorio.getOcorrencias()).isNotNull().isEmpty();
        assertThat(relatorio.getMateriaisRecebidos()).isNotNull().isEmpty();
        assertThat(relatorio.getMateriaisUtilizados()).isNotNull().isEmpty();
        assertThat(relatorio.getComentarios()).isNotNull().isEmpty();
        assertThat(relatorio.getFotos()).isNotNull().isEmpty();
        assertThat(relatorio.getVideos()).isNotNull().isEmpty();
        assertThat(relatorio.getAnexos()).isNotNull().isEmpty();
    }

    @Test
    void deveDefinirERecuperarCamposBasicos() {
        var relatorio = new Relatorio();
        relatorio.setId(1L);
        relatorio.setData(LocalDate.of(2026, 6, 25));
        relatorio.setDiaSemana("Quinta-feira");
        relatorio.setNumero(42);
        relatorio.setModeloRelatorio("MODELO_A");
        relatorio.setIndicePluviometrico("10mm");
        relatorio.setOpcaoMaoDeObra("TERCEIRIZADA");
        relatorio.setLinkPdf("http://pdf.link/1");

        assertThat(relatorio.getId()).isEqualTo(1L);
        assertThat(relatorio.getData()).isEqualTo(LocalDate.of(2026, 6, 25));
        assertThat(relatorio.getDiaSemana()).isEqualTo("Quinta-feira");
        assertThat(relatorio.getNumero()).isEqualTo(42);
        assertThat(relatorio.getModeloRelatorio()).isEqualTo("MODELO_A");
        assertThat(relatorio.getIndicePluviometrico()).isEqualTo("10mm");
        assertThat(relatorio.getOpcaoMaoDeObra()).isEqualTo("TERCEIRIZADA");
        assertThat(relatorio.getLinkPdf()).isEqualTo("http://pdf.link/1");
    }

    @Test
    void deveDefinirERecuperarValueObjects() {
        var relatorio = new Relatorio();

        var prazo = new Prazo();
        prazo.setContratual(365);
        relatorio.setPrazo(prazo);

        var jornada = new JornadaTrabalho();
        jornada.setInicioExpediente("08:00");
        relatorio.setJornadaTrabalho(jornada);

        var clima = new CondicaoClimatica();
        clima.setCondicao("Ensolarado");
        clima.setTemperatura(28.5);
        relatorio.setClimaManha(clima);

        assertThat(relatorio.getPrazo().getContratual()).isEqualTo(365);
        assertThat(relatorio.getJornadaTrabalho().getInicioExpediente()).isEqualTo("08:00");
        assertThat(relatorio.getClimaManha().getCondicao()).isEqualTo("Ensolarado");
    }

    @Test
    void deveAceitarItensNasColecoes() {
        var relatorio = new Relatorio();

        var maoDeObra = new ItemMaoDeObra();
        maoDeObra.setNome("João");
        relatorio.getMaoDeObra().add(maoDeObra);

        var equipamento = new ItemEquipamento();
        equipamento.setDescricao("Betoneira");
        relatorio.getEquipamentos().add(equipamento);

        var atividade = new ItemAtividade();
        atividade.setDescricao("Fundação");
        relatorio.getAtividades().add(atividade);

        assertThat(relatorio.getMaoDeObra()).hasSize(1);
        assertThat(relatorio.getEquipamentos()).hasSize(1);
        assertThat(relatorio.getAtividades()).hasSize(1);
    }

    @Test
    void deveAssociarEntidadesRelacionadas() {
        var relatorio = new Relatorio();

        var obra = new Obra();
        obra.setId(10L);
        obra.setNome("Obra Teste");
        relatorio.setObra(obra);

        var usuario = new Usuario();
        usuario.setId(20L);
        usuario.setNome("Admin");
        relatorio.setCriadoPor(usuario);

        assertThat(relatorio.getObra().getId()).isEqualTo(10L);
        assertThat(relatorio.getObra().getNome()).isEqualTo("Obra Teste");
        assertThat(relatorio.getCriadoPor().getId()).isEqualTo(20L);
    }
}
