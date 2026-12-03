package org.example.proyectohotel.repository.dto;

import java.time.LocalDate;

public class FacturaData {
    public int id;
    public String cliente;
    public String rtn;
    public LocalDate checkIn;
    public LocalDate checkOut;
    public int totalNoches;
    public double multas;
    public double precioNoche;
    public double descuentos;
    public double subTotal;
    public double impuestos;
    public double total;
    public int idEstadia;
}
