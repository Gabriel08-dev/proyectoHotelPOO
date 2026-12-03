package org.example.proyectohotel.services;

import org.example.proyectohotel.domain.entities.*;
import org.example.proyectohotel.repository.interfaces.*;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;

public class EstadiaService {
    private static final double MULTA_POR_NOCHE_EXCEDIDA = 500;
    private final EstadiaRepository estadiaRepository;
    private final HotelRepository hotelRepository;
    private final HuespedRepository huespedRepository;
    private final ReservacionRepository reservacionRepository;
    private final HabitacionRepository habitacionRepository;
    public EstadiaService(EstadiaRepository estadiaRepository, HotelRepository hotelRepository,
                          HuespedRepository huespedRepository, ReservacionRepository reservacionRepository,
                          HabitacionRepository habitacionRepository){
        this.hotelRepository = hotelRepository;
        this.estadiaRepository = estadiaRepository;
        this.huespedRepository = huespedRepository;
        this.reservacionRepository = reservacionRepository;
        this.habitacionRepository = habitacionRepository;
    }
    public Estadia buscarPorId(int id) {
        return estadiaRepository.buscarPorId(id) != null ? estadiaRepository.buscarPorId(id) : null;
    }
    public ArrayList<Estadia> listar() {
        return estadiaRepository.listar();
    }
    public void registrarCheckIn(int id, int hotelId, int habitacionId, int huespedId, int reservacionId){
        Estadia estadia = new Estadia();
        if (id >= 0) {
            estadia.setId(id);
        } else {
            throw new IllegalArgumentException("Id invalido");
        }
        Hotel hotel = hotelRepository.buscarPorId(hotelId);
        if (hotel != null) {
            estadia.setHotel(hotel);
        } else {
            throw new IllegalArgumentException("Hotel invalido");
        }
        Habitacion habitacion = habitacionRepository.buscarPorId(habitacionId);
        if (habitacion != null) {
            estadia.setHabitacion(habitacion);
        } else {
            throw new IllegalArgumentException("Habitacion invalido");
        }
        Huesped huesped = huespedRepository.buscarPorId(huespedId);
        if (huesped != null) {
            estadia.setHuesped(huesped);
        } else {
            throw new IllegalArgumentException("Huesped invalido");
        }
        Reservacion reservacion = reservacionRepository.buscarPorId(reservacionId);
        if (reservacion != null) {
            estadia.setReserva(reservacion);
        } else {
            throw new IllegalArgumentException("Reservacion invalida");
        }
        estadia.setCheckIn(LocalDate.now());
        estadiaRepository.guardar(estadia);
        habitacion.marcarComoOcupada();
        habitacionRepository.actualizar(habitacion);
    }
    public void registrarCheckOut(int id) {
        Estadia estadia = estadiaRepository.buscarPorId(id);
        if (estadia == null) {
            throw new IllegalArgumentException("Estadia no existente");
        }
        estadia.setCheckOut(LocalDate.now());
        estadia.setTotalNoches((int) ChronoUnit.DAYS.between(estadia.getCheckIn(), estadia.getCheckOut()));
        estadia.setExcedioReserva(estadia.getReserva().getNochesReservadas() > estadia.getTotalNoches());
        if (estadia.isExcedioReserva()) {
            int nochesExcedidas = estadia.getTotalNoches() - estadia.getReserva().getNochesReservadas();
            //La Multa corresponde a 500 lps por noche excedida
            estadia.setMultas(nochesExcedidas * MULTA_POR_NOCHE_EXCEDIDA);
        }
        estadiaRepository.actualizar(estadia);
        estadia.getHabitacion().marcarComoSucia();
        habitacionRepository.actualizar(estadia.getHabitacion());
    }
}
