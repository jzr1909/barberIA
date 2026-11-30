package com.barberia.backend.dto;

import com.barberia.backend.model.EstadoCita;

public class CambiarEstadoCitaDTO {
    private EstadoCita estado;

    public EstadoCita getEstado() { return estado; }
    public void setEstado(EstadoCita estado) { this.estado = estado; }
}