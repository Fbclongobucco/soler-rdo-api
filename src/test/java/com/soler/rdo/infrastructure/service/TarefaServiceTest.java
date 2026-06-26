package com.soler.rdo.infrastructure.service;

import com.soler.rdo.core.domain.entity.ControleProducao;
import com.soler.rdo.core.domain.entity.Etapa;
import com.soler.rdo.core.domain.entity.Tarefa;
import com.soler.rdo.core.domain.enums.StatusTarefa;
import com.soler.rdo.core.exception.EntidadeNaoEncontradaException;
import com.soler.rdo.infrastructure.entities_repository.EtapaInfraEntity;
import com.soler.rdo.infrastructure.entities_repository.TarefaInfraEntity;
import com.soler.rdo.infrastructure.mapper.TarefaMapper;
import com.soler.rdo.infrastructure.repository.EtapaRepository;
import com.soler.rdo.infrastructure.repository.TarefaRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.Captor;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class TarefaServiceTest {

    @Mock
    private TarefaRepository tarefaRepository;

    @Mock
    private EtapaRepository etapaRepository;

    private TarefaService tarefaService;

    @Captor
    private ArgumentCaptor<TarefaInfraEntity> tarefaInfraCaptor;

    @BeforeEach
    void setUp() {
        tarefaService = new TarefaService(tarefaRepository, etapaRepository, new TarefaMapper());
    }

    @Test
    void toDomain_deveReconstruirControleProducao() {
        var infra = new TarefaInfraEntity();
        infra.setId(1L);
        infra.setNome("Tarefa A");
        infra.setControleAtivo(true);
        infra.setControleUnidade("m2");
        infra.setControleQuantidade(new BigDecimal("100"));
        infra.setControleRealizado(new BigDecimal("50"));
        infra.setControleRealizadoAnterior(new BigDecimal("30"));
        infra.setControleAcumulado(new BigDecimal("80"));

        when(tarefaRepository.findById(1L)).thenReturn(Optional.of(infra));

        var result = tarefaService.buscarPorId(1L);

        assertThat(result.getId()).isEqualTo(1L);
        assertThat(result.getNome()).isEqualTo("Tarefa A");
        var controle = result.getControleProducao();
        assertThat(controle.getAtivo()).isTrue();
        assertThat(controle.getUnidade()).isEqualTo("m2");
        assertThat(controle.getQuantidade()).isEqualByComparingTo(new BigDecimal("100"));
        assertThat(controle.getRealizado()).isEqualByComparingTo(new BigDecimal("50"));
        assertThat(controle.getRealizadoAnterior()).isEqualByComparingTo(new BigDecimal("30"));
        assertThat(controle.getAcumulado()).isEqualByComparingTo(new BigDecimal("80"));
    }

    @Test
    void toInfra_deveAchatarControleProducao() {
        var tarefa = new Tarefa();
        tarefa.setNome("Tarefa B");

        var controle = new ControleProducao();
        controle.setAtivo(true);
        controle.setUnidade("m3");
        controle.setQuantidade(new BigDecimal("200"));
        controle.setRealizado(new BigDecimal("75"));
        controle.setRealizadoAnterior(new BigDecimal("50"));
        controle.setAcumulado(new BigDecimal("125"));
        tarefa.setControleProducao(controle);

        var etapa = new Etapa();
        etapa.setId(5L);
        tarefa.setEtapa(etapa);

        var etapaInfra = new EtapaInfraEntity();
        etapaInfra.setId(5L);
        when(etapaRepository.findById(5L)).thenReturn(Optional.of(etapaInfra));

        when(tarefaRepository.save(any(TarefaInfraEntity.class)))
                .thenAnswer(invocation -> invocation.getArgument(0));

        tarefaService.criar(tarefa);

        verify(tarefaRepository).save(tarefaInfraCaptor.capture());
        var saved = tarefaInfraCaptor.getValue();

        assertThat(saved.getControleAtivo()).isTrue();
        assertThat(saved.getControleUnidade()).isEqualTo("m3");
        assertThat(saved.getControleQuantidade()).isEqualByComparingTo(new BigDecimal("200"));
        assertThat(saved.getControleRealizado()).isEqualByComparingTo(new BigDecimal("75"));
        assertThat(saved.getControleRealizadoAnterior()).isEqualByComparingTo(new BigDecimal("50"));
        assertThat(saved.getControleAcumulado()).isEqualByComparingTo(new BigDecimal("125"));
        assertThat(saved.getStatus()).isEqualTo(StatusTarefa.PENDENTE);
    }

    @Test
    void criar_deveLancarExcecaoQuandoEtapaNaoExiste() {
        var tarefa = new Tarefa();
        tarefa.setNome("Tarefa C");
        var etapa = new Etapa();
        etapa.setId(99L);
        tarefa.setEtapa(etapa);

        when(etapaRepository.findById(99L)).thenReturn(Optional.empty());

        assertThatThrownBy(() -> tarefaService.criar(tarefa))
                .isInstanceOf(EntidadeNaoEncontradaException.class);
    }
}
