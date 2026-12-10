package com.barberia.backend.agenda.dto;

import io.swagger.v3.oas.annotations.media.Schema;

import java.time.LocalDate;
import java.time.LocalTime;

@Schema(description = "Nueva fecha y hora para reprogramar una cita")
public class ReprogramarCitaDTO {

    @Schema(description = "Nueva fecha (yyyy-MM-dd)", example = "2027-01-16",
            requiredMode = Schema.RequiredMode.REQUIRED)
    private LocalDate nuevaFecha;

    @Schema(description = "Nueva hora de inicio (HH:mm)", example = "11:30",
            requiredMode = Schema.RequiredMode.REQUIRED)
    private LocalTime nuevaHoraInicio;

    public LocalDate getNuevaFecha() { return nuevaFecha; }
    public void setNuevaFecha(LocalDate nuevaFecha) { this.nuevaFecha = nuevaFecha; }

    public LocalTime getNuevaHoraInicio() { return nuevaHoraInicio; }
    public void setNuevaHoraInicio(LocalTime nuevaHoraInicio) { this.nuevaHoraInicio = nuevaHoraInicio; }
}