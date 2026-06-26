package com.soler.rdo.infrastructure.config;

import com.soler.rdo.application.gateway.EmpresaGateway;
import com.soler.rdo.application.gateway.EtapaGateway;
import com.soler.rdo.application.gateway.ObraGateway;
import com.soler.rdo.application.gateway.RelatorioGateway;
import com.soler.rdo.application.gateway.TarefaGateway;
import com.soler.rdo.application.gateway.UsuarioGateway;
import com.soler.rdo.core.usecases.EmpresaUseCase;
import com.soler.rdo.core.usecases.EtapaUseCase;
import com.soler.rdo.core.usecases.ObraUseCase;
import com.soler.rdo.core.usecases.RelatorioUseCase;
import com.soler.rdo.core.usecases.TarefaUseCase;
import com.soler.rdo.core.usecases.UsuarioUseCase;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class GatewayConfig {

    @Bean
    public EmpresaGateway empresaGateway(EmpresaUseCase empresaUseCase) {
        return new EmpresaGateway(empresaUseCase);
    }

    @Bean
    public EtapaGateway etapaGateway(EtapaUseCase etapaUseCase, ObraUseCase obraUseCase) {
        return new EtapaGateway(etapaUseCase, obraUseCase);
    }

    @Bean
    public ObraGateway obraGateway(ObraUseCase obraUseCase, EmpresaUseCase empresaUseCase) {
        return new ObraGateway(obraUseCase, empresaUseCase);
    }

    @Bean
    public RelatorioGateway relatorioGateway(RelatorioUseCase relatorioUseCase, ObraUseCase obraUseCase, UsuarioUseCase usuarioUseCase) {
        return new RelatorioGateway(relatorioUseCase, obraUseCase, usuarioUseCase);
    }

    @Bean
    public TarefaGateway tarefaGateway(TarefaUseCase tarefaUseCase, EtapaUseCase etapaUseCase) {
        return new TarefaGateway(tarefaUseCase, etapaUseCase);
    }

    @Bean
    public UsuarioGateway usuarioGateway(UsuarioUseCase usuarioUseCase) {
        return new UsuarioGateway(usuarioUseCase);
    }
}
