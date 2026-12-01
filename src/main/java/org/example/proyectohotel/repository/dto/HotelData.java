package org.example.proyectohotel.repository.dto;
import org.example.proyectohotel.domain.entities.Empleado;
import org.example.proyectohotel.domain.entities.Habitacion;
import org.example.proyectohotel.domain.entities.Huesped;

import java.util.ArrayList;

public class HotelData {
    public int id;
    public String nombre;
    public String direccion;
    public String telefono;
    public String correo;
    public ArrayList<Integer> habitacionesIds;
    public ArrayList<Integer> huespedesIds;
}
