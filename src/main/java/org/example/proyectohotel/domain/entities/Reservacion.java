package org.example.proyectohotel.domain.entities;

import java.time.LocalDate;

public class Reservacion {
    private int id;
    private Hotel hotel;
    private LocalDate checkIn;
    private LocalDate checkOut;
    private int nochesReservadas;
    private Habitacion habitacion;
    private Huesped huesped;
    public int getId() {return id;}
    public void setId(int id) {this.id = id;}
    public Hotel getHotel() {return hotel;}
    public void setHotel(Hotel hotel) {this.hotel = hotel;}
    public LocalDate getCheckIn() {return checkIn;}
    public void setCheckIn(LocalDate checkIn) {this.checkIn = checkIn;}
    public LocalDate getCheckOut() {return checkOut;}
    public void setCheckOut(LocalDate checkOut) {this.checkOut = checkOut;}
    public int getNochesReservadas() {return nochesReservadas;}
    public void setNochesReservadas(int nochesReservadas) {this.nochesReservadas = nochesReservadas;}
    public Habitacion getHabitacion() {return habitacion;}
    public void setHabitacion(Habitacion habitacion) {this.habitacion = habitacion;}
    public Huesped getHuesped() {return huesped;}
    public void setHuesped(Huesped huesped) {this.huesped = huesped;}
}
