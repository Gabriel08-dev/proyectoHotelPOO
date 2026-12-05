package org.example.proyectohotel.utils.IdGenerator;

import org.example.proyectohotel.domain.entities.Reservacion;
import org.example.proyectohotel.repository.interfaces.ReservacionRepository;

public class ReservacionIdGenerator implements IdGenerator{
    private final ReservacionRepository repository;
    public ReservacionIdGenerator(ReservacionRepository repository) {
        this.repository = repository;
    }
    @Override
    public int generarId() {
        return repository.listar().stream().mapToInt(Reservacion::getId).max().orElse(-1) + 1;
    }
}
