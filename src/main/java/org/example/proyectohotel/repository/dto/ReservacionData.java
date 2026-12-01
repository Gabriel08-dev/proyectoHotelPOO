package org.example.proyectohotel.repository.dto;
import java.time.LocalDate;

public class ReservacionData {
    public int id;
    public Integer hotelId;
    public LocalDate checkIn;
    public LocalDate checkOut;
    public int nochesReservadas;
    public Integer habitacionId;
    public Integer huespedId;
}
