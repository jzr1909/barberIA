package com.barberia.backend.agenda.model;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.persistence.*;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;

@Entity
@Table(name = "citas")
@Schema(description = "Información de una cita")
public class Cita {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Schema(description = "Identificador único, autoincrementable", example = "1",
            accessMode = Schema.AccessMode.READ_ONLY)
    private Long id;

    @Column(name = "cliente_id", nullable = false)
    @Schema(description = "Identificador del cliente", example = "1")
    private Long clienteId;

    @Column(name = "barberia_id", nullable = false)
    @Schema(description = "Identificador de la barbería", example = "1")
    private Long barberiaId;

    @Column(name = "barbero_id", nullable = false)
    @Schema(description = "Identificador del barbero", example = "1")
    private Long barberoId;

    @Column(name = "servicio_id", nullable = false)
    @Schema(description = "Identificador del servicio", example = "1")
    private Long servicioId;

    @Column(nullable = false)
    @Schema(description = "Fecha de la cita", example = "2027-01-15")
    private LocalDate fecha;

    @Column(name = "hora_inicio", nullable = false)
    @Schema(description = "Hora de inicio", example = "10:00:00")
    private LocalTime horaInicio;

    @Column(name = "hora_fin", nullable = false)
    @Schema(description = "Hora de fin, calculada con la duración", example = "10:30:00")
    private LocalTime horaFin;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    @Schema(description = "Estado de la cita", example = "PENDIENTE")
    private EstadoCita estado = EstadoCita.PENDIENTE;

    @Schema(description = "Notas u observaciones", example = "Corte degradado")
    private String notas;

    @Column(name = "creado_en", updatable = false)
    @Schema(description = "Fecha y hora de creación del registro", accessMode = Schema.AccessMode.READ_ONLY)
    private LocalDateTime creadoEn = LocalDateTime.now();

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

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

    public LocalTime getHoraFin() { return horaFin; }
    public void setHoraFin(LocalTime horaFin) { this.horaFin = horaFin; }

    public EstadoCita getEstado() { return estado; }
    public void setEstado(EstadoCita estado) { this.estado = estado; }

    public String getNotas() { return notas; }
    public void setNotas(String notas) { this.notas = notas; }

    public LocalDateTime getCreadoEn() { return creadoEn; }
}