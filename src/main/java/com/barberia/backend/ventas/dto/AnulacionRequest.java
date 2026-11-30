package com.barberia.backend.ventas.dto;

import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "Datos necesarios para anular una venta")
public record AnulacionRequest(

        @Schema(
                description = "Motivo obligatorio de la anulación",
                example = "Error de registro",
                requiredMode = Schema.RequiredMode.REQUIRED
        )
        String motivo
) {
}