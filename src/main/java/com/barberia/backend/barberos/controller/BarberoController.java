
package com.barberia.backend.barberos.controller;

import com.barberia.backend.barberos.entity.Barbero;
import com.barberia.backend.barberos.service.BarberoService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;

import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/api/barberos")
@Tag(name = "Gestion de Barberos", description = "CRUD para gestionar la informacion de los Barberos")
public class BarberoController {

    private final BarberoService barberoService;

    public BarberoController(BarberoService barberoService) {
        this.barberoService = barberoService;
    }

    // Registrar barbero
    @Operation(
            summary = "Registrar un barbero",
            description = "Permite registrar un nuevo barbero en el sistema BarberIA."
    )
    @ApiResponses(value = {
            @ApiResponse(
                    responseCode = "200",
                    description = "Barbero registrado correctamente"
            ),
            @ApiResponse(
                    responseCode = "400",
                    description = "Los datos enviados tienen un formato incorrecto",
                    content = @Content
            ),
            @ApiResponse(
                    responseCode = "500",
                    description = "Error interno del servidor",
                    content = @Content
            )
    })
    @PostMapping
    public Barbero guardar(@RequestBody Barbero barbero) {
        return barberoService.guardarBarbero(barbero);
    }

    // Consultar barbero por ID
    @Operation(
            summary = "Consultar un barbero",
            description = "Obtiene los datos de un barbero mediante su identificador."
    )
    @ApiResponses(value = {
            @ApiResponse(
                    responseCode = "200",
                    description = "Barbero consultado correctamente"
            ),
            @ApiResponse(
                    responseCode = "404",
                    description = "No se encontró el barbero solicitado",
                    content = @Content
            ),
            @ApiResponse(
                    responseCode = "500",
                    description = "Error interno del servidor",
                    content = @Content
            )
    })
    @GetMapping("/{id}")
    public Barbero buscar(
            @Parameter(
                    description = "Identificador único del barbero",
                    example = "1",
                    required = true
            )
            @PathVariable Long id) {
        return barberoService.buscarBarbero(id);
    }

    // Listar todos los barberos
    @Operation(
            summary = "Listar todos los barberos",
            description = "Obtiene el listado completo de los barberos registrados en BarberIA."
    )
    @ApiResponses(value = {
            @ApiResponse(
                    responseCode = "200",
                    description = "Listado de barberos obtenido correctamente"
            ),
            @ApiResponse(
                    responseCode = "500",
                    description = "Error interno del servidor",
                    content = @Content
            )
    })
    @GetMapping
    public List<Barbero> listar() {
        return barberoService.listarBarberos();
    }

    // Actualizar barbero
    @Operation(
            summary = "Actualizar un barbero",
            description = "Permite modificar la información de un barbero registrado mediante su identificador."
    )
    @ApiResponses(value = {
            @ApiResponse(
                    responseCode = "200",
                    description = "Barbero actualizado correctamente"
            ),
            @ApiResponse(
                    responseCode = "400",
                    description = "Los datos enviados tienen un formato incorrecto",
                    content = @Content
            ),
            @ApiResponse(
                    responseCode = "404",
                    description = "No se encontró el barbero que se desea actualizar",
                    content = @Content
            ),
            @ApiResponse(
                    responseCode = "500",
                    description = "Error interno del servidor",
                    content = @Content
            )
    })
    @PutMapping("/{id}")
    public Barbero actualizar(
            @Parameter(
                    description = "Identificador único del barbero que se actualizará",
                    example = "1",
                    required = true
            )
            @PathVariable Long id,
            @RequestBody Barbero barbero) {
        return barberoService.actualizarBarbero(id, barbero);
    }

    // Eliminar barbero
    @Operation(
            summary = "Eliminar un barbero",
            description = "Permite eliminar un barbero del sistema mediante su identificador."
    )
    @ApiResponses(value = {
            @ApiResponse(
                    responseCode = "200",
                    description = "Barbero eliminado correctamente"
            ),
            @ApiResponse(
                    responseCode = "404",
                    description = "No se encontró el barbero que se desea eliminar",
                    content = @Content
            ),
            @ApiResponse(
                    responseCode = "500",
                    description = "Error interno del servidor",
                    content = @Content
            )
    })
    @DeleteMapping("/{id}")
    public void eliminar(
            @Parameter(
                    description = "Identificador único del barbero que se eliminará",
                    example = "1",
                    required = true
            )
            @PathVariable Long id) {
        barberoService.eliminarBarbero(id);
    }
}

