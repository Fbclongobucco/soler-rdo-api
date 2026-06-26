package com.soler.rdo.infrastructure.config;

import com.soler.rdo.core.domain.enums.PapelUsuario;
import com.soler.rdo.infrastructure.entities_repository.UsuarioInfraEntity;
import com.soler.rdo.infrastructure.repository.UsuarioRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

@Component
public class DataInitializer implements ApplicationRunner {

    private static final Logger log = LoggerFactory.getLogger(DataInitializer.class);

    private final UsuarioRepository usuarioRepository;
    private final PasswordEncoder passwordEncoder;

    @Value("${app.seed.admin.email:admin@soler.com}")
    private String adminEmail;

    @Value("${app.seed.admin.password:admin123}")
    private String adminPassword;

    @Value("${app.seed.admin.nome:Administrador}")
    private String adminNome;

    public DataInitializer(UsuarioRepository usuarioRepository, PasswordEncoder passwordEncoder) {
        this.usuarioRepository = usuarioRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public void run(ApplicationArguments args) {
        if (usuarioRepository.existsByEmail(adminEmail)) {
            log.info("Usuário admin já existe. Seed ignorado.");
            return;
        }

        UsuarioInfraEntity admin = new UsuarioInfraEntity();
        admin.setNome(adminNome);
        admin.setEmail(adminEmail);
        admin.setSenha(passwordEncoder.encode(adminPassword));
        admin.setPapel(PapelUsuario.ADMIN);
        admin.setAtivo(true);

        usuarioRepository.save(admin);
        log.info("Usuário admin criado com sucesso. Email: {}", adminEmail);
    }
}
