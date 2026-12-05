package org.example.proyectohotel.utils.IdGenerator;

import org.example.proyectohotel.domain.entities.Estadia;
import org.example.proyectohotel.repository.interfaces.EstadiaRepository;

public class EstadiaIdGenerator implements IdGenerator {
    private final EstadiaRepository repository;
    public EstadiaIdGenerator(EstadiaRepository repository) {
        this.repository = repository;
    }
    @Override
    public int generarId() {
        return repository.listar().stream().mapToInt(Estadia::getId).max().orElse(-1) + 1;
    }
}
