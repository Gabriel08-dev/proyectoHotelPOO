package org.example.proyectohotel.services;

import org.example.proyectohotel.domain.entities.Habitacion;
import org.example.proyectohotel.domain.entities.Hotel;
import org.example.proyectohotel.domain.enums.EstadoHabitacion;
import org.example.proyectohotel.domain.enums.TiposHabitaciones;
import org.example.proyectohotel.repository.interfaces.HabitacionRepository;
import org.example.proyectohotel.repository.interfaces.HotelRepository;

import java.util.ArrayList;

public class HabitacionService {
    private final HabitacionRepository habitacionRepository;
    private final HotelRepository hotelRepository;
    public HabitacionService(HabitacionRepository habitacionRepository, HotelRepository hotelRepository) {
        this.habitacionRepository = habitacionRepository;
        this.hotelRepository = hotelRepository;
    }
    public Habitacion buscarPorId(int id) {
        return habitacionRepository.buscarPorId(id) != null ? habitacionRepository.buscarPorId(id) : null;
    }
    public ArrayList<Habitacion> listar() {
        return habitacionRepository.listar();
    }
    public void actualizarHabitacion(int id, int idHotel, int numeroHabitacion,int piso, TiposHabitaciones tipoHabitacion, EstadoHabitacion estado, double precioNoche) {
        Habitacion habitacion = habitacionRepository.buscarPorId(id);
        Hotel hotel = hotelRepository.buscarPorId(idHotel);
        int index = hotel.getHabitaciones().indexOf(habitacion);
        if (hotel == null) {
            throw new IllegalArgumentException("Hotel a referenciar no existente");
        }
        if(numeroHabitacion>=1) {
            habitacion.setNumeroHabitacion(numeroHabitacion);
        } else {
            throw new IllegalArgumentException("Numero de habitacion invalido");
        }
        if (tipoHabitacion != null) {
            habitacion.setTiposHabitaciones(tipoHabitacion);
        } else {
            throw new IllegalArgumentException("Tipo de Habitacion nulo");
        }
        if (estado != null) {
            habitacion.setEstado(estado);
        } else {
            throw new IllegalArgumentException("Estado de Habitacion nulo");
        }
        if (precioNoche > 0) {
            habitacion.setPrecioNoche(precioNoche);
        } else {
            throw new IllegalArgumentException("El precio de noche no puede ser menor o igual a 0");
        }
        if (piso > 0) {
            habitacion.setPiso(piso);
        } else {
            throw new IllegalArgumentException("Numero de piso invalido");
        }
        habitacionRepository.actualizar(habitacion);
        hotel.getHabitaciones().set(index, habitacion);
        hotelRepository.actualizar(hotel);
    }
    public void crearHabitacion(int id, int idHotel, int numeroHabitacion,int piso, TiposHabitaciones tipoHabitacion, EstadoHabitacion estado, double precioNoche){
        Habitacion habitacion = new Habitacion();
        Hotel hotel = hotelRepository.buscarPorId(idHotel);
        if (hotel == null) {
            throw new IllegalArgumentException("Hotel a referenciar no existente");
        }
        if(id >= 0){
            habitacion.setId(id);
        } else {
            throw new IllegalArgumentException("Id invalido");
        }
        if(numeroHabitacion>=1) {
            habitacion.setNumeroHabitacion(numeroHabitacion);
        } else {
            throw new IllegalArgumentException("Numero de habitacion invalido");
        }
        if (tipoHabitacion != null) {
            habitacion.setTiposHabitaciones(tipoHabitacion);
        } else {
            throw new IllegalArgumentException("Tipo de Habitacion nulo");
        }
        if (estado != null) {
            habitacion.setEstado(estado);
        } else {
            throw new IllegalArgumentException("Estado de Habitacion nulo");
        }
        if (precioNoche > 0) {
            habitacion.setPrecioNoche(precioNoche);
        } else {
            throw new IllegalArgumentException("El precio de noche no puede ser menor o igual a 0");
        }
        if (piso > 0) {
            habitacion.setPiso(piso);
        } else {
            throw new IllegalArgumentException("Numero de piso invalido");
        }
        habitacionRepository.guardar(habitacion);
        hotel.getHabitaciones().add(habitacion);
        hotelRepository.actualizar(hotel);
    }
    public void eliminarHabitacion(int id, int idHotel) {
        Habitacion habitacion = habitacionRepository.buscarPorId(id);
        Hotel hotel = hotelRepository.buscarPorId(idHotel);
        int index = hotel.getHabitaciones().indexOf(habitacion);
        if (habitacion != null) {
            habitacionRepository.eliminarPorId(id);
            if (index >= 0) {
                hotel.getHabitaciones().remove(index);
                hotelRepository.actualizar(hotel);
            }
        }
    }
    public void marcarComoDisponible(int id) {
        Habitacion habitacion = habitacionRepository.buscarPorId(id);
        if (habitacion != null) {
            habitacion.marcarComoDisponible();
            habitacionRepository.actualizar(habitacion);
        }
    }
}
