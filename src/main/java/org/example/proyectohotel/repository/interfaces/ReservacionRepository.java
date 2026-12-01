package org.example.proyectohotel.repository.interfaces;
import org.example.proyectohotel.domain.entities.Reservacion;

import java.util.ArrayList;

public interface ReservacionRepository {
    void guardar(Reservacion reserva);
    Reservacion buscarPorId(int id);
    ArrayList<Reservacion> listar();
    void actualizar(Reservacion reserva);
    void eliminarPorId(int id);
}
