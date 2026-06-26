package com.soler.rdo.infrastructure.mapper;

import com.soler.rdo.core.domain.entity.Empresa;
import com.soler.rdo.infrastructure.entities_repository.EmpresaInfraEntity;
import org.springframework.stereotype.Component;

@Component
public class EmpresaMapper {

    public Empresa toDomain(EmpresaInfraEntity infra) {
        var e = new Empresa();
        e.setId(infra.getId());
        e.setNome(infra.getNome());
        e.setNomeFantasia(infra.getNomeFantasia());
        e.setCnpj(infra.getCnpj());
        e.setUrlLogo(infra.getUrlLogo());
        e.setEndereco(infra.getEndereco());
        e.setTelefone(infra.getTelefone());
        e.setEmail(infra.getEmail());
        e.setAtivo(infra.getAtivo());
        e.setCriadoEm(infra.getCriadoEm());
        e.setAtualizadoEm(infra.getAtualizadoEm());
        return e;
    }

    public EmpresaInfraEntity toInfra(Empresa e) {
        var infra = new EmpresaInfraEntity();
        infra.setId(e.getId());
        infra.setNome(e.getNome());
        infra.setNomeFantasia(e.getNomeFantasia());
        infra.setCnpj(e.getCnpj());
        infra.setUrlLogo(e.getUrlLogo());
        infra.setEndereco(e.getEndereco());
        infra.setTelefone(e.getTelefone());
        infra.setEmail(e.getEmail());
        infra.setAtivo(e.getAtivo());
        infra.setCriadoEm(e.getCriadoEm());
        infra.setAtualizadoEm(e.getAtualizadoEm());
        return infra;
    }

    public void mergeIntoInfra(Empresa domain, EmpresaInfraEntity infra) {
        infra.setNome(domain.getNome());
        infra.setNomeFantasia(domain.getNomeFantasia());
        infra.setEndereco(domain.getEndereco());
        infra.setTelefone(domain.getTelefone());
        infra.setEmail(domain.getEmail());
        infra.setUrlLogo(domain.getUrlLogo());
    }
}
