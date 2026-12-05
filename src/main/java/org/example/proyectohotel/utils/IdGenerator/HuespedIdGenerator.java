package org.example.proyectohotel.utils.IdGenerator;

import org.example.proyectohotel.domain.entities.Huesped;
import org.example.proyectohotel.repository.interfaces.HuespedRepository;

public class HuespedIdGenerator implements IdGenerator{
    private final HuespedRepository repository;
    public HuespedIdGenerator(HuespedRepository repository) {
        this.repository = repository;
    }
    @Override
    public int generarId() {
        return repository.listar().stream().mapToInt(Huesped::getId).max().orElse(-1) + 1;
    }
}
