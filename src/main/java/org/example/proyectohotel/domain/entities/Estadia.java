package org.example.proyectohotel.domain.entities;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Date;

public class Estadia {
    private int id;
    private Hotel hotel;
    private LocalDate checkIn;
    private LocalDate checkOut;
    private Habitacion habitacion;
    private int totalNoches;
    private boolean excedioReserva;
    private Huesped huesped;
    private Reservacion reserva;
    double multas;
    public int getId() {return id;}
    public void setId(int id) {this.id = id;}
    public Hotel getHotel() {return hotel;}
    public void setHotel(Hotel hotel) {this.hotel = hotel;}
    public LocalDate getCheckIn() {return checkIn;}
    public void setCheckIn(LocalDate checkIn) {this.checkIn = checkIn;}
    public LocalDate getCheckOut() {return checkOut;}
    public void setCheckOut(LocalDate checkOut) {this.checkOut = checkOut;}
    public Habitacion getHabitacion() {return habitacion;}
    public void setHabitacion(Habitacion habitacion) {this.habitacion = habitacion;}
    public int getTotalNoches() {return totalNoches;}
    public void setTotalNoches(int totalNoches) {this.totalNoches = totalNoches;}
    public boolean isExcedioReserva() {return excedioReserva;}
    public void setExcedioReserva(boolean excedioReserva) {this.excedioReserva = excedioReserva;}
    public double getMultas() {return multas;}
    public void setMultas(double multas) {this.multas = multas;}
    public Huesped getHuesped() {return huesped;}
    public void setHuesped(Huesped huesped) {this.huesped = huesped;}
    public Reservacion getReserva() {return reserva;}
    public void setReserva(Reservacion reserva) {this.reserva = reserva;}

}
