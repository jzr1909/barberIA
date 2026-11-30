package com.barberia.backend.controller;

import com.barberia.backend.dto.*;
import com.barberia.backend.model.Cita;
import com.barberia.backend.service.AgendaService;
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
@RequestMapping("/api/backend")
public class AgendaController {

    private final AgendaService agendaService;

    public AgendaController(AgendaService agendaService) {
        this.agendaService = agendaService;
    }

    // GET /api/agenda/citas (consultar todas o filtrar con @RequestParam)
    @GetMapping("/citas")
    public ResponseEntity<List<Cita>> listarCitas(
            @RequestParam(required = false) Long barberiaId,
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

    // GET /api/agenda/disponibilidad?barberoId=1&fecha=2026-12-10&duracion=30
    @GetMapping("/disponibilidad")
    public ResponseEntity<List<LocalTime>> disponibilidad(
            @RequestParam Long barberoId,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate fecha,
            @RequestParam(defaultValue = "30") int duracion
    ) {
        return ResponseEntity.ok(agendaService.obtenerDisponibilidad(barberoId, fecha, duracion));
    }

    // GET /api/agenda/citas/{id} (consultar una con @PathVariable)
    @GetMapping("/citas/{id}")
    public ResponseEntity<?> consultarUna(@PathVariable Long id) {
        try {
            return ResponseEntity.ok(agendaService.buscarPorId(id));
        } catch (NoSuchElementException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(Map.of("error", e.getMessage()));
        }
    }

    // POST /api/agenda/citas (registrar con @RequestBody -> 201 Created)
    @PostMapping("/citas")
    public ResponseEntity<?> registrar(@RequestBody CitaRequestDTO dto) {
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

    // PUT /api/agenda/citas/{id} (actualizar con @PathVariable y @RequestBody)
    @PutMapping("/citas/{id}")
    public ResponseEntity<?> actualizarCita(@PathVariable Long id, @RequestBody ReprogramarCitaDTO dto) {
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

    // PUT /api/agenda/citas/{id}/reprogramar (alias por si ya lo usabas en Postman)
    @PutMapping("/citas/{id}/reprogramar")
    public ResponseEntity<?> reprogramar(@PathVariable Long id, @RequestBody ReprogramarCitaDTO dto) {
        return actualizarCita(id, dto);
    }

    // PATCH /api/agenda/citas/{id}/estado (actualizar parcialmente con @PathVariable y @RequestBody)
    @PatchMapping("/citas/{id}/estado")
    public ResponseEntity<?> cambiarEstado(@PathVariable Long id, @RequestBody CambiarEstadoCitaDTO dto) {
        try {
            return ResponseEntity.ok(agendaService.actualizarEstado(id, dto.getEstado()));
        } catch (NoSuchElementException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(Map.of("error", e.getMessage()));
        }
    }

    // PATCH /api/agenda/citas/{id}/cancelar
    @PatchMapping("/citas/{id}/cancelar")
    public ResponseEntity<?> cancelar(@PathVariable Long id) {
        try {
            return ResponseEntity.ok(agendaService.cancelarCita(id));
        } catch (IllegalStateException e) {
            return ResponseEntity.status(HttpStatus.CONFLICT).body(Map.of("error", e.getMessage()));
        } catch (NoSuchElementException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(Map.of("error", e.getMessage()));
        }
    }

    // GET /api/agenda/citas/activas?usuarioId=1&barberiaId=1&rol=CLIENTE
    @GetMapping("/citas/activas")
    public ResponseEntity<List<Cita>> citasActivas(
            @RequestParam(required = false) Long usuarioId,
            @RequestParam(required = false) Long barberiaId,
            @RequestParam(defaultValue = "CLIENTE") String rol
    ) {
        return ResponseEntity.ok(agendaService.consultarCitasActivas(usuarioId, barberiaId, rol));
    }

    // GET /api/agenda/citas/historial?usuarioId=1&barberiaId=1&rol=ADMIN
    @GetMapping("/citas/historial")
    public ResponseEntity<List<Cita>> historial(
            @RequestParam(required = false) Long usuarioId,
            @RequestParam(required = false) Long barberiaId,
            @RequestParam(defaultValue = "CLIENTE") String rol
    ) {
        return ResponseEntity.ok(agendaService.consultarHistorial(usuarioId, barberiaId, rol));
    }

    // DELETE /api/agenda/citas/{id} (eliminar con @PathVariable -> 204 No Content)
    @DeleteMapping("/citas/{id}")
    public ResponseEntity<?> eliminar(@PathVariable Long id) {
        try {
            agendaService.eliminarCita(id);
            return ResponseEntity.noContent().build();
        } catch (NoSuchElementException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(Map.of("error", e.getMessage()));
        }
    }
}