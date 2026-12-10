
package com.barberia.backend.barberos.entity;

import jakarta.persistence.*;
import io.swagger.v3.oas.annotations.media.Schema;

@Entity
@Table(name = "barbero")
@Schema(description = "Entidad que representa la información de un barbero registrado en el sistema.")
public class Barbero {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Schema(description = "Identificador único del barbero.", example = "1")
    private Long id;

    @Column(length = 50)
    @Schema(description = "Nombre del barbero.", example = "Carlos")
    private String nombre;

    @Column(length = 50)
    @Schema(description = "Apellido del barbero.", example = "Ramírez")
    private String apellido;

    @Column(unique = true, length = 20)
    @Schema(description = "Número de documento del barbero.", example = "1098765432")
    private String documento;

    @Column(length = 20)
    @Schema(description = "Número de teléfono de contacto.", example = "3001234567")
    private String telefono;

    @Column(length = 100)
    @Schema(description = "Correo electrónico del barbero.", example = "carlos@gmail.com")
    private String correo;

    @Column(length = 20)
    @Schema(description = "Estado actual del barbero.", example = "Activo")
    private String estado;

    public Barbero() {
    }

    public Barbero(Long id, String nombre, String apellido,
                   String documento, String telefono,
                   String correo, String estado) {
        this.id = id;
        this.nombre = nombre;
        this.apellido = apellido;
        this.documento = documento;
        this.telefono = telefono;
        this.correo = correo;
        this.estado = estado;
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
