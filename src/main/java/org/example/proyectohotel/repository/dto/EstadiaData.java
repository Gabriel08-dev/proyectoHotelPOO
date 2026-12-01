package org.example.proyectohotel.repository.dto;

import java.time.LocalDate;

public class EstadiaData {
    public int id;
    public Integer hotelId;
    public LocalDate checkIn;
    public LocalDate checkOut;
    public Integer habitacionId;
    public int totalNoches;
    public boolean excedioReserva;
    public Integer huespedId;
    public Integer reservaId;
    public double multas;
}
