package com.soler.rdo.infrastructure.repository;

import com.soler.rdo.core.domain.enums.PapelUsuario;
import com.soler.rdo.core.domain.enums.StatusRelatorio;
import com.soler.rdo.infrastructure.entities_repository.EmpresaInfraEntity;
import com.soler.rdo.infrastructure.entities_repository.ObraInfraEntity;
import com.soler.rdo.infrastructure.entities_repository.RelatorioInfraEntity;
import com.soler.rdo.infrastructure.entities_repository.UsuarioInfraEntity;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.jdbc.AutoConfigureTestDatabase;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;

import java.time.LocalDate;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
@AutoConfigureTestDatabase(replace = AutoConfigureTestDatabase.Replace.NONE)
class RelatorioRepositoryTest {

    @Autowired
    private RelatorioRepository relatorioRepository;

    @Autowired
    private EmpresaRepository empresaRepository;

    @Autowired
    private ObraRepository obraRepository;

    @Autowired
    private UsuarioRepository usuarioRepository;

    private EmpresaInfraEntity empresa;
    private ObraInfraEntity obra;

    @BeforeEach
    void setUp() {
        empresa = new EmpresaInfraEntity();
        empresa.setNome("Construtora ABC");
        empresa.setCnpj("00.000.000/0001-00");
        empresa.setEmail("abc@test.com");
        empresa.setAtivo(true);
        empresa = empresaRepository.save(empresa);

        obra = new ObraInfraEntity();
        obra.setNome("Obra Teste");
        obra.setEmpresa(empresa);
        obra = obraRepository.save(obra);
    }

    @Test
    void deveBuscarPorObraId() {
        RelatorioInfraEntity r1 = new RelatorioInfraEntity();
        r1.setNumero(1);
        r1.setObra(obra);
        relatorioRepository.save(r1);

        RelatorioInfraEntity r2 = new RelatorioInfraEntity();
        r2.setNumero(2);
        r2.setObra(obra);
        relatorioRepository.save(r2);

        var resultados = relatorioRepository.findByObraId(obra.getId());

        assertThat(resultados).hasSize(2);
    }

    @Test
    void deveBuscarPorObraIdEDataBetween() {
        RelatorioInfraEntity r1 = new RelatorioInfraEntity();
        r1.setNumero(1);
        r1.setData(LocalDate.of(2026, 1, 1));
        r1.setObra(obra);
        relatorioRepository.save(r1);

        RelatorioInfraEntity r2 = new RelatorioInfraEntity();
        r2.setNumero(2);
        r2.setData(LocalDate.of(2026, 6, 15));
        r2.setObra(obra);
        relatorioRepository.save(r2);

        RelatorioInfraEntity r3 = new RelatorioInfraEntity();
        r3.setNumero(3);
        r3.setData(LocalDate.of(2026, 12, 31));
        r3.setObra(obra);
        relatorioRepository.save(r3);

        var resultados = relatorioRepository.findByObraIdAndDataBetween(
                obra.getId(),
                LocalDate.of(2026, 3, 1),
                LocalDate.of(2026, 9, 1)
        );

        assertThat(resultados).hasSize(1);
        assertThat(resultados.getFirst().getData()).isEqualTo(LocalDate.of(2026, 6, 15));
    }

    @Test
    void deveBuscarPorObraIdENumero() {
        RelatorioInfraEntity r = new RelatorioInfraEntity();
        r.setNumero(5);
        r.setObra(obra);
        relatorioRepository.save(r);

        Optional<RelatorioInfraEntity> resultado = relatorioRepository.findByObraIdAndNumero(obra.getId(), 5);

        assertThat(resultado).isPresent();
        assertThat(resultado.get().getNumero()).isEqualTo(5);
    }

    @Test
    void deveBuscarPorStatus() {
        RelatorioInfraEntity r1 = new RelatorioInfraEntity();
        r1.setNumero(1);
        r1.setStatus(StatusRelatorio.RASCUNHO);
        r1.setObra(obra);
        relatorioRepository.save(r1);

        RelatorioInfraEntity r2 = new RelatorioInfraEntity();
        r2.setNumero(2);
        r2.setStatus(StatusRelatorio.RASCUNHO);
        r2.setObra(obra);
        relatorioRepository.save(r2);

        RelatorioInfraEntity r3 = new RelatorioInfraEntity();
        r3.setNumero(3);
        r3.setStatus(StatusRelatorio.APROVADO);
        r3.setObra(obra);
        relatorioRepository.save(r3);

        var resultados = relatorioRepository.findByStatus(StatusRelatorio.RASCUNHO);

        assertThat(resultados).hasSize(2);
        assertThat(resultados).allMatch(r -> r.getStatus() == StatusRelatorio.RASCUNHO);
    }

    @Test
    void deveBuscarPorCriadoPorId() {
        UsuarioInfraEntity usuario = new UsuarioInfraEntity();
        usuario.setNome("João Teste");
        usuario.setEmail("joao@test.com");
        usuario.setSenha("senha123");
        usuario.setPapel(PapelUsuario.ADMIN);
        usuario.setAtivo(true);
        usuario.setEmpresa(empresa);
        usuario = usuarioRepository.save(usuario);

        RelatorioInfraEntity r1 = new RelatorioInfraEntity();
        r1.setNumero(1);
        r1.setObra(obra);
        r1.setCriadoPor(usuario);
        relatorioRepository.save(r1);

        RelatorioInfraEntity r2 = new RelatorioInfraEntity();
        r2.setNumero(2);
        r2.setObra(obra);
        r2.setCriadoPor(usuario);
        relatorioRepository.save(r2);

        var resultados = relatorioRepository.findByCriadoPorId(usuario.getId());

        assertThat(resultados).hasSize(2);
    }
}
