package com.soler.rdo.infrastructure.mapper;

import com.soler.rdo.core.domain.entity.ControleProducao;
import com.soler.rdo.core.domain.entity.Etapa;
import com.soler.rdo.core.domain.entity.Tarefa;
import com.soler.rdo.infrastructure.entities_repository.EtapaInfraEntity;
import com.soler.rdo.infrastructure.entities_repository.TarefaInfraEntity;
import org.springframework.stereotype.Component;

@Component
public class TarefaMapper {

    public Tarefa toDomain(TarefaInfraEntity infra) {
        var tarefa = new Tarefa();
        tarefa.setId(infra.getId());
        tarefa.setNome(infra.getNome());
        tarefa.setCodigoItem(infra.getCodigoItem());
        tarefa.setPosicao(infra.getPosicao());
        tarefa.setDescricao(infra.getDescricao());
        tarefa.setUnidade(infra.getUnidade());
        tarefa.setQtdEstimada(infra.getQtdEstimada());
        tarefa.setStatus(infra.getStatus());
        tarefa.setPorcentagem(infra.getPorcentagem());
        var controle = new ControleProducao();
        controle.setAtivo(infra.getControleAtivo());
        controle.setUnidade(infra.getControleUnidade());
        controle.setQuantidade(infra.getControleQuantidade());
        controle.setRealizado(infra.getControleRealizado());
        controle.setRealizadoAnterior(infra.getControleRealizadoAnterior());
        controle.setAcumulado(infra.getControleAcumulado());
        tarefa.setControleProducao(controle);
        tarefa.setTotalFotos(infra.getTotalFotos());
        tarefa.setTotalHoras(infra.getTotalHoras());
        tarefa.setCriadoEm(infra.getCriadoEm());
        tarefa.setAtualizadoEm(infra.getAtualizadoEm());
        if (infra.getEtapa() != null) {
            var etapa = new Etapa();
            etapa.setId(infra.getEtapa().getId());
            etapa.setNome(infra.getEtapa().getNome());
            tarefa.setEtapa(etapa);
        }
        return tarefa;
    }

    public TarefaInfraEntity toInfra(Tarefa tarefa) {
        var infra = new TarefaInfraEntity();
        infra.setId(tarefa.getId());
        infra.setNome(tarefa.getNome());
        infra.setCodigoItem(tarefa.getCodigoItem());
        infra.setPosicao(tarefa.getPosicao());
        infra.setDescricao(tarefa.getDescricao());
        infra.setUnidade(tarefa.getUnidade());
        infra.setQtdEstimada(tarefa.getQtdEstimada());
        infra.setStatus(tarefa.getStatus());
        infra.setPorcentagem(tarefa.getPorcentagem());
        if (tarefa.getControleProducao() != null) {
            infra.setControleAtivo(tarefa.getControleProducao().getAtivo());
            infra.setControleUnidade(tarefa.getControleProducao().getUnidade());
            infra.setControleQuantidade(tarefa.getControleProducao().getQuantidade());
            infra.setControleRealizado(tarefa.getControleProducao().getRealizado());
            infra.setControleRealizadoAnterior(tarefa.getControleProducao().getRealizadoAnterior());
            infra.setControleAcumulado(tarefa.getControleProducao().getAcumulado());
        }
        infra.setTotalFotos(tarefa.getTotalFotos());
        infra.setTotalHoras(tarefa.getTotalHoras());
        infra.setCriadoEm(tarefa.getCriadoEm());
        infra.setAtualizadoEm(tarefa.getAtualizadoEm());
        if (tarefa.getEtapa() != null) {
            var etapaInfra = new EtapaInfraEntity();
            etapaInfra.setId(tarefa.getEtapa().getId());
            infra.setEtapa(etapaInfra);
        }
        return infra;
    }

    public void mergeIntoInfra(Tarefa domain, TarefaInfraEntity infra) {
        infra.setNome(domain.getNome());
        infra.setCodigoItem(domain.getCodigoItem());
        infra.setPosicao(domain.getPosicao());
        infra.setDescricao(domain.getDescricao());
        infra.setUnidade(domain.getUnidade());
        infra.setQtdEstimada(domain.getQtdEstimada());
        infra.setStatus(domain.getStatus());
        infra.setPorcentagem(domain.getPorcentagem());
        if (domain.getControleProducao() != null) {
            infra.setControleAtivo(domain.getControleProducao().getAtivo());
            infra.setControleUnidade(domain.getControleProducao().getUnidade());
            infra.setControleQuantidade(domain.getControleProducao().getQuantidade());
            infra.setControleRealizado(domain.getControleProducao().getRealizado());
            infra.setControleRealizadoAnterior(domain.getControleProducao().getRealizadoAnterior());
            infra.setControleAcumulado(domain.getControleProducao().getAcumulado());
        }
        infra.setTotalFotos(domain.getTotalFotos());
        infra.setTotalHoras(domain.getTotalHoras());
        if (domain.getEtapa() != null) {
            var etapaInfra = new EtapaInfraEntity();
            etapaInfra.setId(domain.getEtapa().getId());
            infra.setEtapa(etapaInfra);
        }
    }
}
