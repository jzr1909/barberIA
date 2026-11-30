package com.barberia.backend.inicio.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

@Schema(description = "Datos de un usuario del sistema")
public class UsuarioDto {

    @Schema(description = "Identificador único (autoincremental)", example = "1",
            accessMode = Schema.AccessMode.READ_ONLY)
    private Long idUsuario;

    @NotBlank(message = "El nombre es obligatorio")
    @Size(max = 60, message = "El nombre no puede superar 60 caracteres")
    @Schema(description = "Nombre del usuario", example = "Ana",
            requiredMode = Schema.RequiredMode.REQUIRED, maxLength = 60)
    private String nombre;

    @NotBlank(message = "El apellido es obligatorio")
    @Size(max = 60, message = "El apellido no puede superar 60 caracteres")
    @Schema(description = "Apellido del usuario", example = "Gómez",
            requiredMode = Schema.RequiredMode.REQUIRED, maxLength = 60)
    private String apellido;

    @NotBlank(message = "El correo es obligatorio")
    @Email(message = "El correo no tiene un formato válido")
    @Size(max = 120, message = "El correo no puede superar 120 caracteres")
    @Schema(description = "Correo electrónico, único en el sistema", example = "ana@barberia.com",
            requiredMode = Schema.RequiredMode.REQUIRED, maxLength = 120)
    private String correo;

    @NotBlank(message = "El teléfono es obligatorio")
    @Pattern(regexp = "^\\+?[0-9]{7,15}$", message = "El teléfono debe tener entre 7 y 15 dígitos")
    @Schema(description = "Teléfono de contacto; puede empezar con +", example = "3001234567",
            requiredMode = Schema.RequiredMode.REQUIRED)
    private String telefono;

    @Schema(description = "Contraseña. Solo se envía en la petición; nunca se devuelve",
            example = "Clave1234", accessMode = Schema.AccessMode.WRITE_ONLY)
    private String password;

    @Pattern(regexp = "ADMIN|BARBERO|CLIENTE", message = "El rol debe ser ADMIN, BARBERO o CLIENTE")
    @Schema(description = "Rol del usuario. Si no se envía en el registro, se asigna CLIENTE",
            example = "CLIENTE", allowableValues = {"ADMIN", "BARBERO", "CLIENTE"})
    private String rol;

    @Schema(description = "URL de la foto de perfil (opcional)", example = "https://ejemplo.com/foto.jpg")
    private String fotoPerfil;

    @Schema(description = "true si el usuario está activo; false si está inactivo", example = "true")
    private Boolean estado;

    public UsuarioDto() {
    }

    public Long getIdUsuario() { return idUsuario; }
    public void setIdUsuario(Long idUsuario) { this.idUsuario = idUsuario; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public String getApellido() { return apellido; }
    public void setApellido(String apellido) { this.apellido = apellido; }

    public String getCorreo() { return correo; }
    public void setCorreo(String correo) { this.correo = correo; }

    public String getTelefono() { return telefono; }
    public void setTelefono(String telefono) { this.telefono = telefono; }

    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }

    public String getRol() { return rol; }
    public void setRol(String rol) { this.rol = rol; }

    public String getFotoPerfil() { return fotoPerfil; }
    public void setFotoPerfil(String fotoPerfil) { this.fotoPerfil = fotoPerfil; }

    public Boolean getEstado() { return estado; }
    public void setEstado(Boolean estado) { this.estado = estado; }
}