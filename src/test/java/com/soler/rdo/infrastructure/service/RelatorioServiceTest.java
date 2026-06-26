package com.soler.rdo.infrastructure.service;

import com.soler.rdo.core.domain.entity.CondicaoClimatica;
import com.soler.rdo.core.domain.entity.ItemMaoDeObra;
import com.soler.rdo.core.domain.entity.JornadaTrabalho;
import com.soler.rdo.core.domain.entity.Obra;
import com.soler.rdo.core.domain.entity.Prazo;
import com.soler.rdo.core.domain.entity.Relatorio;
import com.soler.rdo.core.domain.entity.Usuario;
import com.soler.rdo.core.domain.enums.StatusRelatorio;
import com.soler.rdo.core.exception.EntidadeNaoEncontradaException;
import com.soler.rdo.infrastructure.entities_repository.ObraInfraEntity;
import com.soler.rdo.infrastructure.entities_repository.RelatorioInfraEntity;
import com.soler.rdo.infrastructure.entities_repository.RelatorioMaoDeObraEntity;
import com.soler.rdo.infrastructure.entities_repository.UsuarioInfraEntity;
import com.soler.rdo.infrastructure.mapper.RelatorioMapper;
import com.soler.rdo.infrastructure.repository.ObraRepository;
import com.soler.rdo.infrastructure.repository.RelatorioRepository;
import com.soler.rdo.infrastructure.repository.UsuarioRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.Captor;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class RelatorioServiceTest {

    @Mock
    private RelatorioRepository relatorioRepository;

    @Mock
    private ObraRepository obraRepository;

    @Mock
    private UsuarioRepository usuarioRepository;

    private RelatorioService relatorioService;

    @Captor
    private ArgumentCaptor<RelatorioInfraEntity> relatorioInfraCaptor;

    @BeforeEach
    void setUp() {
        relatorioService = new RelatorioService(relatorioRepository, obraRepository, usuarioRepository, new RelatorioMapper());
    }

    @Test
    void toDomain_deveReconstruirValueObjectsAPartirDeCamposPlanos() {
        var infra = new RelatorioInfraEntity();
        infra.setId(1L);
        infra.setPrazoContratual(365);
        infra.setPrazoDecorrido(100);
        infra.setPrazoRestante(265);
        infra.setJornadaInicioExpediente("08:00");
        infra.setJornadaFimExpediente("17:00");
        infra.setJornadaInicioIntervalo("12:00");
        infra.setJornadaFimIntervalo("13:00");
        infra.setJornadaHorasTrabalhadas("08:00");
        infra.setClimaManhaCondicao("Ensolarado");
        infra.setClimaManhaTemperatura(25.5);
        infra.setClimaManhaPrecipitacao("Nenhuma");
        infra.setClimaTardeCondicao("Nublado");
        infra.setClimaTardeTemperatura(22.0);
        infra.setClimaTardePrecipitacao("Fraca");
        infra.setClimaNoiteCondicao("Chuvoso");
        infra.setClimaNoiteTemperatura(18.0);
        infra.setClimaNoitePrecipitacao("Forte");
        infra.setIndicePluviometrico("10mm");
        infra.setOpcaoMaoDeObra("Propria");

        var obraInfra = new ObraInfraEntity();
        obraInfra.setId(10L);
        obraInfra.setNome("Obra Teste");
        infra.setObra(obraInfra);

        var usuarioInfra = new UsuarioInfraEntity();
        usuarioInfra.setId(20L);
        usuarioInfra.setNome("Joao Silva");
        infra.setCriadoPor(usuarioInfra);

        when(relatorioRepository.findById(1L)).thenReturn(Optional.of(infra));

        var result = relatorioService.buscarPorId(1L);

        assertThat(result.getPrazo().getContratual()).isEqualTo(365);
        assertThat(result.getPrazo().getDecorrido()).isEqualTo(100);
        assertThat(result.getPrazo().getRestante()).isEqualTo(265);
        assertThat(result.getJornadaTrabalho().getInicioExpediente()).isEqualTo("08:00");
        assertThat(result.getJornadaTrabalho().getFimExpediente()).isEqualTo("17:00");
        assertThat(result.getJornadaTrabalho().getInicioIntervalo()).isEqualTo("12:00");
        assertThat(result.getJornadaTrabalho().getFimIntervalo()).isEqualTo("13:00");
        assertThat(result.getJornadaTrabalho().getHorasTrabalhadas()).isEqualTo("08:00");
        assertThat(result.getClimaManha().getCondicao()).isEqualTo("Ensolarado");
        assertThat(result.getClimaManha().getTemperatura()).isEqualTo(25.5);
        assertThat(result.getClimaManha().getPrecipitacao()).isEqualTo("Nenhuma");
        assertThat(result.getClimaTarde().getCondicao()).isEqualTo("Nublado");
        assertThat(result.getClimaNoite().getCondicao()).isEqualTo("Chuvoso");
        assertThat(result.getIndicePluviometrico()).isEqualTo("10mm");
        assertThat(result.getOpcaoMaoDeObra()).isEqualTo("Propria");
        assertThat(result.getObra().getNome()).isEqualTo("Obra Teste");
        assertThat(result.getCriadoPor().getNome()).isEqualTo("Joao Silva");
    }

    @Test
    void toInfra_deveAchatarValueObjectsEmCamposPlanos() {
        var relatorio = criarRelatorioDomainBasico();

        var obraInfra = new ObraInfraEntity();
        obraInfra.setId(10L);
        when(obraRepository.findById(10L)).thenReturn(Optional.of(obraInfra));

        var usuarioInfra = new UsuarioInfraEntity();
        usuarioInfra.setId(20L);
        when(usuarioRepository.findById(20L)).thenReturn(Optional.of(usuarioInfra));

        when(relatorioRepository.save(any(RelatorioInfraEntity.class)))
                .thenAnswer(invocation -> invocation.getArgument(0));

        relatorioService.criar(relatorio);

        verify(relatorioRepository).save(relatorioInfraCaptor.capture());
        var saved = relatorioInfraCaptor.getValue();

        assertThat(saved.getPrazoContratual()).isEqualTo(365);
        assertThat(saved.getPrazoDecorrido()).isEqualTo(100);
        assertThat(saved.getPrazoRestante()).isEqualTo(265);
        assertThat(saved.getJornadaInicioExpediente()).isEqualTo("08:00");
        assertThat(saved.getJornadaFimExpediente()).isEqualTo("17:00");
        assertThat(saved.getClimaManhaCondicao()).isEqualTo("Ensolarado");
        assertThat(saved.getClimaManhaTemperatura()).isEqualTo(25.5);
        assertThat(saved.getStatus()).isEqualTo(StatusRelatorio.RASCUNHO);
        assertThat(saved.getObra().getId()).isEqualTo(10L);
        assertThat(saved.getCriadoPor().getId()).isEqualTo(20L);
    }

    @Test
    void criar_deveLancarExcecaoQuandoObraNaoExiste() {
        var relatorio = criarRelatorioDomainBasico();

        when(obraRepository.findById(10L)).thenReturn(Optional.empty());

        assertThatThrownBy(() -> relatorioService.criar(relatorio))
                .isInstanceOf(EntidadeNaoEncontradaException.class);
    }

    @Test
    void criar_deveLancarExcecaoQuandoUsuarioNaoExiste() {
        var relatorio = criarRelatorioDomainBasico();

        var obraInfra = new ObraInfraEntity();
        obraInfra.setId(10L);
        when(obraRepository.findById(10L)).thenReturn(Optional.of(obraInfra));

        when(usuarioRepository.findById(20L)).thenReturn(Optional.empty());

        assertThatThrownBy(() -> relatorioService.criar(relatorio))
                .isInstanceOf(EntidadeNaoEncontradaException.class);
    }

    @Test
    void atualizar_deveLimparERepopularColecoes() {
        var existingInfra = criarRelatorioInfraBasico();
        var oldItem = new RelatorioMaoDeObraEntity();
        oldItem.setTipo("old");
        existingInfra.getMaoDeObra().add(oldItem);

        when(relatorioRepository.findById(1L)).thenReturn(Optional.of(existingInfra));
        when(relatorioRepository.save(any(RelatorioInfraEntity.class)))
                .thenAnswer(invocation -> invocation.getArgument(0));

        var item1 = new ItemMaoDeObra();
        item1.setTipo("Pedreiro");
        item1.setDescricao("Mestre de obras");
        item1.setQuantidade(2);
        item1.setMatricula("M001");
        item1.setNome("Carlos");
        item1.setFuncao("Pedreiro");
        item1.setPresente(true);
        item1.setHoraInicio("07:00");
        item1.setHoraFim("17:00");
        item1.setAtivo(true);

        var item2 = new ItemMaoDeObra();
        item2.setTipo("Ajudante");
        item2.setDescricao("Ajudante geral");
        item2.setQuantidade(3);
        item2.setNome("Pedro");
        item2.setPresente(true);

        var domain = new Relatorio();
        domain.setId(1L);
        domain.setMaoDeObra(List.of(item1, item2));

        relatorioService.atualizar(domain);

        verify(relatorioRepository).save(relatorioInfraCaptor.capture());
        var saved = relatorioInfraCaptor.getValue();

        assertThat(saved.getMaoDeObra()).hasSize(2);
        assertThat(saved.getMaoDeObra().get(0).getTipo()).isEqualTo("Pedreiro");
        assertThat(saved.getMaoDeObra().get(0).getDescricao()).isEqualTo("Mestre de obras");
        assertThat(saved.getMaoDeObra().get(1).getTipo()).isEqualTo("Ajudante");
    }

    @Test
    void deletarPorId_deveLancarExcecaoQuandoNaoEncontrado() {
        when(relatorioRepository.findById(999L)).thenReturn(Optional.empty());

        assertThatThrownBy(() -> relatorioService.deletarPorId(999L))
                .isInstanceOf(EntidadeNaoEncontradaException.class);
    }

    @Test
    void buscarPorId_deveRetornarRelatorioCompleto() {
        var infra = criarRelatorioInfraBasico();

        var maoDeObraEntity = new RelatorioMaoDeObraEntity();
        maoDeObraEntity.setTipo("Pedreiro");
        maoDeObraEntity.setDescricao("Mestre de obras");
        maoDeObraEntity.setQuantidade(2);
        maoDeObraEntity.setMatricula("M001");
        maoDeObraEntity.setNome("Carlos");
        maoDeObraEntity.setFuncao("Pedreiro");
        maoDeObraEntity.setPresente(true);
        maoDeObraEntity.setHoraInicio("07:00");
        maoDeObraEntity.setHoraFim("17:00");
        maoDeObraEntity.setHorasIntervalo("01:00");
        maoDeObraEntity.setHorasTrabalhadas("09:00");
        maoDeObraEntity.setAtivo(true);
        maoDeObraEntity.setCategoria("Horista");
        infra.getMaoDeObra().add(maoDeObraEntity);

        when(relatorioRepository.findById(1L)).thenReturn(Optional.of(infra));

        var result = relatorioService.buscarPorId(1L);

        assertThat(result.getId()).isEqualTo(1L);
        assertThat(result.getPrazo().getContratual()).isEqualTo(365);
        assertThat(result.getObra().getNome()).isEqualTo("Obra Teste");
        assertThat(result.getMaoDeObra()).hasSize(1);

        var maoDeObra = result.getMaoDeObra().get(0);
        assertThat(maoDeObra.getTipo()).isEqualTo("Pedreiro");
        assertThat(maoDeObra.getDescricao()).isEqualTo("Mestre de obras");
        assertThat(maoDeObra.getQuantidade()).isEqualTo(2);
        assertThat(maoDeObra.getMatricula()).isEqualTo("M001");
        assertThat(maoDeObra.getNome()).isEqualTo("Carlos");
        assertThat(maoDeObra.getFuncao()).isEqualTo("Pedreiro");
        assertThat(maoDeObra.getPresente()).isTrue();
        assertThat(maoDeObra.getHoraInicio()).isEqualTo("07:00");
        assertThat(maoDeObra.getHoraFim()).isEqualTo("17:00");
        assertThat(maoDeObra.getHorasIntervalo()).isEqualTo("01:00");
        assertThat(maoDeObra.getHorasTrabalhadas()).isEqualTo("09:00");
        assertThat(maoDeObra.getAtivo()).isTrue();
        assertThat(maoDeObra.getCategoria()).isEqualTo("Horista");
    }

    @Test
    void listarPorObraId_deveRetornarListaVaziaQuandoNaoHaRelatorios() {
        when(relatorioRepository.findByObraId(10L)).thenReturn(List.of());

        var result = relatorioService.listarPorObraId(10L);

        assertThat(result).isEmpty();
    }

    private Relatorio criarRelatorioDomainBasico() {
        var relatorio = new Relatorio();
        relatorio.setData(LocalDate.of(2025, 1, 15));
        relatorio.setDiaSemana("Quarta-feira");
        relatorio.setNumero(1);
        relatorio.setModeloRelatorio("Modelo A");

        var prazo = new Prazo();
        prazo.setContratual(365);
        prazo.setDecorrido(100);
        prazo.setRestante(265);
        relatorio.setPrazo(prazo);

        var jornada = new JornadaTrabalho();
        jornada.setInicioExpediente("08:00");
        jornada.setFimExpediente("17:00");
        jornada.setInicioIntervalo("12:00");
        jornada.setFimIntervalo("13:00");
        jornada.setHorasTrabalhadas("08:00");
        relatorio.setJornadaTrabalho(jornada);

        var climaManha = new CondicaoClimatica();
        climaManha.setCondicao("Ensolarado");
        climaManha.setTemperatura(25.5);
        climaManha.setPrecipitacao("Nenhuma");
        relatorio.setClimaManha(climaManha);

        var climaTarde = new CondicaoClimatica();
        climaTarde.setCondicao("Nublado");
        relatorio.setClimaTarde(climaTarde);

        var climaNoite = new CondicaoClimatica();
        climaNoite.setCondicao("Chuvoso");
        relatorio.setClimaNoite(climaNoite);

        relatorio.setIndicePluviometrico("10mm");
        relatorio.setOpcaoMaoDeObra("Propria");

        var obra = new Obra();
        obra.setId(10L);
        relatorio.setObra(obra);

        var usuario = new Usuario();
        usuario.setId(20L);
        relatorio.setCriadoPor(usuario);

        return relatorio;
    }

    private RelatorioInfraEntity criarRelatorioInfraBasico() {
        var infra = new RelatorioInfraEntity();
        infra.setId(1L);
        infra.setData(LocalDate.of(2025, 1, 15));
        infra.setDiaSemana("Quarta-feira");
        infra.setNumero(1);
        infra.setStatus(StatusRelatorio.RASCUNHO);
        infra.setModeloRelatorio("Modelo A");
        infra.setPrazoContratual(365);
        infra.setPrazoDecorrido(100);
        infra.setPrazoRestante(265);
        infra.setIndicePluviometrico("10mm");
        infra.setOpcaoMaoDeObra("Propria");

        var obraInfra = new ObraInfraEntity();
        obraInfra.setId(10L);
        obraInfra.setNome("Obra Teste");
        infra.setObra(obraInfra);

        var usuarioInfra = new UsuarioInfraEntity();
        usuarioInfra.setId(20L);
        usuarioInfra.setNome("Joao Silva");
        infra.setCriadoPor(usuarioInfra);

        return infra;
    }
}
