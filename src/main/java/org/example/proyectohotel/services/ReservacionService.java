package org.example.proyectohotel.services;
import org.example.proyectohotel.domain.entities.Habitacion;
import org.example.proyectohotel.domain.entities.Hotel;
import org.example.proyectohotel.domain.entities.Huesped;
import org.example.proyectohotel.domain.entities.Reservacion;
import org.example.proyectohotel.domain.enums.EstadoHabitacion;
import org.example.proyectohotel.repository.interfaces.*;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;

public class ReservacionService {
    private final ReservacionRepository reservacionRepository;
    private final HotelRepository hotelRepository;
    private final HuespedRepository huespedRepository;
    private final HabitacionRepository habitacionRepository;

    public ReservacionService(
            ReservacionRepository reservacionRepository,
            HotelRepository hotelRepository,
            HuespedRepository huespedRepository,
            HabitacionRepository habitacionRepository) {
        this.reservacionRepository = reservacionRepository;
        this.hotelRepository = hotelRepository;
        this.habitacionRepository = habitacionRepository;
        this.huespedRepository = huespedRepository;
    }
    public Reservacion buscarPorId(int id) {
        return reservacionRepository.buscarPorId(id) != null ? reservacionRepository.buscarPorId(id) : null;
    }
    public ArrayList<Reservacion> listar() {
        return reservacionRepository.listar();
    }
    public void crearReservacion(int id, int idHotel, int idHuesped, int idHabitacion, LocalDate checkIn, LocalDate checkOut) {
        Reservacion reservacion = new Reservacion();
        if (id >= 0) {
            reservacion.setId(id);
        } else {
            throw new IllegalArgumentException("Id invalido");
        }
        if (reservacionRepository.buscarPorId(id) != null) {
            throw new IllegalArgumentException("Ya existe una reservacion con ese ID");
        }
        Hotel hotel = hotelRepository.buscarPorId(idHotel);
        Huesped huesped = huespedRepository.buscarPorId(idHuesped);
        Habitacion habitacion = habitacionRepository.buscarPorId(idHabitacion);
        if (habitacion.getEstado() != EstadoHabitacion.DISPONIBLE) {
            throw new IllegalStateException("Habitacion no disponible");
        }
        if(hotel != null) {
            reservacion.setHotel(hotel);
        } else {
            throw new IllegalArgumentException("Hotel No Existente");
        }
        if(huesped != null) {
            reservacion.setHuesped(huesped);
        } else {
            throw new IllegalArgumentException("Huesped No Existente");
        }
        if(habitacion != null) {
            if(habitacion.getEstado() == EstadoHabitacion.DISPONIBLE) {
                reservacion.setHabitacion(habitacion);
            } else {
                throw new IllegalArgumentException("Habitacion No Disponible");
            }
        } else {
            throw new IllegalArgumentException("Habitacion No Existente");
        }
        if(checkIn == null || checkOut == null) {
            throw new IllegalArgumentException("Fechas nulas");
        }
        if(checkOut.isAfter(checkIn)) {
            reservacion.setCheckOut(checkOut);
            reservacion.setCheckIn(checkIn);
        } else {
            throw new IllegalArgumentException("El checkout no puede ser antes que el checkin");
        }
        reservacion.setNochesReservadas((int)ChronoUnit.DAYS.between(checkIn, checkOut));
        reservacionRepository.guardar(reservacion);
        habitacion.marcarComoReservada();
        habitacionRepository.actualizar(habitacion);
    }
    public void eliminarReservacion(int id) {
        Reservacion reservacion = reservacionRepository.buscarPorId(id);
        if (reservacion == null) {
            throw new IllegalArgumentException("Reservacion no existente");
        }
        Habitacion habitacion = reservacion.getHabitacion();
        if (habitacion.getEstado() != EstadoHabitacion.RESERVADA) {
            throw new IllegalStateException(
                    "Solo se pueden eliminar reservaciones que aun no han iniciado"
            );
        }
        reservacionRepository.eliminarPorId(id);
        habitacion.marcarComoDisponible();
        habitacionRepository.actualizar(habitacion);
    }
}
