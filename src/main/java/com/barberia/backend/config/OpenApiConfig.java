
package com.barberia.backend.config;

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
                        .title("BarberIA - API de Gestión de Barberos")
                        .description(
                                "API REST encargada de gestionar la información de los barberos " +
                                        "en el sistema BarberIA. Permite registrar nuevos barberos, " +
                                        "consultar su información, listar los barberos registrados, " +
                                        "actualizar sus datos y eliminarlos del sistema."
                        )
                        .version("1.0.0"));
    }
}
