package org.example.proyectohotel.services;

import org.example.proyectohotel.domain.entities.*;
import org.example.proyectohotel.domain.enums.EstadoHabitacion;
import org.example.proyectohotel.repository.interfaces.*;
import org.example.proyectohotel.utils.IdGenerator.IdGenerator;

import java.net.IDN;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;

public class EstadiaService {
    private static final double MULTA_POR_NOCHE_EXCEDIDA = 500;
    private final EstadiaRepository estadiaRepository;
    private final ReservacionRepository reservacionRepository;
    private final HabitacionRepository habitacionRepository;
    private final IdGenerator generator;
    public EstadiaService(EstadiaRepository estadiaRepository, ReservacionRepository reservacionRepository,
                          HabitacionRepository habitacionRepository, IdGenerator generator){
        this.estadiaRepository = estadiaRepository;
        this.reservacionRepository = reservacionRepository;
        this.habitacionRepository = habitacionRepository;
        this.generator = generator;
    }
    public Estadia buscarPorId(int id) {
        return estadiaRepository.buscarPorId(id) != null ? estadiaRepository.buscarPorId(id) : null;
    }
    public ArrayList<Estadia> listar() {
        return estadiaRepository.listar();
    }
    public void registrarCheckIn(int habitacionId,
                                 int huespedId, int reservacionId) {
        Reservacion reservacion = reservacionRepository.buscarPorId(reservacionId);
        if (reservacion == null) {
            throw new IllegalArgumentException("Reservacion inexistente");
        }
        if (reservacion.getHotel().getId() != 0 || reservacion.getHabitacion().getId() != habitacionId || reservacion.getHuesped().getId() != huespedId) {
            throw new IllegalArgumentException(
                    "Los datos no coinciden con la reservacion"
            );
        }
        if (reservacion.getHabitacion().getEstado() != EstadoHabitacion.RESERVADA) {
            throw new IllegalStateException("La habitacion no esta reservada");
        }
        for (Estadia existente : estadiaRepository.listar()) {
            if (existente.getReserva() != null && existente.getReserva().getId() == reservacionId) {
                throw new IllegalStateException("Esta reservacion ya tiene una estadia registrada");
            }
        }
        Estadia estadia = new Estadia();
        estadia.setId(generator.generarId());
        estadia.setReserva(reservacion);
        estadia.setHotel(reservacion.getHotel());
        estadia.setHabitacion(reservacion.getHabitacion());
        estadia.setHuesped(reservacion.getHuesped());
        estadia.setCheckIn(LocalDate.now());
        estadiaRepository.guardar(estadia);
        reservacion.getHabitacion().marcarComoOcupada();
        habitacionRepository.actualizar(reservacion.getHabitacion());
    }
    public void registrarCheckOut(int id) {
        Estadia estadia = estadiaRepository.buscarPorId(id);
        if (estadia == null) {
            throw new IllegalArgumentException("Estadia no existente");
        }
        if (estadia.getCheckIn() == null) {
            throw new IllegalStateException("La estadia no tiene check-in");
        }
        if (estadia.getCheckOut() != null) {
            throw new IllegalStateException("La estadia ya tiene check-out");
        }
        LocalDate fechaCheckOut = LocalDate.now();
        if (!fechaCheckOut.isAfter(estadia.getCheckIn())) {
            throw new IllegalStateException("El check-out debe ser posterior al check-in");
        }
        estadia.setCheckOut(fechaCheckOut);
        int totalNoches = (int) ChronoUnit.DAYS.between(estadia.getCheckIn(), fechaCheckOut);
        estadia.setTotalNoches(totalNoches);
        int nochesReservadas = estadia.getReserva().getNochesReservadas();
        boolean excedio = totalNoches > nochesReservadas;
        estadia.setExcedioReserva(excedio);
        if (excedio) {
            int nochesExcedidas = totalNoches - nochesReservadas;
            estadia.setMultas(nochesExcedidas * MULTA_POR_NOCHE_EXCEDIDA);
        } else {
            estadia.setMultas(0);
        }
        estadiaRepository.actualizar(estadia);
        estadia.getHabitacion().marcarComoSucia();
        habitacionRepository.actualizar(estadia.getHabitacion());
    }
}
