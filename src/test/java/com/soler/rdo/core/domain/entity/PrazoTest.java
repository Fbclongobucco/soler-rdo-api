package com.soler.rdo.core.domain.entity;

import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

class PrazoTest {

    @Test
    void deveCriarPrazoComValoresPadrao() {
        var prazo = new Prazo();

        assertThat(prazo.getContratual()).isNull();
        assertThat(prazo.getDecorrido()).isNull();
        assertThat(prazo.getRestante()).isNull();
    }

    @Test
    void deveDefinirERecuperarCampos() {
        var prazo = new Prazo();
        prazo.setContratual(365);
        prazo.setDecorrido(100);
        prazo.setRestante(265);

        assertThat(prazo.getContratual()).isEqualTo(365);
        assertThat(prazo.getDecorrido()).isEqualTo(100);
        assertThat(prazo.getRestante()).isEqualTo(265);
    }
}
