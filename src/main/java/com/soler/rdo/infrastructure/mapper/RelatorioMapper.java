package com.soler.rdo.infrastructure.mapper;

import com.soler.rdo.core.domain.entity.CondicaoClimatica;
import com.soler.rdo.core.domain.entity.ControleProducao;
import com.soler.rdo.core.domain.entity.ItemAnexo;
import com.soler.rdo.core.domain.entity.ItemAtividade;
import com.soler.rdo.core.domain.entity.ItemComentario;
import com.soler.rdo.core.domain.entity.ItemEquipamento;
import com.soler.rdo.core.domain.entity.ItemFoto;
import com.soler.rdo.core.domain.entity.ItemMaoDeObra;
import com.soler.rdo.core.domain.entity.ItemOcorrencia;
import com.soler.rdo.core.domain.entity.ItemVideo;
import com.soler.rdo.core.domain.entity.JornadaTrabalho;
import com.soler.rdo.core.domain.entity.Obra;
import com.soler.rdo.core.domain.entity.Prazo;
import com.soler.rdo.core.domain.entity.RegistroMaterial;
import com.soler.rdo.core.domain.entity.RegistroTempo;
import com.soler.rdo.core.domain.entity.Relatorio;
import com.soler.rdo.core.domain.entity.Usuario;
import com.soler.rdo.infrastructure.entities_repository.ObraInfraEntity;
import com.soler.rdo.infrastructure.entities_repository.RelatorioAnexoEntity;
import com.soler.rdo.infrastructure.entities_repository.RelatorioAtividadeEntity;
import com.soler.rdo.infrastructure.entities_repository.RelatorioComentarioEntity;
import com.soler.rdo.infrastructure.entities_repository.RelatorioEquipamentoEntity;
import com.soler.rdo.infrastructure.entities_repository.RelatorioFotoEntity;
import com.soler.rdo.infrastructure.entities_repository.RelatorioInfraEntity;
import com.soler.rdo.infrastructure.entities_repository.RelatorioMaoDeObraEntity;
import com.soler.rdo.infrastructure.entities_repository.RelatorioMaterialRecebidoEntity;
import com.soler.rdo.infrastructure.entities_repository.RelatorioMaterialUtilizadoEntity;
import com.soler.rdo.infrastructure.entities_repository.RelatorioOcorrenciaEntity;
import com.soler.rdo.infrastructure.entities_repository.RelatorioVideoEntity;
import com.soler.rdo.infrastructure.entities_repository.UsuarioInfraEntity;
import org.springframework.stereotype.Component;

@Component
public class RelatorioMapper {

    public Relatorio toDomain(RelatorioInfraEntity infra) {
        var relatorio = new Relatorio();
        relatorio.setId(infra.getId());
        relatorio.setData(infra.getData());
        relatorio.setDataFim(infra.getDataFim());
        relatorio.setDiaSemana(infra.getDiaSemana());
        relatorio.setNumero(infra.getNumero());
        relatorio.setStatus(infra.getStatus());
        relatorio.setModeloRelatorio(infra.getModeloRelatorio());

        var prazo = new Prazo();
        prazo.setContratual(infra.getPrazoContratual());
        prazo.setDecorrido(infra.getPrazoDecorrido());
        prazo.setRestante(infra.getPrazoRestante());
        relatorio.setPrazo(prazo);

        var jornada = new JornadaTrabalho();
        jornada.setInicioExpediente(infra.getJornadaInicioExpediente());
        jornada.setFimExpediente(infra.getJornadaFimExpediente());
        jornada.setInicioIntervalo(infra.getJornadaInicioIntervalo());
        jornada.setFimIntervalo(infra.getJornadaFimIntervalo());
        jornada.setHorasTrabalhadas(infra.getJornadaHorasTrabalhadas());
        relatorio.setJornadaTrabalho(jornada);

        var climaManha = new CondicaoClimatica();
        climaManha.setCondicao(infra.getClimaManhaCondicao());
        climaManha.setTemperatura(infra.getClimaManhaTemperatura());
        climaManha.setPrecipitacao(infra.getClimaManhaPrecipitacao());
        relatorio.setClimaManha(climaManha);

        var climaTarde = new CondicaoClimatica();
        climaTarde.setCondicao(infra.getClimaTardeCondicao());
        climaTarde.setTemperatura(infra.getClimaTardeTemperatura());
        climaTarde.setPrecipitacao(infra.getClimaTardePrecipitacao());
        relatorio.setClimaTarde(climaTarde);

        var climaNoite = new CondicaoClimatica();
        climaNoite.setCondicao(infra.getClimaNoiteCondicao());
        climaNoite.setTemperatura(infra.getClimaNoiteTemperatura());
        climaNoite.setPrecipitacao(infra.getClimaNoitePrecipitacao());
        relatorio.setClimaNoite(climaNoite);

        relatorio.setIndicePluviometrico(infra.getIndicePluviometrico());
        relatorio.setOpcaoMaoDeObra(infra.getOpcaoMaoDeObra());

        relatorio.setMaoDeObra(infra.getMaoDeObra().stream().map(e -> {
            var item = new ItemMaoDeObra();
            item.setTipo(e.getTipo());
            item.setDescricao(e.getDescricao());
            item.setQuantidade(e.getQuantidade());
            item.setMatricula(e.getMatricula());
            item.setNome(e.getNome());
            item.setFuncao(e.getFuncao());
            item.setPresente(e.getPresente());
            item.setHoraInicio(e.getHoraInicio());
            item.setHoraFim(e.getHoraFim());
            item.setHorasIntervalo(e.getHorasIntervalo());
            item.setHorasTrabalhadas(e.getHorasTrabalhadas());
            item.setAtivo(e.getAtivo());
            item.setCategoria(e.getCategoria());
            return item;
        }).toList());

        relatorio.setEquipamentos(infra.getEquipamentos().stream().map(e -> {
            var item = new ItemEquipamento();
            item.setDescricao(e.getDescricao());
            item.setQuantidade(e.getQuantidade());
            item.setHorasUtilizadas(e.getHorasUtilizadas());
            return item;
        }).toList());

        relatorio.setAtividades(infra.getAtividades().stream().map(e -> {
            var item = new ItemAtividade();
            item.setExibirDetalhes(e.getExibirDetalhes());
            item.setCronograma(e.getCronograma());
            item.setTarefaId(e.getTarefaId());
            item.setItem(e.getItem());
            item.setDescricao(e.getDescricao());
            item.setObservacoes(e.getObservacoes());
            item.setPorcentagem(e.getPorcentagem());
            item.setPorcentagemAnterior(e.getPorcentagemAnterior());

            var cp = new ControleProducao();
            cp.setAtivo(e.getControleAtivo());
            cp.setUnidade(e.getControleUnidade());
            cp.setQuantidade(e.getControleQuantidade());
            cp.setRealizado(e.getControleRealizado());
            cp.setRealizadoAnterior(e.getControleRealizadoAnterior());
            cp.setAcumulado(e.getControleAcumulado());
            item.setControleProducao(cp);

            item.setStatus(e.getStatus());
            item.setItemEtapa(e.getItemEtapa());
            item.setDescricaoEtapa(e.getDescricaoEtapa());

            var rt = new RegistroTempo();
            rt.setDescricao(e.getTempoDescricao());
            rt.setInicio(e.getTempoInicio());
            rt.setFim(e.getTempoFim());
            rt.setTotal(e.getTempoTotal());
            rt.setSegundos(e.getTempoSegundos());
            item.setRegistroTempo(rt);

            return item;
        }).toList());

        relatorio.setOcorrencias(infra.getOcorrencias().stream().map(e -> {
            var item = new ItemOcorrencia();
            item.setDescricao(e.getDescricao());
            item.setExibirDetalhes(e.getExibirDetalhes());

            var rt = new RegistroTempo();
            rt.setDescricao(e.getTempoDescricao());
            rt.setInicio(e.getTempoInicio());
            rt.setFim(e.getTempoFim());
            rt.setTotal(e.getTempoTotal());
            rt.setSegundos(e.getTempoSegundos());
            item.setRegistroTempo(rt);

            item.setTarefaId(e.getTarefaId());
            item.setDescricaoTarefa(e.getDescricaoTarefa());
            item.setTags(e.getTags());
            return item;
        }).toList());

        relatorio.setMateriaisRecebidos(infra.getMateriaisRecebidos().stream().map(e -> {
            var item = new RegistroMaterial();
            item.setDescricao(e.getDescricao());
            item.setQuantidade(e.getQuantidade());
            return item;
        }).toList());

        relatorio.setMateriaisUtilizados(infra.getMateriaisUtilizados().stream().map(e -> {
            var item = new RegistroMaterial();
            item.setDescricao(e.getDescricao());
            item.setQuantidade(e.getQuantidade());
            return item;
        }).toList());

        relatorio.setComentarios(infra.getComentarios().stream().map(e -> {
            var item = new ItemComentario();
            item.setDescricao(e.getDescricao());
            item.setCriadoEm(e.getCriadoEm());
            item.setNomeAutor(e.getNomeAutor());
            item.setPerfilClienteAutor(e.getPerfilClienteAutor());
            item.setAutorId(e.getAutorId());
            return item;
        }).toList());

        relatorio.setFotos(infra.getFotos().stream().map(e -> {
            var item = new ItemFoto();
            item.setNomeArquivo(e.getNomeArquivo());
            item.setTamanho(e.getTamanho());
            item.setDescricao(e.getDescricao());
            item.setTarefaId(e.getTarefaId());
            item.setOcorrenciaId(e.getOcorrenciaId());
            item.setTimestamp(e.getTimestamp());
            item.setUrl(e.getUrl());
            item.setUrlMiniatura(e.getUrlMiniatura());
            return item;
        }).toList());

        relatorio.setVideos(infra.getVideos().stream().map(e -> {
            var item = new ItemVideo();
            item.setNomeArquivo(e.getNomeArquivo());
            item.setNomeArquivoMiniatura(e.getNomeArquivoMiniatura());
            item.setExtensaoArquivo(e.getExtensaoArquivo());
            item.setDuracao(e.getDuracao());
            item.setTamanho(e.getTamanho());
            item.setDescricao(e.getDescricao());
            item.setOrigemApp(e.getOrigemApp());
            item.setTimestamp(e.getTimestamp());
            item.setUrl(e.getUrl());
            item.setUrlMiniatura(e.getUrlMiniatura());
            return item;
        }).toList());

        relatorio.setAnexos(infra.getAnexos().stream().map(e -> {
            var item = new ItemAnexo();
            item.setNomeArquivo(e.getNomeArquivo());
            item.setDescricao(e.getDescricao());
            item.setExtensaoArquivo(e.getExtensaoArquivo());
            item.setTamanho(e.getTamanho());
            item.setTimestamp(e.getTimestamp());
            item.setUrl(e.getUrl());
            return item;
        }).toList());

        relatorio.setLinkPdf(infra.getLinkPdf());
        relatorio.setRevisadoEm(infra.getRevisadoEm());
        relatorio.setAprovadoEm(infra.getAprovadoEm());
        relatorio.setCriadoEm(infra.getCriadoEm());
        relatorio.setAtualizadoEm(infra.getAtualizadoEm());
        if (infra.getObra() != null) {
            var obra = new Obra();
            obra.setId(infra.getObra().getId());
            obra.setNome(infra.getObra().getNome());
            relatorio.setObra(obra);
        }
        if (infra.getCriadoPor() != null) {
            var usuario = new Usuario();
            usuario.setId(infra.getCriadoPor().getId());
            usuario.setNome(infra.getCriadoPor().getNome());
            relatorio.setCriadoPor(usuario);
        }
        if (infra.getRevisadoPor() != null) {
            var usuario = new Usuario();
            usuario.setId(infra.getRevisadoPor().getId());
            usuario.setNome(infra.getRevisadoPor().getNome());
            relatorio.setRevisadoPor(usuario);
        }
        if (infra.getAprovadoPor() != null) {
            var usuario = new Usuario();
            usuario.setId(infra.getAprovadoPor().getId());
            usuario.setNome(infra.getAprovadoPor().getNome());
            relatorio.setAprovadoPor(usuario);
        }
        return relatorio;
    }

    public RelatorioInfraEntity toInfra(Relatorio relatorio) {
        var infra = new RelatorioInfraEntity();
        infra.setId(relatorio.getId());
        infra.setData(relatorio.getData());
        infra.setDataFim(relatorio.getDataFim());
        infra.setDiaSemana(relatorio.getDiaSemana());
        infra.setNumero(relatorio.getNumero());
        infra.setStatus(relatorio.getStatus());
        infra.setModeloRelatorio(relatorio.getModeloRelatorio());

        if (relatorio.getPrazo() != null) {
            infra.setPrazoContratual(relatorio.getPrazo().getContratual());
            infra.setPrazoDecorrido(relatorio.getPrazo().getDecorrido());
            infra.setPrazoRestante(relatorio.getPrazo().getRestante());
        }
        if (relatorio.getJornadaTrabalho() != null) {
            infra.setJornadaInicioExpediente(relatorio.getJornadaTrabalho().getInicioExpediente());
            infra.setJornadaFimExpediente(relatorio.getJornadaTrabalho().getFimExpediente());
            infra.setJornadaInicioIntervalo(relatorio.getJornadaTrabalho().getInicioIntervalo());
            infra.setJornadaFimIntervalo(relatorio.getJornadaTrabalho().getFimIntervalo());
            infra.setJornadaHorasTrabalhadas(relatorio.getJornadaTrabalho().getHorasTrabalhadas());
        }
        if (relatorio.getClimaManha() != null) {
            infra.setClimaManhaCondicao(relatorio.getClimaManha().getCondicao());
            infra.setClimaManhaTemperatura(relatorio.getClimaManha().getTemperatura());
            infra.setClimaManhaPrecipitacao(relatorio.getClimaManha().getPrecipitacao());
        }
        if (relatorio.getClimaTarde() != null) {
            infra.setClimaTardeCondicao(relatorio.getClimaTarde().getCondicao());
            infra.setClimaTardeTemperatura(relatorio.getClimaTarde().getTemperatura());
            infra.setClimaTardePrecipitacao(relatorio.getClimaTarde().getPrecipitacao());
        }
        if (relatorio.getClimaNoite() != null) {
            infra.setClimaNoiteCondicao(relatorio.getClimaNoite().getCondicao());
            infra.setClimaNoiteTemperatura(relatorio.getClimaNoite().getTemperatura());
            infra.setClimaNoitePrecipitacao(relatorio.getClimaNoite().getPrecipitacao());
        }

        infra.setIndicePluviometrico(relatorio.getIndicePluviometrico());
        infra.setOpcaoMaoDeObra(relatorio.getOpcaoMaoDeObra());

        relatorio.getMaoDeObra().forEach(item -> {
            var entity = new RelatorioMaoDeObraEntity();
            entity.setRelatorio(infra);
            entity.setTipo(item.getTipo());
            entity.setDescricao(item.getDescricao());
            entity.setQuantidade(item.getQuantidade());
            entity.setMatricula(item.getMatricula());
            entity.setNome(item.getNome());
            entity.setFuncao(item.getFuncao());
            entity.setPresente(item.getPresente());
            entity.setHoraInicio(item.getHoraInicio());
            entity.setHoraFim(item.getHoraFim());
            entity.setHorasIntervalo(item.getHorasIntervalo());
            entity.setHorasTrabalhadas(item.getHorasTrabalhadas());
            entity.setAtivo(item.getAtivo());
            entity.setCategoria(item.getCategoria());
            infra.getMaoDeObra().add(entity);
        });

        relatorio.getEquipamentos().forEach(item -> {
            var entity = new RelatorioEquipamentoEntity();
            entity.setRelatorio(infra);
            entity.setDescricao(item.getDescricao());
            entity.setQuantidade(item.getQuantidade());
            entity.setHorasUtilizadas(item.getHorasUtilizadas());
            infra.getEquipamentos().add(entity);
        });

        relatorio.getAtividades().forEach(item -> {
            var entity = new RelatorioAtividadeEntity();
            entity.setRelatorio(infra);
            entity.setExibirDetalhes(item.getExibirDetalhes());
            entity.setCronograma(item.getCronograma());
            entity.setTarefaId(item.getTarefaId());
            entity.setItem(item.getItem());
            entity.setDescricao(item.getDescricao());
            entity.setObservacoes(item.getObservacoes());
            entity.setPorcentagem(item.getPorcentagem());
            entity.setPorcentagemAnterior(item.getPorcentagemAnterior());
            if (item.getControleProducao() != null) {
                entity.setControleAtivo(item.getControleProducao().getAtivo());
                entity.setControleUnidade(item.getControleProducao().getUnidade());
                entity.setControleQuantidade(item.getControleProducao().getQuantidade());
                entity.setControleRealizado(item.getControleProducao().getRealizado());
                entity.setControleRealizadoAnterior(item.getControleProducao().getRealizadoAnterior());
                entity.setControleAcumulado(item.getControleProducao().getAcumulado());
            }
            entity.setStatus(item.getStatus());
            entity.setItemEtapa(item.getItemEtapa());
            entity.setDescricaoEtapa(item.getDescricaoEtapa());
            if (item.getRegistroTempo() != null) {
                entity.setTempoDescricao(item.getRegistroTempo().getDescricao());
                entity.setTempoInicio(item.getRegistroTempo().getInicio());
                entity.setTempoFim(item.getRegistroTempo().getFim());
                entity.setTempoTotal(item.getRegistroTempo().getTotal());
                entity.setTempoSegundos(item.getRegistroTempo().getSegundos());
            }
            infra.getAtividades().add(entity);
        });

        relatorio.getOcorrencias().forEach(item -> {
            var entity = new RelatorioOcorrenciaEntity();
            entity.setRelatorio(infra);
            entity.setDescricao(item.getDescricao());
            entity.setExibirDetalhes(item.getExibirDetalhes());
            if (item.getRegistroTempo() != null) {
                entity.setTempoDescricao(item.getRegistroTempo().getDescricao());
                entity.setTempoInicio(item.getRegistroTempo().getInicio());
                entity.setTempoFim(item.getRegistroTempo().getFim());
                entity.setTempoTotal(item.getRegistroTempo().getTotal());
                entity.setTempoSegundos(item.getRegistroTempo().getSegundos());
            }
            entity.setTarefaId(item.getTarefaId());
            entity.setDescricaoTarefa(item.getDescricaoTarefa());
            entity.setTags(item.getTags());
            infra.getOcorrencias().add(entity);
        });

        relatorio.getMateriaisRecebidos().forEach(item -> {
            var entity = new RelatorioMaterialRecebidoEntity();
            entity.setRelatorio(infra);
            entity.setDescricao(item.getDescricao());
            entity.setQuantidade(item.getQuantidade());
            infra.getMateriaisRecebidos().add(entity);
        });

        relatorio.getMateriaisUtilizados().forEach(item -> {
            var entity = new RelatorioMaterialUtilizadoEntity();
            entity.setRelatorio(infra);
            entity.setDescricao(item.getDescricao());
            entity.setQuantidade(item.getQuantidade());
            infra.getMateriaisUtilizados().add(entity);
        });

        relatorio.getComentarios().forEach(item -> {
            var entity = new RelatorioComentarioEntity();
            entity.setRelatorio(infra);
            entity.setDescricao(item.getDescricao());
            entity.setCriadoEm(item.getCriadoEm());
            entity.setNomeAutor(item.getNomeAutor());
            entity.setPerfilClienteAutor(item.getPerfilClienteAutor());
            entity.setAutorId(item.getAutorId());
            infra.getComentarios().add(entity);
        });

        relatorio.getFotos().forEach(item -> {
            var entity = new RelatorioFotoEntity();
            entity.setRelatorio(infra);
            entity.setNomeArquivo(item.getNomeArquivo());
            entity.setTamanho(item.getTamanho());
            entity.setDescricao(item.getDescricao());
            entity.setTarefaId(item.getTarefaId());
            entity.setOcorrenciaId(item.getOcorrenciaId());
            entity.setTimestamp(item.getTimestamp());
            entity.setUrl(item.getUrl());
            entity.setUrlMiniatura(item.getUrlMiniatura());
            infra.getFotos().add(entity);
        });

        relatorio.getVideos().forEach(item -> {
            var entity = new RelatorioVideoEntity();
            entity.setRelatorio(infra);
            entity.setNomeArquivo(item.getNomeArquivo());
            entity.setNomeArquivoMiniatura(item.getNomeArquivoMiniatura());
            entity.setExtensaoArquivo(item.getExtensaoArquivo());
            entity.setDuracao(item.getDuracao());
            entity.setTamanho(item.getTamanho());
            entity.setDescricao(item.getDescricao());
            entity.setOrigemApp(item.getOrigemApp());
            entity.setTimestamp(item.getTimestamp());
            entity.setUrl(item.getUrl());
            entity.setUrlMiniatura(item.getUrlMiniatura());
            infra.getVideos().add(entity);
        });

        relatorio.getAnexos().forEach(item -> {
            var entity = new RelatorioAnexoEntity();
            entity.setRelatorio(infra);
            entity.setNomeArquivo(item.getNomeArquivo());
            entity.setDescricao(item.getDescricao());
            entity.setExtensaoArquivo(item.getExtensaoArquivo());
            entity.setTamanho(item.getTamanho());
            entity.setTimestamp(item.getTimestamp());
            entity.setUrl(item.getUrl());
            infra.getAnexos().add(entity);
        });

        infra.setLinkPdf(relatorio.getLinkPdf());
        infra.setRevisadoEm(relatorio.getRevisadoEm());
        infra.setAprovadoEm(relatorio.getAprovadoEm());
        infra.setCriadoEm(relatorio.getCriadoEm());
        infra.setAtualizadoEm(relatorio.getAtualizadoEm());
        if (relatorio.getObra() != null) {
            var obraInfra = new ObraInfraEntity();
            obraInfra.setId(relatorio.getObra().getId());
            infra.setObra(obraInfra);
        }
        if (relatorio.getCriadoPor() != null) {
            var usuarioInfra = new UsuarioInfraEntity();
            usuarioInfra.setId(relatorio.getCriadoPor().getId());
            infra.setCriadoPor(usuarioInfra);
        }
        if (relatorio.getRevisadoPor() != null) {
            var usuarioInfra = new UsuarioInfraEntity();
            usuarioInfra.setId(relatorio.getRevisadoPor().getId());
            infra.setRevisadoPor(usuarioInfra);
        }
        if (relatorio.getAprovadoPor() != null) {
            var usuarioInfra = new UsuarioInfraEntity();
            usuarioInfra.setId(relatorio.getAprovadoPor().getId());
            infra.setAprovadoPor(usuarioInfra);
        }
        return infra;
    }

    public void mergeIntoInfra(Relatorio relatorio, RelatorioInfraEntity infra) {
        infra.setData(relatorio.getData());
        infra.setDataFim(relatorio.getDataFim());
        infra.setDiaSemana(relatorio.getDiaSemana());
        infra.setNumero(relatorio.getNumero());
        infra.setStatus(relatorio.getStatus());
        infra.setModeloRelatorio(relatorio.getModeloRelatorio());

        if (relatorio.getPrazo() != null) {
            infra.setPrazoContratual(relatorio.getPrazo().getContratual());
            infra.setPrazoDecorrido(relatorio.getPrazo().getDecorrido());
            infra.setPrazoRestante(relatorio.getPrazo().getRestante());
        }
        if (relatorio.getJornadaTrabalho() != null) {
            infra.setJornadaInicioExpediente(relatorio.getJornadaTrabalho().getInicioExpediente());
            infra.setJornadaFimExpediente(relatorio.getJornadaTrabalho().getFimExpediente());
            infra.setJornadaInicioIntervalo(relatorio.getJornadaTrabalho().getInicioIntervalo());
            infra.setJornadaFimIntervalo(relatorio.getJornadaTrabalho().getFimIntervalo());
            infra.setJornadaHorasTrabalhadas(relatorio.getJornadaTrabalho().getHorasTrabalhadas());
        }
        if (relatorio.getClimaManha() != null) {
            infra.setClimaManhaCondicao(relatorio.getClimaManha().getCondicao());
            infra.setClimaManhaTemperatura(relatorio.getClimaManha().getTemperatura());
            infra.setClimaManhaPrecipitacao(relatorio.getClimaManha().getPrecipitacao());
        }
        if (relatorio.getClimaTarde() != null) {
            infra.setClimaTardeCondicao(relatorio.getClimaTarde().getCondicao());
            infra.setClimaTardeTemperatura(relatorio.getClimaTarde().getTemperatura());
            infra.setClimaTardePrecipitacao(relatorio.getClimaTarde().getPrecipitacao());
        }
        if (relatorio.getClimaNoite() != null) {
            infra.setClimaNoiteCondicao(relatorio.getClimaNoite().getCondicao());
            infra.setClimaNoiteTemperatura(relatorio.getClimaNoite().getTemperatura());
            infra.setClimaNoitePrecipitacao(relatorio.getClimaNoite().getPrecipitacao());
        }

        infra.setIndicePluviometrico(relatorio.getIndicePluviometrico());
        infra.setOpcaoMaoDeObra(relatorio.getOpcaoMaoDeObra());

        infra.getMaoDeObra().clear();
        relatorio.getMaoDeObra().forEach(item -> {
            var entity = new RelatorioMaoDeObraEntity();
            entity.setRelatorio(infra);
            entity.setTipo(item.getTipo());
            entity.setDescricao(item.getDescricao());
            entity.setQuantidade(item.getQuantidade());
            entity.setMatricula(item.getMatricula());
            entity.setNome(item.getNome());
            entity.setFuncao(item.getFuncao());
            entity.setPresente(item.getPresente());
            entity.setHoraInicio(item.getHoraInicio());
            entity.setHoraFim(item.getHoraFim());
            entity.setHorasIntervalo(item.getHorasIntervalo());
            entity.setHorasTrabalhadas(item.getHorasTrabalhadas());
            entity.setAtivo(item.getAtivo());
            entity.setCategoria(item.getCategoria());
            infra.getMaoDeObra().add(entity);
        });

        infra.getEquipamentos().clear();
        relatorio.getEquipamentos().forEach(item -> {
            var entity = new RelatorioEquipamentoEntity();
            entity.setRelatorio(infra);
            entity.setDescricao(item.getDescricao());
            entity.setQuantidade(item.getQuantidade());
            entity.setHorasUtilizadas(item.getHorasUtilizadas());
            infra.getEquipamentos().add(entity);
        });

        infra.getAtividades().clear();
        relatorio.getAtividades().forEach(item -> {
            var entity = new RelatorioAtividadeEntity();
            entity.setRelatorio(infra);
            entity.setExibirDetalhes(item.getExibirDetalhes());
            entity.setCronograma(item.getCronograma());
            entity.setTarefaId(item.getTarefaId());
            entity.setItem(item.getItem());
            entity.setDescricao(item.getDescricao());
            entity.setObservacoes(item.getObservacoes());
            entity.setPorcentagem(item.getPorcentagem());
            entity.setPorcentagemAnterior(item.getPorcentagemAnterior());
            if (item.getControleProducao() != null) {
                entity.setControleAtivo(item.getControleProducao().getAtivo());
                entity.setControleUnidade(item.getControleProducao().getUnidade());
                entity.setControleQuantidade(item.getControleProducao().getQuantidade());
                entity.setControleRealizado(item.getControleProducao().getRealizado());
                entity.setControleRealizadoAnterior(item.getControleProducao().getRealizadoAnterior());
                entity.setControleAcumulado(item.getControleProducao().getAcumulado());
            }
            entity.setStatus(item.getStatus());
            entity.setItemEtapa(item.getItemEtapa());
            entity.setDescricaoEtapa(item.getDescricaoEtapa());
            if (item.getRegistroTempo() != null) {
                entity.setTempoDescricao(item.getRegistroTempo().getDescricao());
                entity.setTempoInicio(item.getRegistroTempo().getInicio());
                entity.setTempoFim(item.getRegistroTempo().getFim());
                entity.setTempoTotal(item.getRegistroTempo().getTotal());
                entity.setTempoSegundos(item.getRegistroTempo().getSegundos());
            }
            infra.getAtividades().add(entity);
        });

        infra.getOcorrencias().clear();
        relatorio.getOcorrencias().forEach(item -> {
            var entity = new RelatorioOcorrenciaEntity();
            entity.setRelatorio(infra);
            entity.setDescricao(item.getDescricao());
            entity.setExibirDetalhes(item.getExibirDetalhes());
            if (item.getRegistroTempo() != null) {
                entity.setTempoDescricao(item.getRegistroTempo().getDescricao());
                entity.setTempoInicio(item.getRegistroTempo().getInicio());
                entity.setTempoFim(item.getRegistroTempo().getFim());
                entity.setTempoTotal(item.getRegistroTempo().getTotal());
                entity.setTempoSegundos(item.getRegistroTempo().getSegundos());
            }
            entity.setTarefaId(item.getTarefaId());
            entity.setDescricaoTarefa(item.getDescricaoTarefa());
            entity.setTags(item.getTags());
            infra.getOcorrencias().add(entity);
        });

        infra.getMateriaisRecebidos().clear();
        relatorio.getMateriaisRecebidos().forEach(item -> {
            var entity = new RelatorioMaterialRecebidoEntity();
            entity.setRelatorio(infra);
            entity.setDescricao(item.getDescricao());
            entity.setQuantidade(item.getQuantidade());
            infra.getMateriaisRecebidos().add(entity);
        });

        infra.getMateriaisUtilizados().clear();
        relatorio.getMateriaisUtilizados().forEach(item -> {
            var entity = new RelatorioMaterialUtilizadoEntity();
            entity.setRelatorio(infra);
            entity.setDescricao(item.getDescricao());
            entity.setQuantidade(item.getQuantidade());
            infra.getMateriaisUtilizados().add(entity);
        });

        infra.getComentarios().clear();
        relatorio.getComentarios().forEach(item -> {
            var entity = new RelatorioComentarioEntity();
            entity.setRelatorio(infra);
            entity.setDescricao(item.getDescricao());
            entity.setCriadoEm(item.getCriadoEm());
            entity.setNomeAutor(item.getNomeAutor());
            entity.setPerfilClienteAutor(item.getPerfilClienteAutor());
            entity.setAutorId(item.getAutorId());
            infra.getComentarios().add(entity);
        });

        infra.getFotos().clear();
        relatorio.getFotos().forEach(item -> {
            var entity = new RelatorioFotoEntity();
            entity.setRelatorio(infra);
            entity.setNomeArquivo(item.getNomeArquivo());
            entity.setTamanho(item.getTamanho());
            entity.setDescricao(item.getDescricao());
            entity.setTarefaId(item.getTarefaId());
            entity.setOcorrenciaId(item.getOcorrenciaId());
            entity.setTimestamp(item.getTimestamp());
            entity.setUrl(item.getUrl());
            entity.setUrlMiniatura(item.getUrlMiniatura());
            infra.getFotos().add(entity);
        });

        infra.getVideos().clear();
        relatorio.getVideos().forEach(item -> {
            var entity = new RelatorioVideoEntity();
            entity.setRelatorio(infra);
            entity.setNomeArquivo(item.getNomeArquivo());
            entity.setNomeArquivoMiniatura(item.getNomeArquivoMiniatura());
            entity.setExtensaoArquivo(item.getExtensaoArquivo());
            entity.setDuracao(item.getDuracao());
            entity.setTamanho(item.getTamanho());
            entity.setDescricao(item.getDescricao());
            entity.setOrigemApp(item.getOrigemApp());
            entity.setTimestamp(item.getTimestamp());
            entity.setUrl(item.getUrl());
            entity.setUrlMiniatura(item.getUrlMiniatura());
            infra.getVideos().add(entity);
        });

        infra.getAnexos().clear();
        relatorio.getAnexos().forEach(item -> {
            var entity = new RelatorioAnexoEntity();
            entity.setRelatorio(infra);
            entity.setNomeArquivo(item.getNomeArquivo());
            entity.setDescricao(item.getDescricao());
            entity.setExtensaoArquivo(item.getExtensaoArquivo());
            entity.setTamanho(item.getTamanho());
            entity.setTimestamp(item.getTimestamp());
            entity.setUrl(item.getUrl());
            infra.getAnexos().add(entity);
        });

        infra.setLinkPdf(relatorio.getLinkPdf());
        infra.setRevisadoEm(relatorio.getRevisadoEm());
        infra.setAprovadoEm(relatorio.getAprovadoEm());
        infra.setAtualizadoEm(java.time.LocalDateTime.now());
        if (relatorio.getObra() != null) {
            var obraInfra = new ObraInfraEntity();
            obraInfra.setId(relatorio.getObra().getId());
            infra.setObra(obraInfra);
        }
        if (relatorio.getCriadoPor() != null) {
            var usuarioInfra = new UsuarioInfraEntity();
            usuarioInfra.setId(relatorio.getCriadoPor().getId());
            infra.setCriadoPor(usuarioInfra);
        }
        if (relatorio.getRevisadoPor() != null) {
            var usuarioInfra = new UsuarioInfraEntity();
            usuarioInfra.setId(relatorio.getRevisadoPor().getId());
            infra.setRevisadoPor(usuarioInfra);
        }
        if (relatorio.getAprovadoPor() != null) {
            var usuarioInfra = new UsuarioInfraEntity();
            usuarioInfra.setId(relatorio.getAprovadoPor().getId());
            infra.setAprovadoPor(usuarioInfra);
        }
    }
}
