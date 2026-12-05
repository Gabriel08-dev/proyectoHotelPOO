package org.example.proyectohotel.utils.IdGenerator;

import org.example.proyectohotel.domain.entities.Empleado;
import org.example.proyectohotel.repository.interfaces.EmpleadoRepository;

public class EmpleadoIdGenerator implements IdGenerator{
    private final EmpleadoRepository repository;
    public EmpleadoIdGenerator(EmpleadoRepository empleadoRepository) {
        this.repository = empleadoRepository;
    }
    @Override
    public int generarId() {
        return repository.listar().stream().mapToInt(Empleado::getId).max().orElse(-1) + 1;
    }
}
