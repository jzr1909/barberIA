package com.barberia.backend.agenda.dto;

import com.barberia.backend.agenda.model.EstadoCita;
import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "Nuevo estado que se asigna a una cita")
public class CambiarEstadoCitaDTO {

    @Schema(description = "Estado de la cita", example = "CONFIRMADA",
            requiredMode = Schema.RequiredMode.REQUIRED)
    private EstadoCita estado;

    public EstadoCita getEstado() { return estado; }
    public void setEstado(EstadoCita estado) { this.estado = estado; }
}