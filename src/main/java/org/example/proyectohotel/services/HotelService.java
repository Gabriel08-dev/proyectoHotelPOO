package org.example.proyectohotel.services;

import org.example.proyectohotel.domain.entities.Habitacion;
import org.example.proyectohotel.domain.entities.Hotel;
import org.example.proyectohotel.domain.entities.Huesped;
import org.example.proyectohotel.domain.entities.Empleado;
import org.example.proyectohotel.repository.interfaces.EmpleadoRepository;
import org.example.proyectohotel.repository.interfaces.HabitacionRepository;
import org.example.proyectohotel.repository.interfaces.HotelRepository;
import org.example.proyectohotel.repository.interfaces.HuespedRepository;

import java.util.ArrayList;

public class HotelService {
    private final HotelRepository hotelRepository;
    private final HuespedRepository huespedRepository;
    private final HabitacionRepository habitacionRepository;
    private final EmpleadoRepository empleadoRepository;
    public HotelService(HotelRepository hotelRepository, HuespedRepository huespedRepository,
                        HabitacionRepository habitacionRepository, EmpleadoRepository empleadoRepository) {
        this.hotelRepository = hotelRepository;
        this.empleadoRepository = empleadoRepository;
        this.huespedRepository = huespedRepository;
        this.habitacionRepository = habitacionRepository;
    }
    public ArrayList<Hotel> listar() {
        return hotelRepository.listar();
    }
    public Hotel buscarPorId(int id) {
        return hotelRepository.buscarPorId(id) != null ? hotelRepository.buscarPorId(id) : null;
    }
    public void crearHotel(int id, String nombre, String correo, String telefono, String direccion) {
        Hotel hotel = new Hotel();
        ArrayList<Habitacion> habitaciones = habitacionRepository.listar();
        if (habitaciones != null) {
            hotel.setHabitaciones(habitaciones);
        } else {
            throw new IllegalArgumentException("Habitaciones nulas");
        }
        if (id >= 0) {
            hotel.setId(id);
        } else {
            throw new IllegalArgumentException("Id invalido");
        }
        ArrayList<Huesped> huespedes = huespedRepository.listar();
        if (huespedes != null) {
            hotel.setHuespedes(huespedes);
        } else {
            throw new IllegalArgumentException("Huespedes nulos");
        }
        ArrayList<Empleado> empleados = empleadoRepository.listar();
        ArrayList<Empleado> empleadoDelHotel = new ArrayList<>();
        if (empleados != null) {
            for (Empleado empleado : empleados) {
                if (empleado.getHotel().getId() == hotel.getId()) {
                    empleadoDelHotel.add(empleado);
                }
            }
            hotel.setEmpleados(empleadoDelHotel);
        } else {
            throw new IllegalArgumentException("Huespedes nulos");
        }
        if (nombre != null) {
            if (!nombre.isEmpty()) {
                hotel.setNombre(nombre);
            } else {
                throw new IllegalArgumentException("Nombre vacio");
            }
        } else {
            throw new IllegalArgumentException("Nombre invalido");
        }
        if (correo != null) {
            if (!correo.isEmpty()) {
                hotel.setCorreo(correo);
            } else {
                throw new IllegalArgumentException("Correo vacio");
            }
        } else {
            throw new IllegalArgumentException("Correo invalido");
        }
        if (telefono != null) {
            if (!telefono.isEmpty()) {
                hotel.setTelefono(telefono);
            } else {
                throw new IllegalArgumentException("Telefono vacio");
            }
        } else {
            throw new IllegalArgumentException("Telefono invalido");
        }
        if (direccion != null) {
            if (!direccion.isEmpty()) {
                hotel.setDireccion(direccion);
            } else {
                throw new IllegalArgumentException("Direccion vacia");
            }
        } else {
            throw new IllegalArgumentException("Direccion invalida");
        }
        hotelRepository.guardar(hotel);
    }
    public void eliminarHotel(int id) {
        Hotel hotel = hotelRepository.buscarPorId(id);
        if (hotel == null) {
            throw new IllegalArgumentException("Hotel no encontrado");
        }
        if (!hotel.getHabitaciones().isEmpty() || !hotel.getHuespedes().isEmpty()) {
            throw new IllegalStateException(
                    "No se puede eliminar un hotel que tiene habitaciones o huéspedes"
            );
        }
        for (Empleado empleado : empleadoRepository.listar()) {
            if (empleado.getHotel() != null && empleado.getHotel().getId() == id) {
                throw new IllegalStateException(
                        "No se puede eliminar un hotel que tiene empleados"
                );
            }
        }
        hotelRepository.eliminarPorId(id);
    }
}
