package org.example.proyectohotel.utils.IdGenerator;

import org.example.proyectohotel.domain.entities.Habitacion;
import org.example.proyectohotel.repository.interfaces.HabitacionRepository;

public class HabitacionIdGenerator implements IdGenerator{
    private final HabitacionRepository repository;
    public HabitacionIdGenerator(HabitacionRepository repository) {
        this.repository = repository;
    }
    @Override
    public int generarId() {
        return repository.listar().stream().mapToInt(Habitacion::getId).max().orElse(-1) + 1;
    }
}
