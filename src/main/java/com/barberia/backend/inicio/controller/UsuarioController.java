package com.barberia.backend.inicio.controller;

import com.barberia.backend.inicio.dto.UsuarioDto;
import com.barberia.backend.inicio.service.UsuarioService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.ArraySchema;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/usuarios")
@Tag(name = "Usuarios", description = "Gestión de cuentas: registro, consulta, actualización y eliminación")
public class UsuarioController {

    private final UsuarioService usuarioService;

    public UsuarioController(UsuarioService usuarioService) {
        this.usuarioService = usuarioService;
    }

    // ---------- Inicio de sesión ----------

    @Operation(
            summary = "Iniciar sesión",
            description = "Valida el correo y la contraseña. Si son correctos, devuelve los datos del usuario, sin la contraseña."
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Credenciales válidas",
                    content = @Content(mediaType = "application/json",
                            schema = @Schema(implementation = UsuarioDto.class))),
            @ApiResponse(responseCode = "401", description = "Correo o contraseña incorrectos")
    })
    @PostMapping("/login")
    public ResponseEntity<UsuarioDto> login(
            @io.swagger.v3.oas.annotations.parameters.RequestBody(
                    description = "Correo y contraseña del usuario", required = true)
            @RequestBody UsuarioDto usuarioDto) {
        UsuarioDto usuario = usuarioService.login(usuarioDto.getCorreo(), usuarioDto.getPassword());
        if (usuario == null) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).build();
        }
        return ResponseEntity.ok(usuario);
    }

    // ---------- Consultar todos ----------

    @Operation(
            summary = "Listar usuarios",
            description = "Devuelve todos los usuarios. Se puede filtrar por rol o por parte del nombre. "
                    + "Si se envían ambos filtros, se aplica el de rol."
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Lista de usuarios; puede estar vacía",
                    content = @Content(mediaType = "application/json",
                            array = @ArraySchema(schema = @Schema(implementation = UsuarioDto.class))))
    })
    @GetMapping
    public List<UsuarioDto> getUsuarios(
            @Parameter(description = "Filtra por rol", example = "CLIENTE",
                    schema = @Schema(allowableValues = {"ADMIN", "BARBERO", "CLIENTE"}))
            @RequestParam(required = false) String rol,
            @Parameter(description = "Texto que debe contener el nombre (no distingue mayúsculas)", example = "ana")
            @RequestParam(required = false) String nombre) {
        return usuarioService.buscarUsuarios(rol, nombre);
    }

    // ---------- Consultar uno ----------

    @Operation(
            summary = "Consultar un usuario",
            description = "Devuelve los datos de un usuario a partir de su identificador. La contraseña nunca se incluye."
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Usuario encontrado",
                    content = @Content(mediaType = "application/json",
                            schema = @Schema(implementation = UsuarioDto.class))),
            @ApiResponse(responseCode = "404", description = "No existe un usuario con ese identificador")
    })
    @GetMapping("/{id}")
    public ResponseEntity<UsuarioDto> getUsuarioById(
            @Parameter(description = "Identificador único del usuario", example = "1", required = true)
            @PathVariable Long id) {
        UsuarioDto usuario = usuarioService.getUsuarioById(id);
        if (usuario == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(usuario);
    }

    // ---------- Registrar ----------

    @Operation(
            summary = "Registrar un usuario",
            description = "Crea un usuario. La contraseña es obligatoria. Si no se envía rol, se asigna CLIENTE."
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "Usuario registrado correctamente",
                    content = @Content(mediaType = "application/json",
                            schema = @Schema(implementation = UsuarioDto.class))),
            @ApiResponse(responseCode = "400", description = "Datos inválidos: campos vacíos, formato incorrecto, "
                    + "contraseña faltante o rol inexistente"),
            @ApiResponse(responseCode = "409", description = "Ya existe un usuario con ese correo")
    })
    @PostMapping
    public ResponseEntity<UsuarioDto> createUsuario(
            @io.swagger.v3.oas.annotations.parameters.RequestBody(
                    description = "Datos del usuario a registrar", required = true)
            @Valid @RequestBody UsuarioDto usuarioDto) {
        if (usuarioService.existeCorreo(usuarioDto.getCorreo())) {
            return ResponseEntity.status(HttpStatus.CONFLICT).build();
        }
        UsuarioDto creado = usuarioService.saveUsuario(usuarioDto);
        URI ubicacion = URI.create("/api/usuarios/" + creado.getIdUsuario());
        return ResponseEntity.created(ubicacion).body(creado);
    }

    // ---------- Actualizar (PUT) ----------

    @Operation(
            summary = "Actualizar un usuario",
            description = "Reemplaza los datos del usuario. Hay que enviar todos los campos obligatorios: "
                    + "nombre, apellido, correo, teléfono y rol. La contraseña es opcional; si se omite, se conserva la actual."
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Usuario actualizado correctamente",
                    content = @Content(mediaType = "application/json",
                            schema = @Schema(implementation = UsuarioDto.class))),
            @ApiResponse(responseCode = "400", description = "Datos inválidos o rol inexistente"),
            @ApiResponse(responseCode = "404", description = "No existe un usuario con ese identificador")
    })
    @PutMapping("/{id}")
    public ResponseEntity<UsuarioDto> updateUsuario(
            @Parameter(description = "Identificador único del usuario", example = "1", required = true)
            @PathVariable Long id,
            @io.swagger.v3.oas.annotations.parameters.RequestBody(
                    description = "Nuevos datos del usuario", required = true)
            @Valid @RequestBody UsuarioDto usuarioDto) {
        UsuarioDto actualizado = usuarioService.updateUsuario(id, usuarioDto);
        if (actualizado == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(actualizado);
    }

    // ---------- Actualizar parcialmente (PATCH) ----------

    @Operation(
            summary = "Actualizar parcialmente un usuario",
            description = "Modifica solo los campos enviados. Los campos omitidos conservan su valor actual."
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Usuario actualizado correctamente",
                    content = @Content(mediaType = "application/json",
                            schema = @Schema(implementation = UsuarioDto.class))),
            @ApiResponse(responseCode = "400", description = "Rol inexistente"),
            @ApiResponse(responseCode = "404", description = "No existe un usuario con ese identificador")
    })
    @PatchMapping("/{id}")
    public ResponseEntity<UsuarioDto> patchUsuario(
            @Parameter(description = "Identificador único del usuario", example = "1", required = true)
            @PathVariable Long id,
            @io.swagger.v3.oas.annotations.parameters.RequestBody(
                    description = "Solo los campos que se desean cambiar", required = true)
            @RequestBody UsuarioDto usuarioDto) {
        UsuarioDto actualizado = usuarioService.patchUsuario(id, usuarioDto);
        if (actualizado == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(actualizado);
    }

    // ---------- Eliminar ----------

    @Operation(
            summary = "Eliminar un usuario",
            description = "Elimina un usuario por su identificador. La acción no se puede deshacer."
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "204", description = "Usuario eliminado correctamente"),
            @ApiResponse(responseCode = "404", description = "No existe un usuario con ese identificador")
    })
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteUsuario(
            @Parameter(description = "Identificador único del usuario", example = "3", required = true)
            @PathVariable Long id) {
        if (usuarioService.getUsuarioById(id) == null) {
            return ResponseEntity.notFound().build();
        }
        usuarioService.deleteUsuario(id);
        return ResponseEntity.noContent().build();
    }

    // ---------- Error de negocio (rol inexistente) ----------

    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<String> handleBadRequest(IllegalArgumentException ex) {
        return ResponseEntity.badRequest().body(ex.getMessage());
    }
}