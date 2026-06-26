package com.soler.rdo.infrastructure.mapper;

import com.soler.rdo.core.domain.entity.Empresa;
import com.soler.rdo.core.domain.entity.Usuario;
import com.soler.rdo.infrastructure.entities_repository.EmpresaInfraEntity;
import com.soler.rdo.infrastructure.entities_repository.UsuarioInfraEntity;
import org.springframework.stereotype.Component;

@Component
public class UsuarioMapper {

    public Usuario toDomain(UsuarioInfraEntity infra) {
        var u = new Usuario();
        u.setId(infra.getId());
        u.setNome(infra.getNome());
        u.setEmail(infra.getEmail());
        u.setSenha(infra.getSenha());
        u.setPapel(infra.getPapel());
        u.setAtivo(infra.getAtivo());
        u.setTelefone(infra.getTelefone());
        u.setCargo(infra.getCargo());
        if (infra.getEmpresa() != null) {
            var emp = new Empresa();
            emp.setId(infra.getEmpresa().getId());
            emp.setNome(infra.getEmpresa().getNome());
            u.setEmpresa(emp);
        }
        u.setCriadoEm(infra.getCriadoEm());
        u.setAtualizadoEm(infra.getAtualizadoEm());
        return u;
    }

    public UsuarioInfraEntity toInfra(Usuario u) {
        var infra = new UsuarioInfraEntity();
        infra.setId(u.getId());
        infra.setNome(u.getNome());
        infra.setEmail(u.getEmail());
        infra.setSenha(u.getSenha());
        infra.setPapel(u.getPapel());
        infra.setAtivo(u.getAtivo());
        infra.setTelefone(u.getTelefone());
        infra.setCargo(u.getCargo());
        if (u.getEmpresa() != null) {
            var emp = new EmpresaInfraEntity();
            emp.setId(u.getEmpresa().getId());
            infra.setEmpresa(emp);
        }
        infra.setCriadoEm(u.getCriadoEm());
        infra.setAtualizadoEm(u.getAtualizadoEm());
        return infra;
    }

    public void mergeIntoInfra(Usuario domain, UsuarioInfraEntity infra) {
        infra.setNome(domain.getNome());
        infra.setTelefone(domain.getTelefone());
        infra.setCargo(domain.getCargo());
    }
}
