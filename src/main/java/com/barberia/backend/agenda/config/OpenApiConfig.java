package com.barberia.backend.agenda.config;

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
                        .title("BarberIA - API de Agenda y Reservas")
                        .description("API REST del Módulo 5 de BarberIA para administrar las "
                                + "reservas (citas) de la barbería: consultar, registrar, "
                                + "modificar, actualizar el estado y cancelar.")
                        .version("1.0.0"));
    }
}