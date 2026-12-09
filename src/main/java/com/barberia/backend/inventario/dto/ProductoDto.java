package com.barberia.backend.inventario.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.PositiveOrZero;

@Schema(description = "Informacion de un producto")
public class ProductoDto {

    @Schema(
            description = "Identificador unico",
            example = "1"
    )

    private Long idProducto;

    @Schema(
            description = "Nombre del producto",
            example = "Cera mate",
            requiredMode = Schema.RequiredMode.REQUIRED
    )
    @NotBlank(message = "El nombre es obligatorio")
    private String nombre;

    @Schema(
            description = "Descripcion del producto",
            example = "Cera para cabello, para generar textura",
            requiredMode = Schema.RequiredMode.REQUIRED
    )
    @NotBlank(message = "La descripcion es obligatoria")
    private String descripcion;

    @Schema(
            description = "Categoria en la que se clasifica el producto",
            example = "Cuidado Capilar",
            requiredMode = Schema.RequiredMode.REQUIRED
    )
    @NotBlank(message = "La categoria es obligatoria")
    private String categoria;



    @Schema (
            description = "Precio del producto para el cliente",
            example = "18000",
            requiredMode = Schema.RequiredMode.REQUIRED
    )
    @NotNull(message = "El precio es obligatorio")
    @Positive(message = "El precio debe ser mayor a 0")
    private double precioVenta;



    @Schema(
            description = "Cantidad total que hay de un producto actualmente",
            example = "20",
            requiredMode = Schema.RequiredMode.REQUIRED
    )
    @NotNull(message = "El strock actual es obligatorio")
    @PositiveOrZero(message = "El estock actual no puede ser negativo")
    private Integer stockActual;


    @Schema(
            description = "Estado en el que se encuentra el producto (activo/inactivo) (true/false)",
            example = "true",
            requiredMode = Schema.RequiredMode.REQUIRED
    )
    @NotNull(message = "El estado es obligatorio")
    private Boolean estado;

    public ProductoDto(Long idProducto, String nombre, String descripcion, double precioVenta, String categoria, Integer stockActual, Boolean estado) {
        this.idProducto = idProducto;
        this.nombre = nombre;
        this.descripcion = descripcion;
        this.precioVenta = precioVenta;
        this.categoria = categoria;
        this.stockActual = stockActual;
        this.estado = estado;
    }

    public ProductoDto() {
    }

    public Long getIdProducto() {
        return idProducto;
    }

    public void setIdProducto(Long idProducto) {
        this.idProducto = idProducto;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public String getCategoria() {
        return categoria;
    }

    public void setCategoria(String categoria) {
        this.categoria = categoria;
    }

    public double getPrecioVenta() {
        return precioVenta;
    }

    public void setPrecioVenta(double precioVenta) {
        this.precioVenta = precioVenta;
    }

    public Integer getStockActual() {
        return stockActual;
    }

    public void setStockActual(Integer stockActual) {
        this.stockActual = stockActual;
    }

    public Boolean getEstado() {
        return estado;
    }

    public void setEstado(Boolean estado) {
        this.estado = estado;
    }

    @Override
    public String toString() {
        return "ProductoDto{" +
                "idProducto=" + idProducto +
                ", nombre='" + nombre + '\'' +
                ", descripcion='" + descripcion + '\'' +
                ", categoria='" + categoria + '\'' +
                ", precioVenta=" + precioVenta +
                ", stockActual=" + stockActual +
                ", estado=" + estado +
                '}';
    }
}
