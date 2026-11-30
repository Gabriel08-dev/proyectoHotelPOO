package org.example.proyectohotel.repository.interfaces;
import org.example.proyectohotel.domain.entities.Habitacion;
import java.util.ArrayList;

public interface HabitacionRepository {
    void guardar(Habitacion habitacion);
    Habitacion buscarPorId(int id);
    ArrayList<Habitacion> listar();
    void actualizar(Habitacion habitacion);
    void eliminarPorId(int id);
}
