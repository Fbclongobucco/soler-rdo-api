package com.soler.rdo.application.gateway;

import java.time.LocalDate;
import java.util.List;

import com.soler.rdo.application.dtos.relatorios.*;
import com.soler.rdo.core.domain.entity.*;
import com.soler.rdo.core.domain.enums.StatusRelatorio;
import com.soler.rdo.core.exception.DadosInvalidosException;
import com.soler.rdo.core.usecases.ObraUseCase;
import com.soler.rdo.core.usecases.RelatorioUseCase;
import com.soler.rdo.core.usecases.UsuarioUseCase;

public class RelatorioGateway {
    private final RelatorioUseCase relatorioUseCase;
    private final ObraUseCase obraUseCase;
    private final UsuarioUseCase usuarioUseCase;

    public RelatorioGateway(RelatorioUseCase relatorioUseCase, ObraUseCase obraUseCase, UsuarioUseCase usuarioUseCase) {
        this.relatorioUseCase = relatorioUseCase;
        this.obraUseCase = obraUseCase;
        this.usuarioUseCase = usuarioUseCase;
    }

    public RelatorioRespostaDto criar(CriaRelatorioDto dto) {
        validarCriacao(dto);
        var obra = obraUseCase.buscarPorId(dto.obraId());
        var criadoPor = usuarioUseCase.buscarPorId(dto.criadoPorId());

        var relatorio = new Relatorio();
        relatorio.setData(dto.data());
        relatorio.setDataFim(dto.dataFim());
        relatorio.setObra(obra);
        relatorio.setCriadoPor(criadoPor);
        relatorio.setStatus(StatusRelatorio.RASCUNHO);

        aplicarDadosComuns(relatorio, dto);

        var criado = relatorioUseCase.criar(relatorio);
        return toRespostaDto(criado);
    }

    public RelatorioRespostaDto atualizar(AtualizaRelatorioDto dto) {
        if (dto.id() == null) {
            throw new DadosInvalidosException("id", "obrigatório para atualização");
        }
        var existente = relatorioUseCase.buscarPorId(dto.id());

        existente.setData(dto.data());
        existente.setDataFim(dto.dataFim());
        existente.setModeloRelatorio(dto.modeloRelatorio());

        if (dto.status() != null) {
            existente.setStatus(StatusRelatorio.valueOf(dto.status()));
        }
        if (dto.obraId() != null) {
            var obra = obraUseCase.buscarPorId(dto.obraId());
            existente.setObra(obra);
        }

        aplicarDadosComuns(existente, dto);

        var atualizado = relatorioUseCase.atualizar(existente);
        return toRespostaDto(atualizado);
    }

    public void deletar(Long id) {
        if (id == null) {
            throw new DadosInvalidosException("id", "obrigatório");
        }
        relatorioUseCase.buscarPorId(id);
        relatorioUseCase.deletarPorId(id);
    }

    public RelatorioRespostaDto buscarPorId(Long id) {
        if (id == null) {
            throw new DadosInvalidosException("id", "obrigatório");
        }
        return toRespostaDto(relatorioUseCase.buscarPorId(id));
    }

    public List<RelatorioRespostaDto> listarPorObra(Long obraId) {
        if (obraId == null) {
            throw new DadosInvalidosException("obraId", "obrigatório");
        }
        obraUseCase.buscarPorId(obraId);
        return relatorioUseCase.listarPorObraId(obraId).stream()
                .map(this::toRespostaDto)
                .toList();
    }

    public List<RelatorioRespostaDto> listarPorObraEPeriodo(Long obraId, LocalDate inicio, LocalDate fim) {
        if (obraId == null) {
            throw new DadosInvalidosException("obraId", "obrigatório");
        }
        if (inicio == null || fim == null) {
            throw new DadosInvalidosException("período", "data inicial e final são obrigatórias");
        }
        if (inicio.isAfter(fim)) {
            throw new DadosInvalidosException("período", "data inicial não pode ser posterior à data final");
        }
        obraUseCase.buscarPorId(obraId);
        return relatorioUseCase.listarPorObraIdEPeriodo(obraId, inicio, fim).stream()
                .map(this::toRespostaDto)
                .toList();
    }

    public List<RelatorioRespostaDto> listarPorStatus(String status) {
        if (status == null || status.isBlank()) {
            throw new DadosInvalidosException("status", "obrigatório");
        }
        StatusRelatorio.valueOf(status);
        return relatorioUseCase.listarPorStatus(status).stream()
                .map(this::toRespostaDto)
                .toList();
    }

    private void validarCriacao(CriaRelatorioDto dto) {
        if (dto.obraId() == null) {
            throw new DadosInvalidosException("obraId", "obrigatório");
        }
        if (dto.criadoPorId() == null) {
            throw new DadosInvalidosException("criadoPorId", "obrigatório");
        }
    }

    private void aplicarDadosComuns(Relatorio relatorio, DadosRelatorio dto) {
        relatorio.setDiaSemana(dto.diaSemana());

        if (dto.jornadaInicioExpediente() != null || dto.jornadaFimExpediente() != null ||
                dto.jornadaInicioIntervalo() != null || dto.jornadaFimIntervalo() != null ||
                dto.jornadaHorasTrabalhadas() != null) {
            var jornada = new JornadaTrabalho();
            jornada.setInicioExpediente(dto.jornadaInicioExpediente());
            jornada.setFimExpediente(dto.jornadaFimExpediente());
            jornada.setInicioIntervalo(dto.jornadaInicioIntervalo());
            jornada.setFimIntervalo(dto.jornadaFimIntervalo());
            jornada.setHorasTrabalhadas(dto.jornadaHorasTrabalhadas());
            relatorio.setJornadaTrabalho(jornada);
        }

        if (dto.climaManhaCondicao() != null || dto.climaManhaTemperatura() != null ||
                dto.climaManhaPrecipitacao() != null) {
            var clima = new CondicaoClimatica();
            clima.setCondicao(dto.climaManhaCondicao());
            clima.setTemperatura(dto.climaManhaTemperatura());
            clima.setPrecipitacao(dto.climaManhaPrecipitacao());
            relatorio.setClimaManha(clima);
        }

        if (dto.climaTardeCondicao() != null || dto.climaTardeTemperatura() != null ||
                dto.climaTardePrecipitacao() != null) {
            var clima = new CondicaoClimatica();
            clima.setCondicao(dto.climaTardeCondicao());
            clima.setTemperatura(dto.climaTardeTemperatura());
            clima.setPrecipitacao(dto.climaTardePrecipitacao());
            relatorio.setClimaTarde(clima);
        }

        if (dto.climaNoiteCondicao() != null || dto.climaNoiteTemperatura() != null ||
                dto.climaNoitePrecipitacao() != null) {
            var clima = new CondicaoClimatica();
            clima.setCondicao(dto.climaNoiteCondicao());
            clima.setTemperatura(dto.climaNoiteTemperatura());
            clima.setPrecipitacao(dto.climaNoitePrecipitacao());
            relatorio.setClimaNoite(clima);
        }

        relatorio.setIndicePluviometrico(dto.indicePluviometrico());
        relatorio.setOpcaoMaoDeObra(dto.opcaoMaoDeObra());

        if (dto.maoDeObra() != null) {
            var itens = dto.maoDeObra().stream().map(item -> {
                var entity = new ItemMaoDeObra();
                entity.setFuncao(item.funcao());
                entity.setQuantidade(item.quantidade());
                return entity;
            }).toList();
            relatorio.setMaoDeObra(itens);
        }

        if (dto.equipamentos() != null) {
            var itens = dto.equipamentos().stream().map(item -> {
                var entity = new ItemEquipamento();
                entity.setDescricao(item.equipamento());
                entity.setQuantidade(item.quantidade());
                return entity;
            }).toList();
            relatorio.setEquipamentos(itens);
        }

        if (dto.atividades() != null) {
            var itens = dto.atividades().stream().map(item -> {
                var entity = new ItemAtividade();
                entity.setDescricao(item.atividade());
                entity.setItem(item.unidade());
                entity.setObservacoes(item.quantidade() != null ? item.quantidade().toString() : null);
                return entity;
            }).toList();
            relatorio.setAtividades(itens);
        }

        if (dto.ocorrencias() != null) {
            var itens = dto.ocorrencias().stream().map(item -> {
                var entity = new ItemOcorrencia();
                entity.setDescricao(item.descricao());
                entity.setTags(item.tipo());
                return entity;
            }).toList();
            relatorio.setOcorrencias(itens);
        }

        if (dto.materiaisRecebidos() != null) {
            var itens = dto.materiaisRecebidos().stream().map(item -> {
                var entity = new RegistroMaterial();
                entity.setDescricao(item.material());
                entity.setQuantidade(item.quantidade());
                return entity;
            }).toList();
            relatorio.setMateriaisRecebidos(itens);
        }

        if (dto.materiaisUtilizados() != null) {
            var itens = dto.materiaisUtilizados().stream().map(item -> {
                var entity = new RegistroMaterial();
                entity.setDescricao(item.material());
                entity.setQuantidade(item.quantidade());
                return entity;
            }).toList();
            relatorio.setMateriaisUtilizados(itens);
        }

        if (dto.comentarios() != null) {
            var itens = dto.comentarios().stream().map(item -> {
                var entity = new ItemComentario();
                entity.setDescricao(item.texto());
                return entity;
            }).toList();
            relatorio.setComentarios(itens);
        }
    }

    private RelatorioRespostaDto toRespostaDto(Relatorio relatorio) {
        return new RelatorioRespostaDto(
                relatorio.getId(),
                relatorio.getData(),
                relatorio.getDataFim(),
                relatorio.getNumero(),
                relatorio.getStatus() != null ? relatorio.getStatus().name() : null,
                relatorio.getModeloRelatorio(),
                relatorio.getObra() != null ? relatorio.getObra().getId() : null,
                relatorio.getCriadoPor() != null ? relatorio.getCriadoPor().getId() : null,
                relatorio.getCriadoEm(),
                relatorio.getDiaSemana(),
                relatorio.getJornadaTrabalho() != null ? relatorio.getJornadaTrabalho().getInicioExpediente() : null,
                relatorio.getJornadaTrabalho() != null ? relatorio.getJornadaTrabalho().getFimExpediente() : null,
                relatorio.getJornadaTrabalho() != null ? relatorio.getJornadaTrabalho().getInicioIntervalo() : null,
                relatorio.getJornadaTrabalho() != null ? relatorio.getJornadaTrabalho().getFimIntervalo() : null,
                relatorio.getJornadaTrabalho() != null ? relatorio.getJornadaTrabalho().getHorasTrabalhadas() : null,
                relatorio.getClimaManha() != null ? relatorio.getClimaManha().getCondicao() : null,
                relatorio.getClimaManha() != null ? relatorio.getClimaManha().getTemperatura() : null,
                relatorio.getClimaManha() != null ? relatorio.getClimaManha().getPrecipitacao() : null,
                relatorio.getClimaTarde() != null ? relatorio.getClimaTarde().getCondicao() : null,
                relatorio.getClimaTarde() != null ? relatorio.getClimaTarde().getTemperatura() : null,
                relatorio.getClimaTarde() != null ? relatorio.getClimaTarde().getPrecipitacao() : null,
                relatorio.getClimaNoite() != null ? relatorio.getClimaNoite().getCondicao() : null,
                relatorio.getClimaNoite() != null ? relatorio.getClimaNoite().getTemperatura() : null,
                relatorio.getClimaNoite() != null ? relatorio.getClimaNoite().getPrecipitacao() : null,
                relatorio.getIndicePluviometrico(),
                relatorio.getOpcaoMaoDeObra(),
                relatorio.getMaoDeObra() != null ? relatorio.getMaoDeObra().stream().map(i -> new ItemMaoDeObraDto(i.getFuncao(), i.getQuantidade())).toList() : List.of(),
                relatorio.getEquipamentos() != null ? relatorio.getEquipamentos().stream().map(i -> new ItemEquipamentoDto(i.getDescricao(), i.getQuantidade())).toList() : List.of(),
                relatorio.getAtividades() != null ? relatorio.getAtividades().stream().map(i -> {
                    Integer qtd = null;
                    if (i.getObservacoes() != null) {
                        try { qtd = Integer.parseInt(i.getObservacoes()); } catch (NumberFormatException ignored) {}
                    }
                    return new ItemAtividadeDto(i.getDescricao(), i.getItem(), qtd);
                }).toList() : List.of(),
                relatorio.getOcorrencias() != null ? relatorio.getOcorrencias().stream().map(i -> new ItemOcorrenciaDto(i.getDescricao(), i.getTags())).toList() : List.of(),
                relatorio.getMateriaisRecebidos() != null ? relatorio.getMateriaisRecebidos().stream().map(i -> new RegistroMaterialDto(i.getDescricao(), null, i.getQuantidade())).toList() : List.of(),
                relatorio.getMateriaisUtilizados() != null ? relatorio.getMateriaisUtilizados().stream().map(i -> new RegistroMaterialDto(i.getDescricao(), null, i.getQuantidade())).toList() : List.of(),
                relatorio.getComentarios() != null ? relatorio.getComentarios().stream().map(i -> new ItemComentarioDto(i.getDescricao())).toList() : List.of()
        );
    }
}
