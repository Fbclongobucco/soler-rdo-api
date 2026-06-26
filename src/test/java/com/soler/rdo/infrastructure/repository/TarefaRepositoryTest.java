package com.soler.rdo.infrastructure.repository;

import com.soler.rdo.core.domain.enums.StatusTarefa;
import com.soler.rdo.infrastructure.entities_repository.EmpresaInfraEntity;
import com.soler.rdo.infrastructure.entities_repository.EtapaInfraEntity;
import com.soler.rdo.infrastructure.entities_repository.ObraInfraEntity;
import com.soler.rdo.infrastructure.entities_repository.TarefaInfraEntity;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.jdbc.AutoConfigureTestDatabase;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;

import java.math.BigDecimal;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
@AutoConfigureTestDatabase(replace = AutoConfigureTestDatabase.Replace.NONE)
class TarefaRepositoryTest {

    @Autowired
    private TarefaRepository tarefaRepository;

    @Autowired
    private EtapaRepository etapaRepository;

    @Autowired
    private ObraRepository obraRepository;

    @Autowired
    private EmpresaRepository empresaRepository;

    private EtapaInfraEntity etapa;

    @BeforeEach
    void setUp() {
        EmpresaInfraEntity empresa = new EmpresaInfraEntity();
        empresa.setNome("Construtora Delta");
        empresa.setCnpj("22.222.222/0001-22");
        empresa.setEmail("delta@test.com");
        empresa.setAtivo(true);
        empresa = empresaRepository.save(empresa);

        ObraInfraEntity obra = new ObraInfraEntity();
        obra.setNome("Obra Fundação");
        obra.setEmpresa(empresa);
        obra = obraRepository.save(obra);

        etapa = new EtapaInfraEntity();
        etapa.setNome("Etapa 1 - Escavação");
        etapa.setObra(obra);
        etapa = etapaRepository.save(etapa);
    }

    @Test
    void deveBuscarPorEtapaId() {
        TarefaInfraEntity t1 = new TarefaInfraEntity();
        t1.setNome("Escavar vala");
        t1.setQtdEstimada(new BigDecimal("100.00"));
        t1.setUnidade("m³");
        t1.setStatus(StatusTarefa.PENDENTE);
        t1.setEtapa(etapa);
        tarefaRepository.save(t1);

        TarefaInfraEntity t2 = new TarefaInfraEntity();
        t2.setNome("Remover entulho");
        t2.setQtdEstimada(new BigDecimal("50.00"));
        t2.setUnidade("m³");
        t2.setStatus(StatusTarefa.EM_ANDAMENTO);
        t2.setEtapa(etapa);
        tarefaRepository.save(t2);

        var resultados = tarefaRepository.findByEtapaId(etapa.getId());

        assertThat(resultados).hasSize(2);
    }
}
