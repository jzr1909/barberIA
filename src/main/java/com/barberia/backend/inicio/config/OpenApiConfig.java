package com.barberia.backend.inicio.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI configurarOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("API de Gestión de BarberIA")
                        .description("API REST para administrar usuarios, roles y el acceso al sistema de la barbería")
                        .version("1.0.0"));
    }
}