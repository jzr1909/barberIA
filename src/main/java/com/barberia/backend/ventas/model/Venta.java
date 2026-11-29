
package com.barberia.backend.ventas.model;

import jakarta.persistence.*;
import io.swagger.v3.oas.annotations.media.Schema;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Schema(description = "Representa una venta registrada en BarberIA")
@Entity
@Table(name = "ventas")
public class Venta {

    @Schema(
            description = "Identificador único de la venta",
            example = "1"
    )
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Schema(
            description = "Identificador del cliente asociado a la venta",
            example = "1",
            nullable = true
    )
    private Long clienteId;

    @Schema(
            description = "Fecha y hora de registro de la venta",
            example = "2026-11-29T11:30:00"
    )
    @Column(nullable = false)
    private LocalDateTime fecha = LocalDateTime.now();

    @Schema(
            description = "Método de pago utilizado",
            example = "EFECTIVO"
    )
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private MetodoPago metodoPago;

    @Schema(
            description = "Estado actual de la venta",
            example = "REGISTRADA"
    )
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private EstadoVenta estado = EstadoVenta.REGISTRADA;

    @Schema(
            description = "Valor total de la venta en pesos colombianos",
            example = "48000.00"
    )
    @Column(nullable = false, precision = 12, scale = 2)
    private BigDecimal total = BigDecimal.ZERO;

    @Schema(
            description = "Motivo de anulación, si la venta fue anulada",
            example = "Error de registro",
            nullable = true
    )
    private String motivoAnulacion;

    @Schema(
            description = "Lista de productos y servicios incluidos en la venta"
    )
    @OneToMany(mappedBy = "venta", cascade = CascadeType.ALL)
    private List<DetalleVenta> detalles = new ArrayList<>();

    public Long getId() {
        return id;
    }

    public Long getClienteId() {
        return clienteId;
    }

    public void setClienteId(Long clienteId) {
        this.clienteId = clienteId;
    }

    public LocalDateTime getFecha() {
        return fecha;
    }

    public MetodoPago getMetodoPago() {
        return metodoPago;
    }

    public void setMetodoPago(MetodoPago metodoPago) {
        this.metodoPago = metodoPago;
    }

    public EstadoVenta getEstado() {
        return estado;
    }

    public void setEstado(EstadoVenta estado) {
        this.estado = estado;
    }

    public BigDecimal getTotal() {
        return total;
    }

    public void setTotal(BigDecimal total) {
        this.total = total;
    }

    public String getMotivoAnulacion() {
        return motivoAnulacion;
    }

    public void setMotivoAnulacion(String motivoAnulacion) {
        this.motivoAnulacion = motivoAnulacion;
    }

    public List<DetalleVenta> getDetalles() {
        return detalles;
    }

    public void agregarDetalle(DetalleVenta detalle) {
        detalles.add(detalle);
        detalle.setVenta(this);
    }
}
