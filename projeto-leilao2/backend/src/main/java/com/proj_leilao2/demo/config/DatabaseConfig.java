package com.proj_leilao2.demo.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;
import org.springframework.transaction.annotation.EnableTransactionManagement;

@Configuration
@EnableJpaRepositories(basePackages = "com.proj_leilao2.demo.repositories")
@EnableTransactionManagement
public class DatabaseConfig {
    // Configurações adicionais de banco de dados podem ser adicionadas aqui
}