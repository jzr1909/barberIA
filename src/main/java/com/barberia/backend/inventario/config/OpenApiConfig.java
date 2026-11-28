package com.barberia.backend.inventario.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI configuarOpenApi(){
        return new OpenAPI()
                .info(new Info()
                        .title("Api de Gestion de Inventario")
                        .description("API REST para administrar inventario")
                        .version("1.0.0"));
    }
}
