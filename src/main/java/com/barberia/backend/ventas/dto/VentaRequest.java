package com.barberia.backend.ventas.dto;

import com.barberia.backend.ventas.model.MetodoPago;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

import java.util.List;

@Schema(description = "Datos necesarios para registrar o actualizar una venta")
public record VentaRequest(

        @Positive(message = "El ID del cliente debe ser mayor que cero")
        @Schema(
                description = "Identificador del cliente, campo opcional",
                example = "1",
                requiredMode = Schema.RequiredMode.NOT_REQUIRED
        )
        Long clienteId,

        @NotNull(message = "El método de pago es obligatorio")
        @Schema(
                description = "Método de pago: efectivo o transferencia bancaria",
                example = "EFECTIVO",
                requiredMode = Schema.RequiredMode.REQUIRED
        )
        MetodoPago metodoPago,

        @Valid
        @Schema(
                description = "Lista de productos o servicios incluidos en la venta"
        )
        List<DetalleVentaRequest> detalles
) {
}