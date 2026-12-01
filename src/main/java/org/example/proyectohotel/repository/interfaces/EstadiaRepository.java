package org.example.proyectohotel.repository.interfaces;

import org.example.proyectohotel.domain.entities.Estadia;

import java.util.ArrayList;

public interface EstadiaRepository {
    void guardar(Estadia estadia);
    Estadia buscarPorId(int id);
    ArrayList<Estadia> listar();
    void actualizar(Estadia estadia);
    void eliminarPorId(int id);
}
