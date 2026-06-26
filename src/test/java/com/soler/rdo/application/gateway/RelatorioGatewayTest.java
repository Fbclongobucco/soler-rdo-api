package com.soler.rdo.application.gateway;

import com.soler.rdo.application.dtos.relatorios.CriaRelatorioDto;
import com.soler.rdo.core.domain.entity.Obra;
import com.soler.rdo.core.domain.entity.Relatorio;
import com.soler.rdo.core.domain.entity.Usuario;
import com.soler.rdo.core.domain.enums.StatusRelatorio;
import com.soler.rdo.core.usecases.ObraUseCase;
import com.soler.rdo.core.usecases.RelatorioUseCase;
import com.soler.rdo.core.usecases.UsuarioUseCase;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDate;
import java.time.LocalDateTime;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class RelatorioGatewayTest {

    @Mock
    private RelatorioUseCase relatorioUseCase;

    @Mock
    private ObraUseCase obraUseCase;

    @Mock
    private UsuarioUseCase usuarioUseCase;

    @InjectMocks
    private RelatorioGateway gateway;

    @Test
    void criar_deveOrquestrarUseCasesERetornarDto() {
        var obra = new Obra();
        obra.setId(10L);

        var usuario = new Usuario();
        usuario.setId(20L);

        var dto = new CriaRelatorioDto(
                LocalDate.of(2026, 6, 25),
                LocalDate.of(2026, 6, 26),
                10L,
                20L
        );

        var relatorioCriado = new Relatorio();
        relatorioCriado.setId(1L);
        relatorioCriado.setData(LocalDate.of(2026, 6, 25));
        relatorioCriado.setDataFim(LocalDate.of(2026, 6, 26));
        relatorioCriado.setNumero(42);
        relatorioCriado.setStatus(StatusRelatorio.RASCUNHO);
        relatorioCriado.setObra(obra);
        relatorioCriado.setCriadoPor(usuario);
        relatorioCriado.setCriadoEm(LocalDateTime.of(2026, 6, 25, 10, 0));

        when(obraUseCase.buscarPorId(10L)).thenReturn(obra);
        when(usuarioUseCase.buscarPorId(20L)).thenReturn(usuario);
        when(relatorioUseCase.criar(any(Relatorio.class))).thenReturn(relatorioCriado);

        var resultado = gateway.criar(dto);

        assertThat(resultado.id()).isEqualTo(1L);
        assertThat(resultado.data()).isEqualTo(LocalDate.of(2026, 6, 25));
        assertThat(resultado.dataFim()).isEqualTo(LocalDate.of(2026, 6, 26));
        assertThat(resultado.numero()).isEqualTo(42);
        assertThat(resultado.status()).isEqualTo("RASCUNHO");
        assertThat(resultado.modeloRelatorio()).isNull();
        assertThat(resultado.obraId()).isEqualTo(10L);
        assertThat(resultado.criadoPorId()).isEqualTo(20L);
        assertThat(resultado.criadoEm()).isEqualTo(LocalDateTime.of(2026, 6, 25, 10, 0));
    }

    @Test
    void buscarPorId_deveRetornarDto() {
        var obra = new Obra();
        obra.setId(10L);

        var usuario = new Usuario();
        usuario.setId(20L);

        var relatorio = new Relatorio();
        relatorio.setId(1L);
        relatorio.setData(LocalDate.of(2026, 6, 25));
        relatorio.setDataFim(LocalDate.of(2026, 6, 26));
        relatorio.setNumero(42);
        relatorio.setStatus(StatusRelatorio.RASCUNHO);
        relatorio.setModeloRelatorio("MODELO_A");
        relatorio.setObra(obra);
        relatorio.setCriadoPor(usuario);
        relatorio.setCriadoEm(LocalDateTime.of(2026, 6, 25, 10, 0));

        when(relatorioUseCase.buscarPorId(1L)).thenReturn(relatorio);

        var resultado = gateway.buscarPorId(1L);

        assertThat(resultado.id()).isEqualTo(1L);
        assertThat(resultado.data()).isEqualTo(LocalDate.of(2026, 6, 25));
        assertThat(resultado.dataFim()).isEqualTo(LocalDate.of(2026, 6, 26));
        assertThat(resultado.numero()).isEqualTo(42);
        assertThat(resultado.status()).isEqualTo("RASCUNHO");
        assertThat(resultado.modeloRelatorio()).isEqualTo("MODELO_A");
        assertThat(resultado.obraId()).isEqualTo(10L);
        assertThat(resultado.criadoPorId()).isEqualTo(20L);
        assertThat(resultado.criadoEm()).isEqualTo(LocalDateTime.of(2026, 6, 25, 10, 0));
    }

    @Test
    void deletar_deveChamarUseCase() {
        var relatorio = new Relatorio();
        relatorio.setId(1L);

        when(relatorioUseCase.buscarPorId(1L)).thenReturn(relatorio);

        gateway.deletar(1L);

        verify(relatorioUseCase).buscarPorId(1L);
        verify(relatorioUseCase).deletarPorId(1L);
    }
}
