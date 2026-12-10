
package com.barberia.backend.barberos.service;

import com.barberia.backend.barberos.entity.Barbero;
import com.barberia.backend.barberos.repository.BarberoRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
public class BarberoService {

    private final BarberoRepository barberoRepository;

    public BarberoService(BarberoRepository barberoRepository) {
        this.barberoRepository = barberoRepository;
    }

    // Registrar barbero
    public Barbero guardarBarbero(Barbero barbero) {
        barbero.setId(null);
        return barberoRepository.save(barbero);
    }

    // Buscar barbero por ID
    public Barbero buscarBarbero(Long id) {
        return barberoRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "No se encontró el barbero con ID: " + id
                ));
    }

    // Listar todos los barberos
    public List<Barbero> listarBarberos() {
        return barberoRepository.findAll();
    }

    // Actualizar barbero
    public Barbero actualizarBarbero(Long id, Barbero barbero) {

        if (!barberoRepository.existsById(id)) {
            throw new ResponseStatusException(
                    HttpStatus.NOT_FOUND,
                    "No se encontró el barbero con ID: " + id
            );
        }

        barbero.setId(id);
        return barberoRepository.save(barbero);
    }

    // Eliminar barbero
    public void eliminarBarbero(Long id) {

        if (!barberoRepository.existsById(id)) {
            throw new ResponseStatusException(
                    HttpStatus.NOT_FOUND,
                    "No se encontró el barbero con ID: " + id
            );
        }

        barberoRepository.deleteById(id);
    }
}
