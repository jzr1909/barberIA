package com.barberia.backend.dto;

import java.time.LocalDate;
import java.time.LocalTime;

public class ReprogramarCitaDTO {
    private LocalDate nuevaFecha;
    private LocalTime nuevaHoraInicio;

    public LocalDate getNuevaFecha() { return nuevaFecha; }
    public void setNuevaFecha(LocalDate nuevaFecha) { this.nuevaFecha = nuevaFecha; }

    public LocalTime getNuevaHoraInicio() { return nuevaHoraInicio; }
    public void setNuevaHoraInicio(LocalTime nuevaHoraInicio) { this.nuevaHoraInicio = nuevaHoraInicio; }
}