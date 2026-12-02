package org.example.proyectohotel.services;

import org.example.proyectohotel.domain.entities.Habitacion;
import org.example.proyectohotel.domain.entities.Hotel;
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
    public void crearHotel(int id) {

    }
    public void agregarHabitacion() {

    }
    public void agregarEmpleado() {

    }
}
