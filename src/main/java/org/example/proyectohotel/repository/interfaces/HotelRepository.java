package org.example.proyectohotel.repository.interfaces;
import org.example.proyectohotel.domain.entities.Hotel;

import java.util.ArrayList;

public interface HotelRepository {
    void guardar(Hotel hotel);
    Hotel buscarPorId(int id);
    ArrayList<Hotel> listar();
    void actualizar(Hotel hotel);
    void eliminarPorId(int id);
}
