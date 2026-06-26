package com.soler.rdo.core.domain.entity;

import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.assertj.core.api.Assertions.assertThat;

class ControleProducaoTest {

    @Test
    void deveInicializarAtivoComoFalse() {
        var controle = new ControleProducao();

        assertThat(controle.getAtivo()).isFalse();
    }

    @Test
    void deveDefinirERecuperarTodosOsCampos() {
        var controle = new ControleProducao();
        controle.setAtivo(true);
        controle.setUnidade("m2");
        controle.setQuantidade(new BigDecimal("100.00"));
        controle.setRealizado(new BigDecimal("50.00"));
        controle.setRealizadoAnterior(new BigDecimal("30.00"));
        controle.setAcumulado(new BigDecimal("80.00"));

        assertThat(controle.getAtivo()).isTrue();
        assertThat(controle.getUnidade()).isEqualTo("m2");
        assertThat(controle.getQuantidade()).isEqualByComparingTo("100.00");
        assertThat(controle.getRealizado()).isEqualByComparingTo("50.00");
        assertThat(controle.getRealizadoAnterior()).isEqualByComparingTo("30.00");
        assertThat(controle.getAcumulado()).isEqualByComparingTo("80.00");
    }
}
