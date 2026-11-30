package org.example.proyectohotel.repository.interfaces;
import org.example.proyectohotel.domain.entities.Huesped;
import java.util.ArrayList;

public interface HuespedRepository {
    void guardar(Huesped huesped);
    Huesped buscarPorId(int id);
    ArrayList<Huesped> listar();
    void actualizar(Huesped huesped);
    void eliminarPorId(int id);
}