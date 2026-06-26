package com.soler.rdo.infrastructure.repository;

import com.soler.rdo.core.domain.enums.StatusObra;
import com.soler.rdo.infrastructure.entities_repository.EmpresaInfraEntity;
import com.soler.rdo.infrastructure.entities_repository.ObraInfraEntity;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.jdbc.AutoConfigureTestDatabase;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
@AutoConfigureTestDatabase(replace = AutoConfigureTestDatabase.Replace.NONE)
class ObraRepositoryTest {

    @Autowired
    private ObraRepository obraRepository;

    @Autowired
    private EmpresaRepository empresaRepository;

    private EmpresaInfraEntity empresa;

    @BeforeEach
    void setUp() {
        empresa = new EmpresaInfraEntity();
        empresa.setNome("Construtora XYZ");
        empresa.setCnpj("11.111.111/0001-11");
        empresa.setEmail("xyz@test.com");
        empresa.setAtivo(true);
        empresa = empresaRepository.save(empresa);
    }

    @Test
    void deveBuscarPorEmpresaId() {
        ObraInfraEntity o1 = new ObraInfraEntity();
        o1.setNome("Obra Alpha");
        o1.setEmpresa(empresa);
        obraRepository.save(o1);

        ObraInfraEntity o2 = new ObraInfraEntity();
        o2.setNome("Obra Beta");
        o2.setEmpresa(empresa);
        obraRepository.save(o2);

        var resultados = obraRepository.findByEmpresaId(empresa.getId());

        assertThat(resultados).hasSize(2);
    }

    @Test
    void deveBuscarPorStatus() {
        ObraInfraEntity o1 = new ObraInfraEntity();
        o1.setNome("Obra Em Andamento");
        o1.setStatus(StatusObra.EM_ANDAMENTO);
        o1.setEmpresa(empresa);
        obraRepository.save(o1);

        ObraInfraEntity o2 = new ObraInfraEntity();
        o2.setNome("Obra Concluída");
        o2.setStatus(StatusObra.CONCLUIDA);
        o2.setEmpresa(empresa);
        obraRepository.save(o2);

        var resultados = obraRepository.findByStatus(StatusObra.EM_ANDAMENTO);

        assertThat(resultados).hasSize(1);
        assertThat(resultados.getFirst().getStatus()).isEqualTo(StatusObra.EM_ANDAMENTO);
        assertThat(resultados.getFirst().getNome()).isEqualTo("Obra Em Andamento");
    }
}
