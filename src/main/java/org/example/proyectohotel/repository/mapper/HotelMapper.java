package org.example.proyectohotel.repository.mapper;
import org.example.proyectohotel.domain.entities.Empleado;
import org.example.proyectohotel.domain.entities.Habitacion;
import org.example.proyectohotel.domain.entities.Hotel;
import org.example.proyectohotel.domain.entities.Huesped;
import org.example.proyectohotel.repository.dto.HotelData;
import org.example.proyectohotel.repository.interfaces.EmpleadoRepository;
import org.example.proyectohotel.repository.interfaces.HabitacionRepository;
import org.example.proyectohotel.repository.interfaces.HuespedRepository;

import java.util.ArrayList;

public class HotelMapper {
    private final HabitacionRepository habitacionRepository;
    private final HuespedRepository huespedRepository;
    public HotelMapper(HabitacionRepository habitacionRepository,  HuespedRepository huespedRepository) {
        this.habitacionRepository = habitacionRepository;
        this.huespedRepository = huespedRepository;
    }
    public HotelData toData(Hotel hotel) {
        HotelData hd = new HotelData();
        hd.id = hotel.getId();
        hd.nombre = hotel.getNombre();
        hd.correo = hotel.getCorreo();
        hd.direccion = hotel.getDireccion();
        hd.telefono = hotel.getTelefono();
        hd.huespedesIds = new ArrayList<>();
        if(hotel.getHuespedes() != null) {
            for(Huesped huesped: hotel.getHuespedes()) {
                if (huesped != null) {
                    hd.huespedesIds.add(huesped.getId());
                }
            }
        }
        hd.habitacionesIds = new ArrayList<>();
        if(hotel.getHabitaciones() != null) {
            for(Habitacion habitacion: hotel.getHabitaciones()) {
                if (habitacion != null) {
                    hd.habitacionesIds.add(habitacion.getId());
                }
            }
        }
        return hd;
    }
    public Hotel toEntity(HotelData hd) {
        Hotel hotel = new Hotel();
        hotel.setId(hd.id);
        hotel.setCorreo(hd.correo);
        hotel.setDireccion(hd.direccion);
        hotel.setNombre(hd.nombre);
        hotel.setTelefono(hd.telefono);
        if (hd.habitacionesIds != null) {
            ArrayList<Habitacion> habitaciones = new ArrayList<>();
            for (int id: hd.habitacionesIds) {
                Habitacion habitacion = habitacionRepository.buscarPorId(id);
                if (habitacion != null) {
                    habitaciones.add(habitacion);
                }
            }
            hotel.setHabitaciones(habitaciones);
        }
        if (hd.huespedesIds != null) {
            ArrayList<Huesped> huespedes = new ArrayList<>();
            for (int id: hd.huespedesIds) {
                Huesped huesped = huespedRepository.buscarPorId(id);
                if (huesped != null) {
                    huespedes.add(huesped);
                }
            }
            hotel.setHuespedes(huespedes);
        }
        return hotel;
    }
}
