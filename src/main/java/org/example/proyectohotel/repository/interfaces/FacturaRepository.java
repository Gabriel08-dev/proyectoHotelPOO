package org.example.proyectohotel.repository.interfaces;

import org.example.proyectohotel.domain.entities.Factura;

import java.util.ArrayList;

public interface FacturaRepository {
    void guardar(Factura factura);
    Factura buscarPorId(int id);
    ArrayList<Factura> listar();
    void actualizar(Factura factura);
    void eliminarPorId(int id);
}
