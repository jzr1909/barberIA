package com.barberia.backend.agenda.repository;


import com.barberia.backend.agenda.model.Cita;
import com.barberia.backend.agenda.model.EstadoCita;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

public interface CitaRepository extends JpaRepository<Cita, Long> {

    List<Cita> findByBarberoIdAndFechaAndEstadoNot(Long barberoId, LocalDate fecha, EstadoCita estado);

    @Query("""
        SELECT COUNT(c) > 0 FROM Cita c
        WHERE c.barberoId = :barberoId
          AND c.fecha = :fecha
          AND c.estado <> 'CANCELADA'
          AND (:citaIdExcluir IS NULL OR c.id <> :citaIdExcluir)
          AND c.horaInicio < :horaFin
          AND c.horaFin > :horaInicio
    """)
    boolean existeChoqueHorario(
            @Param("barberoId") Long barberoId,
            @Param("fecha") LocalDate fecha,
            @Param("horaInicio") LocalTime horaInicio,
            @Param("horaFin") LocalTime horaFin,
            @Param("citaIdExcluir") Long citaIdExcluir
    );

    List<Cita> findByClienteIdAndEstadoIn(Long clienteId, List<EstadoCita> estados);

    List<Cita> findByBarberiaIdAndEstadoIn(Long barberiaId, List<EstadoCita> estados);

    List<Cita> findByBarberoIdAndEstadoIn(Long barberoId, List<EstadoCita> estados);

    List<Cita> findByClienteIdOrderByFechaDescHoraInicioDesc(Long clienteId);

    List<Cita> findByBarberiaIdOrderByFechaDescHoraInicioDesc(Long barberiaId);

    List<Cita> findByBarberoIdOrderByFechaDescHoraInicioDesc(Long barberoId);

    List<Cita> findAllByOrderByFechaDescHoraInicioDesc();
}