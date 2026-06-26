package com.soler.rdo.infrastructure.mapper;

import com.soler.rdo.core.domain.entity.Empresa;
import com.soler.rdo.core.domain.entity.Obra;
import com.soler.rdo.core.domain.entity.Prazo;
import com.soler.rdo.infrastructure.entities_repository.EmpresaInfraEntity;
import com.soler.rdo.infrastructure.entities_repository.ObraInfraEntity;
import org.springframework.stereotype.Component;

@Component
public class ObraMapper {

    public Obra toDomain(ObraInfraEntity infra) {
        var obra = new Obra();
        obra.setId(infra.getId());
        obra.setNome(infra.getNome());
        obra.setDescricao(infra.getDescricao());
        obra.setNumeroContrato(infra.getNumeroContrato());
        obra.setEndereco(infra.getEndereco());
        obra.setCidade(infra.getCidade());
        obra.setEstado(infra.getEstado());
        obra.setDataInicio(infra.getDataInicio());
        obra.setDataFimPrevista(infra.getDataFimPrevista());
        obra.setDataFimReal(infra.getDataFimReal());
        obra.setEngenheiroResponsavel(infra.getEngenheiroResponsavel());
        obra.setNumeroCrea(infra.getNumeroCrea());
        obra.setNomeCliente(infra.getNomeCliente());
        obra.setStatus(infra.getStatus());
        var prazo = new Prazo();
        prazo.setContratual(infra.getPrazoContratual());
        prazo.setDecorrido(infra.getPrazoDecorrido());
        prazo.setRestante(infra.getPrazoRestante());
        obra.setPrazo(prazo);
        obra.setUrlFoto(infra.getUrlFoto());
        obra.setObservacoes(infra.getObservacoes());
        obra.setModeloRelatorio(infra.getModeloRelatorio());
        obra.setLinkPdf(infra.getLinkPdf());
        obra.setCriadoEm(infra.getCriadoEm());
        obra.setAtualizadoEm(infra.getAtualizadoEm());
        if (infra.getEmpresa() != null) {
            var empresa = new Empresa();
            empresa.setId(infra.getEmpresa().getId());
            empresa.setNome(infra.getEmpresa().getNome());
            obra.setEmpresa(empresa);
        }
        return obra;
    }

    public ObraInfraEntity toInfra(Obra obra) {
        var infra = new ObraInfraEntity();
        infra.setId(obra.getId());
        infra.setNome(obra.getNome());
        infra.setDescricao(obra.getDescricao());
        infra.setNumeroContrato(obra.getNumeroContrato());
        infra.setEndereco(obra.getEndereco());
        infra.setCidade(obra.getCidade());
        infra.setEstado(obra.getEstado());
        infra.setDataInicio(obra.getDataInicio());
        infra.setDataFimPrevista(obra.getDataFimPrevista());
        infra.setDataFimReal(obra.getDataFimReal());
        infra.setEngenheiroResponsavel(obra.getEngenheiroResponsavel());
        infra.setNumeroCrea(obra.getNumeroCrea());
        infra.setNomeCliente(obra.getNomeCliente());
        infra.setStatus(obra.getStatus());
        if (obra.getPrazo() != null) {
            infra.setPrazoContratual(obra.getPrazo().getContratual());
            infra.setPrazoDecorrido(obra.getPrazo().getDecorrido());
            infra.setPrazoRestante(obra.getPrazo().getRestante());
        }
        infra.setUrlFoto(obra.getUrlFoto());
        infra.setObservacoes(obra.getObservacoes());
        infra.setModeloRelatorio(obra.getModeloRelatorio());
        infra.setLinkPdf(obra.getLinkPdf());
        infra.setCriadoEm(obra.getCriadoEm());
        infra.setAtualizadoEm(obra.getAtualizadoEm());
        if (obra.getEmpresa() != null) {
            var empresaInfra = new EmpresaInfraEntity();
            empresaInfra.setId(obra.getEmpresa().getId());
            infra.setEmpresa(empresaInfra);
        }
        return infra;
    }

    public void mergeIntoInfra(Obra domain, ObraInfraEntity infra) {
        infra.setNome(domain.getNome());
        infra.setDescricao(domain.getDescricao());
        infra.setNumeroContrato(domain.getNumeroContrato());
        infra.setEndereco(domain.getEndereco());
        infra.setCidade(domain.getCidade());
        infra.setEstado(domain.getEstado());
        infra.setDataInicio(domain.getDataInicio());
        infra.setDataFimPrevista(domain.getDataFimPrevista());
        infra.setDataFimReal(domain.getDataFimReal());
        infra.setEngenheiroResponsavel(domain.getEngenheiroResponsavel());
        infra.setNumeroCrea(domain.getNumeroCrea());
        infra.setNomeCliente(domain.getNomeCliente());
        infra.setStatus(domain.getStatus());
        if (domain.getPrazo() != null) {
            infra.setPrazoContratual(domain.getPrazo().getContratual());
            infra.setPrazoDecorrido(domain.getPrazo().getDecorrido());
            infra.setPrazoRestante(domain.getPrazo().getRestante());
        }
        infra.setUrlFoto(domain.getUrlFoto());
        infra.setObservacoes(domain.getObservacoes());
        infra.setModeloRelatorio(domain.getModeloRelatorio());
        infra.setLinkPdf(domain.getLinkPdf());
        if (domain.getEmpresa() != null) {
            var emp = new EmpresaInfraEntity();
            emp.setId(domain.getEmpresa().getId());
            infra.setEmpresa(emp);
        }
    }
}
