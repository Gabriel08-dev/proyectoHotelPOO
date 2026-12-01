package org.example.proyectohotel.repository.interfaces;

import org.example.proyectohotel.domain.entities.Empleado;

import java.util.ArrayList;

public interface EmpleadoRepository {
    void guardar(Empleado empleado);
    Empleado buscarPorId(int id);
    ArrayList<Empleado> listar();
    void actualizar(Empleado empleado);
    void eliminarPorId(int id);
}
