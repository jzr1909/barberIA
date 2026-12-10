package com.barberia.backend.agenda.controller;

import com.barberia.backend.agenda.dto.CambiarEstadoCitaDTO;
import com.barberia.backend.agenda.dto.CitaRequestDTO;
import com.barberia.backend.agenda.dto.ReprogramarCitaDTO;
import com.barberia.backend.agenda.model.Cita;
import com.barberia.backend.agenda.service.AgendaService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.ArraySchema;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.ExampleObject;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;

@RestController
@RequestMapping("/api/agenda")
@CrossOrigin(origins = "*")
@Tag(name = "Gestión de Agenda y Reservas",
        description = "Operaciones para administrar las citas de la barbería: disponibilidad, registro, reprogramación, estado, cancelación y consulta")
public class AgendaController {

    private final AgendaService agendaService;

    public AgendaController(AgendaService agendaService) {
        this.agendaService = agendaService;
    }

    @Operation(
            summary = "Consultar citas",
            description = "Lista las citas, de la más reciente a la más antigua. Sin filtros devuelve todas. "
                    + "Con barberiaId filtra por barbería y con clienteId filtra por cliente "
                    + "(si se envían ambos, se aplica barberiaId)."
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200",
                    description = "Lista de citas (vacía si ninguna coincide)",
                    content = @Content(mediaType = "application/json",
                            array = @ArraySchema(schema = @Schema(implementation = Cita.class))))
    })
    @GetMapping("/citas")
    public ResponseEntity<List<Cita>> listarCitas(
            @Parameter(description = "Filtra por identificador de la barbería", example = "1")
            @RequestParam(required = false) Long barberiaId,
            @Parameter(description = "Filtra por identificador del cliente", example = "1")
            @RequestParam(required = false) Long clienteId
    ) {
        if (barberiaId != null) {
            return ResponseEntity.ok(agendaService.consultarHistorial(null, barberiaId, "ADMIN"));
        }
        if (clienteId != null) {
            return ResponseEntity.ok(agendaService.consultarHistorial(clienteId, null, "CLIENTE"));
        }
        return ResponseEntity.ok(agendaService.consultarHistorial(null, null, "ADMIN_GENERAL"));
    }

    @Operation(
            summary = "Consultar disponibilidad",
            description = "Devuelve las horas de inicio libres de un barbero en una fecha, entre las 08:00 y las 20:00, "
                    + "en intervalos de 30 minutos. No incluye las horas que chocan con citas activas ni las que ya pasaron."
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200",
                    description = "Horas de inicio disponibles (puede ser una lista vacía)",
                    content = @Content(mediaType = "application/json",
                            array = @ArraySchema(schema = @Schema(type = "string", example = "08:00:00")))),
            @ApiResponse(responseCode = "400",
                    description = "Falta un parámetro obligatorio o la fecha tiene un formato inválido")
    })
    @GetMapping("/disponibilidad")
    public ResponseEntity<List<LocalTime>> disponibilidad(
            @Parameter(description = "Identificador del barbero", example = "1", required = true)
            @RequestParam Long barberoId,
            @Parameter(description = "Fecha a consultar (yyyy-MM-dd)", example = "2027-01-15", required = true)
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate fecha,
            @Parameter(description = "Duración del servicio en minutos (30 por defecto)", example = "30")
            @RequestParam(defaultValue = "30") int duracion
    ) {
        return ResponseEntity.ok(agendaService.obtenerDisponibilidad(barberoId, fecha, duracion));
    }

    @Operation(
            summary = "Consultar una cita",
            description = "Obtiene los datos de una cita mediante su identificador único."
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200",
                    description = "Cita encontrada correctamente",
                    content = @Content(mediaType = "application/json",
                            schema = @Schema(implementation = Cita.class))),
            @ApiResponse(responseCode = "404",
                    description = "No existe una cita con el identificador indicado")
    })
    @GetMapping("/citas/{id}")
    public ResponseEntity<?> consultarUna(
            @Parameter(description = "Identificador único de la cita", example = "1", required = true)
            @PathVariable Long id) {
        try {
            return ResponseEntity.ok(agendaService.buscarPorId(id));
        } catch (NoSuchElementException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(Map.of("error", e.getMessage()));
        }
    }

    @Operation(
            summary = "Registrar una cita",
            description = "Crea una cita en estado PENDIENTE. Calcula la hora de fin con la duración enviada "
                    + "(30 minutos si no se indica) y valida que esté dentro del horario de atención "
                    + "(08:00 a 20:00) y que el barbero no tenga otra cita en ese horario."
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201",
                    description = "Cita registrada correctamente",
                    content = @Content(mediaType = "application/json",
                            examples = @ExampleObject(value = """
                                    {
                                      "mensaje": "Cita confirmada correctamente",
                                      "cita": {
                                        "id": 1,
                                        "clienteId": 1,
                                        "barberiaId": 1,
                                        "barberoId": 1,
                                        "servicioId": 1,
                                        "fecha": "2027-01-15",
                                        "horaInicio": "10:00:00",
                                        "horaFin": "10:30:00",
                                        "estado": "PENDIENTE",
                                        "notas": "Corte degradado"
                                      }
                                    }
                                    """))),
            @ApiResponse(responseCode = "400",
                    description = "La hora está fuera del horario de atención"),
            @ApiResponse(responseCode = "409",
                    description = "El barbero ya tiene una cita en ese horario")
    })
    @PostMapping("/citas")
    public ResponseEntity<?> registrar(
            @io.swagger.v3.oas.annotations.parameters.RequestBody(
                    description = "Información de la cita que se desea registrar",
                    required = true,
                    content = @Content(schema = @Schema(implementation = CitaRequestDTO.class)))
            @RequestBody CitaRequestDTO dto) {
        try {
            Cita creada = agendaService.crearCita(dto);
            return ResponseEntity.status(HttpStatus.CREATED).body(Map.of(
                    "mensaje", "Cita confirmada correctamente",
                    "cita", creada
            ));
        } catch (IllegalArgumentException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(Map.of("error", e.getMessage()));
        } catch (IllegalStateException e) {
            return ResponseEntity.status(HttpStatus.CONFLICT).body(Map.of("error", e.getMessage()));
        }
    }

    @Operation(
            summary = "Reprogramar una cita (PUT)",
            description = "Cambia la fecha y la hora de una cita conservando su duración. Solo se puede hacer con "
                    + "al menos 2 horas de anticipación y si la cita no está cancelada ni completada."
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200",
                    description = "Cita reprogramada correctamente",
                    content = @Content(mediaType = "application/json",
                            schema = @Schema(implementation = Cita.class))),
            @ApiResponse(responseCode = "400",
                    description = "La nueva hora está fuera del horario de atención"),
            @ApiResponse(responseCode = "404", description = "Cita no encontrada"),
            @ApiResponse(responseCode = "409",
                    description = "Nuevo horario ocupado, cita en estado no modificable o sin 2 horas de anticipación")
    })
    @PutMapping("/citas/{id}")
    public ResponseEntity<?> actualizarCita(
            @Parameter(description = "Identificador único de la cita", example = "1", required = true)
            @PathVariable Long id,
            @io.swagger.v3.oas.annotations.parameters.RequestBody(
                    description = "Nueva fecha y nueva hora de inicio",
                    required = true,
                    content = @Content(schema = @Schema(implementation = ReprogramarCitaDTO.class)))
            @RequestBody ReprogramarCitaDTO dto) {
        try {
            return ResponseEntity.ok(agendaService.reprogramarCita(id, dto));
        } catch (NoSuchElementException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(Map.of("error", e.getMessage()));
        } catch (IllegalArgumentException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(Map.of("error", e.getMessage()));
        } catch (IllegalStateException e) {
            return ResponseEntity.status(HttpStatus.CONFLICT).body(Map.of("error", e.getMessage()));
        }
    }

    // Alias de la reprogramación: se oculta de Swagger para no duplicar la operación
    @Operation(hidden = true)
    @PutMapping("/citas/{id}/reprogramar")
    public ResponseEntity<?> reprogramar(@PathVariable Long id, @RequestBody ReprogramarCitaDTO dto) {
        return actualizarCita(id, dto);
    }

    @Operation(
            summary = "Cambiar el estado de una cita (PATCH)",
            description = "Actualiza únicamente el estado de la cita (PENDIENTE, CONFIRMADA, CANCELADA o COMPLETADA)."
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200",
                    description = "Estado actualizado correctamente",
                    content = @Content(mediaType = "application/json",
                            schema = @Schema(implementation = Cita.class))),
            @ApiResponse(responseCode = "400",
                    description = "Cuerpo inválido, por ejemplo un estado que no existe"),
            @ApiResponse(responseCode = "404", description = "Cita no encontrada")
    })
    @PatchMapping("/citas/{id}/estado")
    public ResponseEntity<?> cambiarEstado(
            @Parameter(description = "Identificador único de la cita", example = "1", required = true)
            @PathVariable Long id,
            @io.swagger.v3.oas.annotations.parameters.RequestBody(
                    description = "Nuevo estado de la cita",
                    required = true,
                    content = @Content(schema = @Schema(implementation = CambiarEstadoCitaDTO.class)))
            @RequestBody CambiarEstadoCitaDTO dto) {
        try {
            return ResponseEntity.ok(agendaService.actualizarEstado(id, dto.getEstado()));
        } catch (NoSuchElementException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(Map.of("error", e.getMessage()));
        }
    }

    @Operation(
            summary = "Cancelar una cita",
            description = "Cambia el estado de la cita a CANCELADA y libera el horario. Requiere al menos "
                    + "2 horas de anticipación y que la cita no esté ya cancelada ni completada."
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200",
                    description = "Cita cancelada correctamente",
                    content = @Content(mediaType = "application/json",
                            schema = @Schema(implementation = Cita.class))),
            @ApiResponse(responseCode = "404", description = "Cita no encontrada"),
            @ApiResponse(responseCode = "409",
                    description = "La cita ya está cancelada o completada, o falta menos de 2 horas")
    })
    @PatchMapping("/citas/{id}/cancelar")
    public ResponseEntity<?> cancelar(
            @Parameter(description = "Identificador único de la cita", example = "1", required = true)
            @PathVariable Long id) {
        try {
            return ResponseEntity.ok(agendaService.cancelarCita(id));
        } catch (IllegalStateException e) {
            return ResponseEntity.status(HttpStatus.CONFLICT).body(Map.of("error", e.getMessage()));
        } catch (NoSuchElementException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(Map.of("error", e.getMessage()));
        }
    }

    @Operation(
            summary = "Consultar citas activas",
            description = "Lista las citas en estado PENDIENTE o CONFIRMADA. Según el rol: ADMIN filtra por barbería, "
                    + "BARBERO por el id del barbero (usuarioId) y CLIENTE por el id del cliente (usuarioId)."
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200",
                    description = "Lista de citas activas",
                    content = @Content(mediaType = "application/json",
                            array = @ArraySchema(schema = @Schema(implementation = Cita.class))))
    })
    @GetMapping("/citas/activas")
    public ResponseEntity<List<Cita>> citasActivas(
            @Parameter(description = "Identificador del cliente o del barbero, según el rol", example = "1")
            @RequestParam(required = false) Long usuarioId,
            @Parameter(description = "Identificador de la barbería (para el rol ADMIN)", example = "1")
            @RequestParam(required = false) Long barberiaId,
            @Parameter(description = "Rol que consulta: CLIENTE, BARBERO o ADMIN", example = "CLIENTE")
            @RequestParam(defaultValue = "CLIENTE") String rol
    ) {
        return ResponseEntity.ok(agendaService.consultarCitasActivas(usuarioId, barberiaId, rol));
    }

    @Operation(
            summary = "Consultar el historial de citas",
            description = "Lista todas las citas, de cualquier estado, de la más reciente a la más antigua. "
                    + "Según el rol: ADMIN filtra por barbería, BARBERO y CLIENTE por el id de usuario."
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200",
                    description = "Historial de citas",
                    content = @Content(mediaType = "application/json",
                            array = @ArraySchema(schema = @Schema(implementation = Cita.class))))
    })
    @GetMapping("/citas/historial")
    public ResponseEntity<List<Cita>> historial(
            @Parameter(description = "Identificador del cliente o del barbero, según el rol", example = "1")
            @RequestParam(required = false) Long usuarioId,
            @Parameter(description = "Identificador de la barbería (para el rol ADMIN)", example = "1")
            @RequestParam(required = false) Long barberiaId,
            @Parameter(description = "Rol que consulta: CLIENTE, BARBERO o ADMIN", example = "CLIENTE")
            @RequestParam(defaultValue = "CLIENTE") String rol
    ) {
        return ResponseEntity.ok(agendaService.consultarHistorial(usuarioId, barberiaId, rol));
    }

    @Operation(
            summary = "Eliminar una cita",
            description = "Elimina la cita de la base de datos. A diferencia de cancelar, esta operación borra el registro."
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "204", description = "Cita eliminada correctamente"),
            @ApiResponse(responseCode = "404", description = "Cita no encontrada")
    })
    @DeleteMapping("/citas/{id}")
    public ResponseEntity<?> eliminar(
            @Parameter(description = "Identificador único de la cita", example = "1", required = true)
            @PathVariable Long id) {
        try {
            agendaService.eliminarCita(id);
            return ResponseEntity.noContent().build();
        } catch (NoSuchElementException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(Map.of("error", e.getMessage()));
        }
    }
}