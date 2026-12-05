package org.example.proyectohotel.services;
import org.example.proyectohotel.domain.entities.Estadia;
import org.example.proyectohotel.domain.entities.Factura;
import org.example.proyectohotel.repository.interfaces.EstadiaRepository;
import org.example.proyectohotel.repository.interfaces.FacturaRepository;
import org.example.proyectohotel.utils.IdGenerator.IdGenerator;

import java.util.ArrayList;

public class FacturaService {
    private final EstadiaRepository estadiaRepository;
    private final FacturaRepository facturaRepository;
    private final IdGenerator idGenerator;
    public FacturaService(EstadiaRepository estadiaRepository, FacturaRepository facturaRepository, IdGenerator idGenerator) {
        this.estadiaRepository = estadiaRepository;
        this.facturaRepository = facturaRepository;
        this.idGenerator = idGenerator;
    }
    public ArrayList<Factura> listar() {
        return facturaRepository.listar();
    }
    public Factura buscarPorId(int id) {
        return facturaRepository.buscarPorId(id) != null ? facturaRepository.buscarPorId(id) : null;
    }
    public void generarFactura( int idEstadia, String rtn, double descuentos) {
        Factura factura = new Factura();
        Estadia estadia = estadiaRepository.buscarPorId(idEstadia);
        for (Factura existente : facturaRepository.listar()) {
            if (existente.getIdEstadia() == idEstadia) {
                throw new IllegalStateException(
                        "Esta estadia ya tiene una factura"
                );
            }
        }
        if (estadia == null) {
            throw new IllegalArgumentException("Estadia invalida");
        }
        if (estadia.getCheckIn() == null || estadia.getCheckOut() == null) {
            throw new IllegalStateException("La estadia no ha finalizado");
        }
        if (estadia.getTotalNoches() <= 0) {
            throw new IllegalStateException("Total de noches invalido");
        }
        if (estadia.getHabitacion() == null || estadia.getHuesped() == null) {
            throw new IllegalStateException("La estadia no tiene sus relaciones completas");
        }
        factura.setId(idGenerator.generarId());
        if (estadia.getHuesped().getNombre() != null) {
            if (!estadia.getHuesped().getNombre().isEmpty()) {
                factura.setCliente(estadia.getHuesped().getNombre());
            }
        } else {
            throw new IllegalArgumentException("Nombre Invalido");
        }
        if (rtn != null) {
            if (!rtn.isEmpty()) {
                factura.setRtn(rtn);
            } else {
                throw new IllegalArgumentException("Rtn vacio");
            }
        } else {
            throw new IllegalArgumentException("Rtn invalido");
        }
        if (estadia.getCheckIn() != null) {
            factura.setCheckIn(estadia.getCheckIn());
        } else {
            throw new IllegalArgumentException("Check in invalido");
        }
        if (estadia.getCheckOut() != null) {
            factura.setCheckOut(estadia.getCheckOut());
        } else {
            throw new IllegalArgumentException("Check out invalido");
        }
        if (estadia.getTotalNoches() > 0 ){
            factura.setTotalNoches(estadia.getTotalNoches());
        } else {
            throw new IllegalArgumentException("Total de noches invalido");
        }
        if (estadia.getMultas()  >= 0 ) {
            factura.setMultas(estadia.getMultas());
        } else {
            throw new IllegalArgumentException("Multas negativas");
        }
        if (descuentos >= 0) {
            factura.setDescuentos(descuentos);
        } else {
            throw new IllegalArgumentException("Descuentos negativos");
        }
        if (estadia.getHabitacion().getPrecioNoche() > 0) {
            factura.setPrecioNoche(estadia.getHabitacion().getPrecioNoche());
        } else {
            throw new IllegalArgumentException("Precio debe de ser mayor que 0");
        }
        factura.setIdEstadia(idEstadia);
        factura.setSubTotal(factura.calcularSubtotal());
        factura.setImpuestos(factura.calcularImpuestos());
        factura.setTotal(factura.calcularTotal());
        facturaRepository.guardar(factura);
    }
}