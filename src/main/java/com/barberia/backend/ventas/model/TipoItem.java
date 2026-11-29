package com.barberia.backend.ventas.model;

import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "Tipos de artículos que pueden incluirse en una venta")
public enum TipoItem {

    @Schema(description = "Producto de la barbería")
    PRODUCTO,

    @Schema(description = "Servicio de la barbería")
    SERVICIO
}