package com.barberia.backend.gestionservicios.controller;

import com.barberia.backend.gestionservicios.entity.ServicioEntity;
import com.barberia.backend.gestionservicios.service.ServicioService;
import com.barberia.backend.gestionservicios.service.ServicioService.ServicioParcialRequest;

import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/servicios")
@CrossOrigin(origins = "*")
@Tag(
        name = "Gestión de Servicios",
        description = "API para consultar, registrar, actualizar e inactivar servicios de BarberIA"
)
public class ServicioController {

    private final ServicioService servicioService;

    public ServicioController(ServicioService servicioService) {
        this.servicioService = servicioService;
    }

    // Consultar servicios (RF15)
    @GetMapping
    @Operation(
            summary = "Consultar servicios",
            description = "Permite consultar los servicios registrados y filtrarlos por estado o nombre."
    )
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Servicios consultados correctamente")
    })
    public ResponseEntity<List<ServicioEntity>> listarServicios(

            @Parameter(description = "Filtrar por estado activo o inactivo")
            @RequestParam(required = false) Boolean activo,

            @Parameter(description = "Buscar servicios por nombre")
            @RequestParam(required = false) String nombre) {

        return ResponseEntity.ok(
                servicioService.listarServicios(activo, nombre));
    }

    // Buscar servicio por ID
    @GetMapping("/{id}")
    @Operation(
            summary = "Buscar servicio por ID",
            description = "Permite consultar la información de un servicio mediante su identificador."
    )
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Servicio encontrado")
    })
    public ResponseEntity<ServicioEntity> obtenerServicioPorId(

            @Parameter(description = "Identificador del servicio")
            @PathVariable Long id) {

        return ResponseEntity.ok(
                servicioService.obtenerPorId(id));
    }

    // Registrar servicio (RF14)
    @PostMapping
    @Operation(
            summary = "Registrar servicio",
            description = "Permite registrar un nuevo servicio en BarberIA."
    )
    @ApiResponses({
            @ApiResponse(responseCode = "201", description = "Servicio registrado correctamente")
    })
    public ResponseEntity<ServicioEntity> registrarServicio(
            @RequestBody ServicioEntity servicio) {

        ServicioEntity creado =
                servicioService.crearServicio(servicio);

        return ResponseEntity.status(HttpStatus.CREATED).body(creado);
    }

    // Actualizar servicio (RF16)
    @PutMapping("/{id}")
    @Operation(
            summary = "Actualizar servicio",
            description = "Permite modificar la información de un servicio existente."
    )
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Servicio actualizado correctamente")
    })
    public ResponseEntity<ServicioEntity> actualizarServicio(

            @Parameter(description = "Identificador del servicio")
            @PathVariable Long id,

            @RequestBody ServicioEntity servicio) {

        return ResponseEntity.ok(
                servicioService.actualizarServicio(id, servicio));
    }

    // Inactivar y reactivar servicio (RF17)
    @PatchMapping("/{id}")
    @Operation(
            summary = "Cambiar estado del servicio",
            description = "Permite modificar parcialmente un servicio, por ejemplo, para activarlo o inactivarlo."
    )
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Estado del servicio actualizado correctamente")
    })
    public ResponseEntity<ServicioEntity> actualizarParcialmente(

            @Parameter(description = "Identificador del servicio")
            @PathVariable Long id,

            @RequestBody ServicioParcialRequest cambios) {

        return ResponseEntity.ok(
                servicioService.actualizarParcialmente(id, cambios));
    }

    // Eliminar servicio
    @DeleteMapping("/{id}")
    @Operation(
            summary = "Eliminar servicio",
            description = "Permite eliminar un servicio mediante su identificador."
    )
    @ApiResponses({
            @ApiResponse(responseCode = "204", description = "Servicio eliminado correctamente")
    })
    public ResponseEntity<Void> eliminarServicio(

            @Parameter(description = "Identificador del servicio")
            @PathVariable Long id) {

        servicioService.eliminarServicio(id);

        return ResponseEntity.noContent().build();
    }
}
