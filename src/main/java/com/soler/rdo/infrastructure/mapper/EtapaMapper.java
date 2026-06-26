package com.soler.rdo.infrastructure.mapper;

import com.soler.rdo.core.domain.entity.Etapa;
import com.soler.rdo.core.domain.entity.Obra;
import com.soler.rdo.infrastructure.entities_repository.EtapaInfraEntity;
import com.soler.rdo.infrastructure.entities_repository.ObraInfraEntity;
import org.springframework.stereotype.Component;

@Component
public class EtapaMapper {

    public Etapa toDomain(EtapaInfraEntity infra) {
        var etapa = new Etapa();
        etapa.setId(infra.getId());
        etapa.setNome(infra.getNome());
        etapa.setCodigoItem(infra.getCodigoItem());
        etapa.setPosicao(infra.getPosicao());
        etapa.setPorcentagem(infra.getPorcentagem());
        etapa.setCriadoEm(infra.getCriadoEm());
        if (infra.getObra() != null) {
            var obra = new Obra();
            obra.setId(infra.getObra().getId());
            obra.setNome(infra.getObra().getNome());
            etapa.setObra(obra);
        }
        return etapa;
    }

    public EtapaInfraEntity toInfra(Etapa etapa) {
        var infra = new EtapaInfraEntity();
        infra.setId(etapa.getId());
        infra.setNome(etapa.getNome());
        infra.setCodigoItem(etapa.getCodigoItem());
        infra.setPosicao(etapa.getPosicao());
        infra.setPorcentagem(etapa.getPorcentagem());
        infra.setCriadoEm(etapa.getCriadoEm());
        if (etapa.getObra() != null) {
            var obraInfra = new ObraInfraEntity();
            obraInfra.setId(etapa.getObra().getId());
            infra.setObra(obraInfra);
        }
        return infra;
    }

    public void mergeIntoInfra(Etapa domain, EtapaInfraEntity infra) {
        infra.setNome(domain.getNome());
        infra.setCodigoItem(domain.getCodigoItem());
        infra.setPosicao(domain.getPosicao());
        infra.setPorcentagem(domain.getPorcentagem());
        if (domain.getObra() != null) {
            var obraInfra = new ObraInfraEntity();
            obraInfra.setId(domain.getObra().getId());
            infra.setObra(obraInfra);
        }
    }
}
