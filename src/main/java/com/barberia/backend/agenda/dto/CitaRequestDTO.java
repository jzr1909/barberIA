package com.barberia.backend.agenda.dto;

import io.swagger.v3.oas.annotations.media.Schema;

import java.time.LocalDate;
import java.time.LocalTime;

@Schema(description = "Datos para registrar una cita")
public class CitaRequestDTO {

    @Schema(description = "Identificador del cliente", example = "1",
            requiredMode = Schema.RequiredMode.REQUIRED)
    private Long clienteId;

    @Schema(description = "Identificador de la barbería", example = "1",
            requiredMode = Schema.RequiredMode.REQUIRED)
    private Long barberiaId;

    @Schema(description = "Identificador del barbero", example = "1",
            requiredMode = Schema.RequiredMode.REQUIRED)
    private Long barberoId;

    @Schema(description = "Identificador del servicio solicitado", example = "1",
            requiredMode = Schema.RequiredMode.REQUIRED)
    private Long servicioId;

    @Schema(description = "Fecha de la cita (yyyy-MM-dd)", example = "2027-01-15",
            requiredMode = Schema.RequiredMode.REQUIRED)
    private LocalDate fecha;

    @Schema(description = "Hora de inicio (HH:mm), entre las 08:00 y las 20:00", example = "10:00",
            requiredMode = Schema.RequiredMode.REQUIRED)
    private LocalTime horaInicio;

    @Schema(description = "Duración en minutos; si no se envía, se usan 30", example = "30")
    private Integer duracionMinutos;

    @Schema(description = "Notas u observaciones de la cita", example = "Corte degradado")
    private String notas;

    public Long getClienteId() { return clienteId; }
    public void setClienteId(Long clienteId) { this.clienteId = clienteId; }

    public Long getBarberiaId() { return barberiaId; }
    public void setBarberiaId(Long barberiaId) { this.barberiaId = barberiaId; }

    public Long getBarberoId() { return barberoId; }
    public void setBarberoId(Long barberoId) { this.barberoId = barberoId; }

    public Long getServicioId() { return servicioId; }
    public void setServicioId(Long servicioId) { this.servicioId = servicioId; }

    public LocalDate getFecha() { return fecha; }
    public void setFecha(LocalDate fecha) { this.fecha = fecha; }

    public LocalTime getHoraInicio() { return horaInicio; }
    public void setHoraInicio(LocalTime horaInicio) { this.horaInicio = horaInicio; }

    public Integer getDuracionMinutos() { return duracionMinutos; }
    public void setDuracionMinutos(Integer duracionMinutos) { this.duracionMinutos = duracionMinutos; }

    public String getNotas() { return notas; }
    public void setNotas(String notas) { this.notas = notas; }
}