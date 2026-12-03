package org.example.proyectohotel.domain.entities;

import java.time.LocalDate;

public class Factura {
    private int id;
    private String cliente;
    private String rtn;
    private LocalDate checkIn;
    private LocalDate checkOut;
    private int totalNoches;
    private double multas;
    private double precioNoche;
    private double descuentos;
    private double subTotal;
    private double impuestos;
    private double total;
    private int idEstadia;
    public int getIdEstadia() {return idEstadia;}
    public void setIdEstadia(int idEstadia) {this.idEstadia = idEstadia;}
    public int getId() {return id;}
    public void setId(int id) {this.id = id;}
    public String getCliente() {return cliente;}
    public void setCliente(String cliente) {this.cliente = cliente;}
    public String getRtn() {return rtn;}
    public void setRtn(String rtn) {this.rtn = rtn;}
    public LocalDate getCheckIn() {return checkIn;}
    public void setCheckIn(LocalDate checkIn) {this.checkIn = checkIn;}
    public LocalDate getCheckOut() {return checkOut;}
    public void setCheckOut(LocalDate checkOut) {this.checkOut = checkOut;}
    public int getTotalNoches() {return totalNoches;}
    public void setTotalNoches(int totalNoches) {this.totalNoches = totalNoches;}
    public double getMultas() {return multas;}
    public void setMultas(double multas) {this.multas = multas;}
    public double getPrecioNoche() {return precioNoche;}
    public void setPrecioNoche(double precioNoche) {this.precioNoche = precioNoche;}
    public double getDescuentos() {return descuentos;}
    public void setDescuentos(double descuentos) {this.descuentos = descuentos;}
    public double getSubTotal() {return subTotal;}
    public void setSubTotal(double subTotal) {this.subTotal = subTotal;}
    public double getImpuestos() {return impuestos;}
    public void setImpuestos(double impuestos) {this.impuestos = impuestos;}
    public double getTotal() {return total;}
    public void setTotal(double total) {this.total = total;}
    public double calcularSubtotal() {
        subTotal = precioNoche * totalNoches;
        return subTotal;
    }
    public double calcularImpuestos() {
        impuestos = subTotal * 0.15;
        return impuestos;
    }
    public double calcularTotal() {
        total = subTotal + impuestos + multas - descuentos;
        return total;
    }
}
