package com.barberia.backend.agenda.service;

import com.barberia.backend.agenda.dto.CitaRequestDTO;
import com.barberia.backend.agenda.dto.ReprogramarCitaDTO;
import com.barberia.backend.agenda.model.Cita;
import com.barberia.backend.agenda.model.EstadoCita;
import com.barberia.backend.agenda.repository.CitaRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.*;
import java.util.*;

@Service
public class AgendaService {

    private static final LocalTime HORA_APERTURA = LocalTime.of(8, 0);
    private static final LocalTime HORA_CIERRE = LocalTime.of(20, 0);
    private static final int INTERVALO_MINUTOS = 30;
    private static final int HORAS_MINIMAS_ANTICIPACION = 2;

    private final CitaRepository citaRepository;

    public AgendaService(CitaRepository citaRepository) {
        this.citaRepository = citaRepository;
    }

    public List<LocalTime> obtenerDisponibilidad(Long barberoId, LocalDate fecha, int duracionMinutos) {
        List<Cita> citasOcupadas = citaRepository.findByBarberoIdAndFechaAndEstadoNot(
                barberoId, fecha, EstadoCita.CANCELADA
        );

        List<LocalTime> disponibles = new ArrayList<>();
        LocalTime cursor = HORA_APERTURA;

        while (!cursor.plusMinutes(duracionMinutos).isAfter(HORA_CIERRE)) {
            LocalTime finSlot = cursor.plusMinutes(duracionMinutos);
            boolean choca = false;

            for (Cita c : citasOcupadas) {
                if (cursor.isBefore(c.getHoraFin()) && finSlot.isAfter(c.getHoraInicio())) {
                    choca = true;
                    break;
                }
            }

            boolean yaPaso = fecha.equals(LocalDate.now()) && cursor.isBefore(LocalTime.now());
            if (!choca && !yaPaso) {
                disponibles.add(cursor);
            }
            cursor = cursor.plusMinutes(INTERVALO_MINUTOS);
        }
        return disponibles;
    }

    @Transactional
    public Cita crearCita(CitaRequestDTO dto) {
        int duracion = (dto.getDuracionMinutos() != null && dto.getDuracionMinutos() > 0)
                ? dto.getDuracionMinutos() : INTERVALO_MINUTOS;

        LocalTime horaFin = dto.getHoraInicio().plusMinutes(duracion);
        validarHorarioDentroJornada(dto.getHoraInicio(), horaFin);

        boolean ocupado = citaRepository.existeChoqueHorario(
                dto.getBarberoId(), dto.getFecha(), dto.getHoraInicio(), horaFin, null
        );
        if (ocupado) {
            throw new IllegalStateException("El horario seleccionado ya está ocupado para ese barbero.");
        }

        Cita cita = new Cita();
        cita.setClienteId(dto.getClienteId());
        cita.setBarberiaId(dto.getBarberiaId());
        cita.setBarberoId(dto.getBarberoId());
        cita.setServicioId(dto.getServicioId());
        cita.setFecha(dto.getFecha());
        cita.setHoraInicio(dto.getHoraInicio());
        cita.setHoraFin(horaFin);
        cita.setEstado(EstadoCita.PENDIENTE);
        cita.setNotas(dto.getNotas());

        return citaRepository.save(cita);
    }

    @Transactional
    public Cita reprogramarCita(Long citaId, ReprogramarCitaDTO dto) {
        Cita cita = buscarPorId(citaId);
        validarPoliticaTiempo(cita, "reprogramar");

        long minutosDuracion = Duration.between(cita.getHoraInicio(), cita.getHoraFin()).toMinutes();
        if (minutosDuracion <= 0) minutosDuracion = INTERVALO_MINUTOS;

        LocalTime nuevaHoraFin = dto.getNuevaHoraInicio().plusMinutes(minutosDuracion);
        validarHorarioDentroJornada(dto.getNuevaHoraInicio(), nuevaHoraFin);

        boolean ocupado = citaRepository.existeChoqueHorario(
                cita.getBarberoId(), dto.getNuevaFecha(), dto.getNuevaHoraInicio(), nuevaHoraFin, cita.getId()
        );
        if (ocupado) {
            throw new IllegalStateException("El nuevo horario no está disponible.");
        }

        cita.setFecha(dto.getNuevaFecha());
        cita.setHoraInicio(dto.getNuevaHoraInicio());
        cita.setHoraFin(nuevaHoraFin);
        return citaRepository.save(cita);
    }

    @Transactional
    public Cita cancelarCita(Long citaId) {
        Cita cita = buscarPorId(citaId);
        validarPoliticaTiempo(cita, "cancelar");
        cita.setEstado(EstadoCita.CANCELADA);
        return citaRepository.save(cita);
    }

    public List<Cita> consultarCitasActivas(Long usuarioId, Long barberiaId, String rol) {
        List<EstadoCita> activos = List.of(EstadoCita.PENDIENTE, EstadoCita.CONFIRMADA);
        return switch (rol.toUpperCase()) {
            case "ADMIN" -> citaRepository.findByBarberiaIdAndEstadoIn(barberiaId, activos);
            case "BARBERO" -> citaRepository.findByBarberoIdAndEstadoIn(usuarioId, activos);
            default -> citaRepository.findByClienteIdAndEstadoIn(usuarioId, activos);
        };
    }

    public List<Cita> consultarHistorial(Long usuarioId, Long barberiaId, String rol) {
        return switch (rol.toUpperCase()) {
            case "ADMIN_GENERAL" -> citaRepository.findAllByOrderByFechaDescHoraInicioDesc();
            case "ADMIN" -> citaRepository.findByBarberiaIdOrderByFechaDescHoraInicioDesc(barberiaId);
            case "BARBERO" -> citaRepository.findByBarberoIdOrderByFechaDescHoraInicioDesc(usuarioId);
            default -> citaRepository.findByClienteIdOrderByFechaDescHoraInicioDesc(usuarioId);
        };
    }

    public Cita buscarPorId(Long id) {
        return citaRepository.findById(id)
                .orElseThrow(() -> new NoSuchElementException("Cita no encontrada con ID: " + id));
    }

    @Transactional
    public Cita actualizarEstado(Long citaId, EstadoCita nuevoEstado) {
        Cita cita = buscarPorId(citaId);
        cita.setEstado(nuevoEstado);
        return citaRepository.save(cita);
    }

    @Transactional
    public void eliminarCita(Long id) {
        Cita cita = buscarPorId(id);
        citaRepository.delete(cita);
    }

    private void validarHorarioDentroJornada(LocalTime inicio, LocalTime fin) {
        if (inicio.isBefore(HORA_APERTURA) || fin.isAfter(HORA_CIERRE) || !fin.isAfter(inicio)) {
            throw new IllegalArgumentException("La hora está fuera del horario de atención de la barbería.");
        }
    }

    private void validarPoliticaTiempo(Cita cita, String accion) {
        if (cita.getEstado() == EstadoCita.CANCELADA || cita.getEstado() == EstadoCita.COMPLETADA) {
            throw new IllegalStateException("No se puede " + accion + " una cita en estado " + cita.getEstado());
        }
        LocalDateTime fechaHoraCita = LocalDateTime.of(cita.getFecha(), cita.getHoraInicio());
        if (LocalDateTime.now().plusHours(HORAS_MINIMAS_ANTICIPACION).isAfter(fechaHoraCita)) {
            throw new IllegalStateException("Debe " + accion + " con al menos " + HORAS_MINIMAS_ANTICIPACION + " horas de anticipación.");
        }
    }
}