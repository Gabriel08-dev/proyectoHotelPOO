package org.example.proyectohotel.repository.mapper;

import org.example.proyectohotel.domain.entities.Reservacion;
import org.example.proyectohotel.repository.dto.ReservacionData;
import org.example.proyectohotel.repository.interfaces.HabitacionRepository;
import org.example.proyectohotel.repository.interfaces.HotelRepository;
import org.example.proyectohotel.repository.interfaces.HuespedRepository;

public class ReservacionMapper {
    private final HotelRepository hotelRepository;
    private final HuespedRepository huespedRepository;
    private final HabitacionRepository habitacionRepository;
    public ReservacionMapper(HotelRepository hotelRepository, HuespedRepository huespedRepository, HabitacionRepository habitacionRepository) {
        this.hotelRepository = hotelRepository;
        this.habitacionRepository = habitacionRepository;
        this.huespedRepository = huespedRepository;
    }
    public ReservacionData toData(Reservacion reservacion) {
        ReservacionData rd = new ReservacionData();
        rd.id = reservacion.getId();
        rd.nochesReservadas = reservacion.getNochesReservadas();
        rd.huespedId = reservacion.getHuesped() != null ? reservacion.getHuesped().getId() : null;
        rd.hotelId = reservacion.getHotel() != null ? reservacion.getHotel().getId() : null;
        rd.habitacionId = reservacion.getHabitacion() != null ? reservacion.getHabitacion().getId() : null;
        rd.checkOut = reservacion.getCheckOut();
        rd.checkIn = reservacion.getCheckIn();
        return rd;
    }
    public Reservacion toEntity(ReservacionData rd) {
        Reservacion reservacion = new Reservacion();
        reservacion.setId(rd.id);
        reservacion.setNochesReservadas(rd.nochesReservadas);
        if(rd.huespedId != null) {
            reservacion.setHuesped(huespedRepository.buscarPorId(rd.huespedId));
        }
        if(rd.hotelId != null) {
            reservacion.setHotel(hotelRepository.buscarPorId(rd.hotelId));
        }
        if(rd.habitacionId != null) {
            reservacion.setHabitacion(habitacionRepository.buscarPorId(rd.habitacionId));
        }
        reservacion.setCheckOut(rd.checkOut);
        reservacion.setCheckIn(rd.checkIn);
        return reservacion;
    }
}
