package com.barberia.backend.ventas.dto;

import com.barberia.backend.ventas.model.TipoItem;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

@Schema(description = "Información de un artículo incluido en la venta")
public record DetalleVentaRequest(

        @NotNull(message = "El tipo de artículo es obligatorio")
        @Schema(
                description = "Tipo de artículo: producto o servicio",
                example = "PRODUCTO",
                requiredMode = Schema.RequiredMode.REQUIRED
        )
        TipoItem tipoItem,

        @NotNull(message = "El ID del artículo es obligatorio")
        @Positive(message = "El ID debe ser mayor que cero")
        @Schema(
                description = "Identificador del producto o servicio",
                example = "1",
                requiredMode = Schema.RequiredMode.REQUIRED
        )
        Long itemId,

        @NotNull(message = "La cantidad es obligatoria")
        @Positive(message = "La cantidad debe ser mayor que cero")
        @Schema(
                description = "Cantidad de artículos vendidos",
                example = "2",
                requiredMode = Schema.RequiredMode.REQUIRED
        )
        Integer cantidad
) {
}