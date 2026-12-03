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
    public void actualizarHabitacion(int id, int idHotel,
                                     int numeroHabitacion, int piso,
                                     TiposHabitaciones tipoHabitacion,
                                     EstadoHabitacion estado,
                                     double precioNoche) {
        Habitacion habitacion = habitacionRepository.buscarPorId(id);
        if (habitacion == null) {
            throw new IllegalArgumentException("Habitacion inexistente");
        }
        Hotel hotel = hotelRepository.buscarPorId(idHotel);
        if (hotel == null) {
            throw new IllegalArgumentException("Hotel inexistente");
        }
        if (numeroHabitacion < 1) {
            throw new IllegalArgumentException("Numero de habitacion invalido");
        }
        if (piso < 0) {
            throw new IllegalArgumentException("Numero de piso invalido");
        }
        if (tipoHabitacion == null || estado == null) {
            throw new IllegalArgumentException("Tipo o estado invalido");
        }
        if (precioNoche <= 0) {
            throw new IllegalArgumentException("Precio por noche invalido");
        }
        habitacion.setNumeroHabitacion(numeroHabitacion);
        habitacion.setPiso(piso);
        habitacion.setTiposHabitaciones(tipoHabitacion);
        habitacion.setEstado(estado);
        habitacion.setPrecioNoche(precioNoche);
        habitacionRepository.actualizar(habitacion);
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
        if (piso >= 0) {
            habitacion.setPiso(piso);
        } else {
            throw new IllegalArgumentException("Numero de piso invalido");
        }
        habitacion.setEstado(EstadoHabitacion.DISPONIBLE);
        habitacionRepository.guardar(habitacion);
        hotel.getHabitaciones().add(habitacion);
        hotelRepository.actualizar(hotel);
    }
    public void eliminarHabitacion(int id, int idHotel) {
        Habitacion habitacion = habitacionRepository.buscarPorId(id);
        if (habitacion == null) {
            throw new IllegalArgumentException("Habitacion inexistente");
        }
        Hotel hotel = hotelRepository.buscarPorId(idHotel);
        if (hotel == null) {
            throw new IllegalArgumentException("Hotel inexistente");
        }
        if (habitacion.getEstado() != EstadoHabitacion.DISPONIBLE) {
            throw new IllegalStateException(
                    "Solo se pueden eliminar habitaciones disponibles"
            );
        }
        habitacionRepository.eliminarPorId(id);
        hotel.getHabitaciones().removeIf(
                h -> h.getId() == habitacion.getId()
        );
        hotelRepository.actualizar(hotel);
    }
    public void marcarComoDisponible(int id) {
        Habitacion habitacion = habitacionRepository.buscarPorId(id);
        if (habitacion != null) {
            habitacion.marcarComoDisponible();
            habitacionRepository.actualizar(habitacion);
        }
    }
}
