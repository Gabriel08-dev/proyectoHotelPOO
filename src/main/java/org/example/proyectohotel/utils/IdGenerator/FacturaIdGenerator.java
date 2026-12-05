package org.example.proyectohotel.utils.IdGenerator;

import org.example.proyectohotel.domain.entities.Factura;
import org.example.proyectohotel.repository.interfaces.FacturaRepository;

public class FacturaIdGenerator implements IdGenerator {
    private final FacturaRepository repository;
    public FacturaIdGenerator(FacturaRepository repository) {
        this.repository = repository;
    }
    @Override
    public int generarId() {
        return repository.listar().stream().mapToInt(Factura::getId).max().orElse(-1) + 1;
    }
}
