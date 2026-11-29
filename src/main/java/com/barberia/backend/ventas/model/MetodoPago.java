package com.barberia.backend.ventas.model;

import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "Métodos de pago disponibles en BarberIA")
public enum MetodoPago {

    @Schema(description = "Pago en efectivo")
    EFECTIVO,

    @Schema(description = "Pago mediante transferencia bancaria")
    TRANSFERENCIA_BANCARIA
}