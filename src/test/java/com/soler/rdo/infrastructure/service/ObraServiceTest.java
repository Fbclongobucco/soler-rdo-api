package com.soler.rdo.infrastructure.service;

import com.soler.rdo.core.domain.entity.Empresa;
import com.soler.rdo.core.domain.entity.Obra;
import com.soler.rdo.core.domain.entity.Prazo;
import com.soler.rdo.core.domain.enums.StatusObra;
import com.soler.rdo.core.exception.EntidadeNaoEncontradaException;
import com.soler.rdo.infrastructure.entities_repository.EmpresaInfraEntity;
import com.soler.rdo.infrastructure.entities_repository.ObraInfraEntity;
import com.soler.rdo.infrastructure.mapper.ObraMapper;
import com.soler.rdo.infrastructure.repository.EmpresaRepository;
import com.soler.rdo.infrastructure.repository.ObraRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.Captor;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class ObraServiceTest {

    @Mock
    private ObraRepository obraRepository;

    @Mock
    private EmpresaRepository empresaRepository;

    private ObraService obraService;

    @Captor
    private ArgumentCaptor<ObraInfraEntity> obraInfraCaptor;

    @BeforeEach
    void setUp() {
        obraService = new ObraService(obraRepository, empresaRepository, new ObraMapper());
    }

    @Test
    void toDomain_deveReconstruirPrazo() {
        var infra = new ObraInfraEntity();
        infra.setId(1L);
        infra.setNome("Obra X");
        infra.setPrazoContratual(365);
        infra.setPrazoDecorrido(100);
        infra.setPrazoRestante(265);

        when(obraRepository.findById(1L)).thenReturn(Optional.of(infra));

        var result = obraService.buscarPorId(1L);

        assertThat(result.getId()).isEqualTo(1L);
        assertThat(result.getNome()).isEqualTo("Obra X");
        assertThat(result.getPrazo().getContratual()).isEqualTo(365);
        assertThat(result.getPrazo().getDecorrido()).isEqualTo(100);
        assertThat(result.getPrazo().getRestante()).isEqualTo(265);
    }

    @Test
    void toInfra_deveAchatarPrazo() {
        var obra = new Obra();
        obra.setNome("Obra Y");
        obra.setDescricao("Descricao da obra");

        var prazo = new Prazo();
        prazo.setContratual(730);
        prazo.setDecorrido(200);
        prazo.setRestante(530);
        obra.setPrazo(prazo);

        var empresa = new Empresa();
        empresa.setId(3L);
        obra.setEmpresa(empresa);

        var empresaInfra = new EmpresaInfraEntity();
        empresaInfra.setId(3L);
        when(empresaRepository.findById(3L)).thenReturn(Optional.of(empresaInfra));

        when(obraRepository.save(any(ObraInfraEntity.class)))
                .thenAnswer(invocation -> invocation.getArgument(0));

        obraService.criar(obra);

        verify(obraRepository).save(obraInfraCaptor.capture());
        var saved = obraInfraCaptor.getValue();

        assertThat(saved.getNome()).isEqualTo("Obra Y");
        assertThat(saved.getPrazoContratual()).isEqualTo(730);
        assertThat(saved.getPrazoDecorrido()).isEqualTo(200);
        assertThat(saved.getPrazoRestante()).isEqualTo(530);
        assertThat(saved.getStatus()).isEqualTo(StatusObra.NAO_INICIADA);
        assertThat(saved.getEmpresa().getId()).isEqualTo(3L);
    }

    @Test
    void criar_deveLancarExcecaoQuandoEmpresaNaoExiste() {
        var obra = new Obra();
        obra.setNome("Obra Z");
        var empresa = new Empresa();
        empresa.setId(99L);
        obra.setEmpresa(empresa);

        when(empresaRepository.findById(99L)).thenReturn(Optional.empty());

        assertThatThrownBy(() -> obraService.criar(obra))
                .isInstanceOf(EntidadeNaoEncontradaException.class);
    }
}
