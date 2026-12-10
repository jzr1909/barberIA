package com.barberia.backend.config;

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
                        .title("API Barbería - Documentación General")
                        .description("API REST general del sistema: Gestion de Inventario, Ventas, Gestion de Agenda y Reservas, Gestion de Servicios, Usuarios y de Barberos")
                        .version("1.0.0"));
    }
}
