package org.example.proyectohotel.repository.mapper;

import org.example.proyectohotel.domain.entities.Estadia;
import org.example.proyectohotel.repository.dto.EstadiaData;
import org.example.proyectohotel.repository.interfaces.HabitacionRepository;
import org.example.proyectohotel.repository.interfaces.HotelRepository;
import org.example.proyectohotel.repository.interfaces.HuespedRepository;
import org.example.proyectohotel.repository.interfaces.ReservacionRepository;

public class EstadiaMapper {
    private final HabitacionRepository habitacionRepository;
    private final HotelRepository hotelRepository;
    private final HuespedRepository huespedRepository;
    private final ReservacionRepository reservacionRepository;
    public EstadiaMapper(HabitacionRepository habitacionRepository,
                         HotelRepository hotelRepository,
                         HuespedRepository huespedRepository,
                         ReservacionRepository reservacionRepository) {
        this.habitacionRepository = habitacionRepository;
        this.hotelRepository = hotelRepository;
        this.huespedRepository = huespedRepository;
        this.reservacionRepository = reservacionRepository;
    }
    public EstadiaData toData(Estadia estadia) {
        EstadiaData est = new EstadiaData();
        est.id = estadia.getId();
        est.totalNoches = estadia.getTotalNoches();
        est.reservaId = estadia.getReserva() != null ? estadia.getReserva().getId() : null;
        est.huespedId = estadia.getHuesped() != null ? estadia.getHuesped().getId() : null;
        est.hotelId = estadia.getHotel() != null ? estadia.getHotel().getId() : null;
        est.habitacionId = estadia.getHabitacion() != null ? estadia.getHabitacion().getId() : null;
        est.excedioReserva = estadia.isExcedioReserva();
        est.checkOut = estadia.getCheckOut();
        est.checkIn = estadia.getCheckIn();
        est.multas = estadia.getMultas();
        return est;
    }
    public Estadia toEntity(EstadiaData est) {
        Estadia estadia = new Estadia();
        estadia.setId(est.id);
        estadia.setTotalNoches(est.totalNoches);
        if (est.reservaId != null) {
            estadia.setReserva(reservacionRepository.buscarPorId(est.reservaId));
        }
        if (est.huespedId != null) {
            estadia.setHuesped(huespedRepository.buscarPorId(est.huespedId));
        }
        if (est.hotelId != null) {
            estadia.setHotel(hotelRepository.buscarPorId(est.hotelId));
        }
        if (est.habitacionId != null) {
            estadia.setHabitacion(habitacionRepository.buscarPorId(est.habitacionId));
        }
        estadia.setMultas(est.multas);
        estadia.setExcedioReserva(est.excedioReserva);
        estadia.setCheckOut(est.checkOut);
        estadia.setCheckIn(est.checkIn);
        return estadia;
    }
}
