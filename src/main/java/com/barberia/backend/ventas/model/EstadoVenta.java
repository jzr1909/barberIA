package com.barberia.backend.ventas.model;

import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "Estados disponibles de una venta")
public enum EstadoVenta {

    @Schema(description = "Venta registrada correctamente")
    REGISTRADA,

    @Schema(description = "Venta que ha sido anulada")
    ANULADA
}