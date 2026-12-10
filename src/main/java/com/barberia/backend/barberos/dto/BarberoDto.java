
package com.barberia.backend.barberos.dto;

import io.swagger.v3.oas.annotations.media.Schema;

/**
 * DTO utilizado para transportar la información de un barbero.
 * Permite organizar los datos que se reciben o envían
 * en las operaciones del módulo de barberos.
 */
@Schema(description = "Datos utilizados para representar la información de un barbero")
public class BarberoDto {

    @Schema(description = "Identificador único del barbero", example = "1")
    private Long id;

    @Schema(description = "Nombres del barbero", example = "Carlos")
    private String nombre;

    @Schema(description = "Apellidos del barbero", example = "Ramírez")
    private String apellido;

    @Schema(description = "Número de documento del barbero", example = "1098765432")
    private String documento;

    @Schema(description = "Número de teléfono de contacto", example = "3001234567")
    private String telefono;

    @Schema(description = "Correo electrónico del barbero", example = "carlos@gmail.com")
    private String correo;

    @Schema(description = "Estado actual del barbero", example = "Activo")
    private String estado;

    public BarberoDto() {
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getApellido() {
        return apellido;
    }

    public void setApellido(String apellido) {
        this.apellido = apellido;
    }

    public String getDocumento() {
        return documento;
    }

    public void setDocumento(String documento) {
        this.documento = documento;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    public String getCorreo() {
        return correo;
    }

    public void setCorreo(String correo) {
        this.correo = correo;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }
}
