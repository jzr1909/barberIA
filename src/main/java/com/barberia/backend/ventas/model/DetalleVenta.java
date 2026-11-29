
package com.barberia.backend.ventas.model;

import jakarta.persistence.*;
import com.fasterxml.jackson.annotation.JsonIgnore;
import io.swagger.v3.oas.annotations.media.Schema;

import java.math.BigDecimal;

@Schema(description = "Representa el detalle de un producto o servicio vendido")
@Entity
@Table(name = "detalles_venta")
public class DetalleVenta {

    @Schema(
            description = "Identificador único del detalle",
            example = "1"
    )
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Schema(hidden = true)
    @ManyToOne(optional = false)
    @JoinColumn(name = "venta_id", nullable = false)
    @JsonIgnore
    private Venta venta;

    @Schema(
            description = "Tipo de artículo vendido",
            example = "PRODUCTO"
    )
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private TipoItem tipoItem;

    @Schema(
            description = "Identificador del producto o servicio",
            example = "1"
    )
    @Column(nullable = false)
    private Long itemId;

    @Schema(
            description = "Nombre del producto o servicio vendido",
            example = "Cera para cabello"
    )
    @Column(nullable = false)
    private String nombre;

    @Schema(
            description = "Cantidad de artículos vendidos",
            example = "2"
    )
    @Column(nullable = false)
    private Integer cantidad;

    @Schema(
            description = "Precio unitario en pesos colombianos",
            example = "15000.00"
    )
    @Column(nullable = false, precision = 12, scale = 2)
    private BigDecimal precioUnitario;

    @Schema(
            description = "Resultado de multiplicar la cantidad por el precio unitario",
            example = "30000.00"
    )
    @Column(nullable = false, precision = 12, scale = 2)
    private BigDecimal subtotal;

    public Long getId() {
        return id;
    }

    public Venta getVenta() {
        return venta;
    }

    public void setVenta(Venta venta) {
        this.venta = venta;
    }

    public TipoItem getTipoItem() {
        return tipoItem;
    }

    public void setTipoItem(TipoItem tipoItem) {
        this.tipoItem = tipoItem;
    }

    public Long getItemId() {
        return itemId;
    }

    public void setItemId(Long itemId) {
        this.itemId = itemId;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public Integer getCantidad() {
        return cantidad;
    }

    public void setCantidad(Integer cantidad) {
        this.cantidad = cantidad;
    }

    public BigDecimal getPrecioUnitario() {
        return precioUnitario;
    }

    public void setPrecioUnitario(BigDecimal precioUnitario) {
        this.precioUnitario = precioUnitario;
    }

    public BigDecimal getSubtotal() {
        return subtotal;
    }

    public void setSubtotal(BigDecimal subtotal) {
        this.subtotal = subtotal;
    }
}
