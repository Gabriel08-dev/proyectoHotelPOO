package org.example.proyectohotel.domain.entities;

import org.example.proyectohotel.domain.enums.TiposHabitaciones;

public class Habitacion {
    private int id;
    private int numeroHabitacion;
    private int piso;
    private TiposHabitaciones tiposHabitaciones;
    private boolean estaLimpia;
    private boolean estaEnMalEstado;
    private boolean estaDisponible;
    private int cantidadPersonas;
    private double precioNoche;

    public int getId() {return id;}
    public void setId(int id) {this.id = id;}
    public int getNumeroHabitacion() {return numeroHabitacion;}
    public void setNumeroHabitacion(int numeroHabitacion) {this.numeroHabitacion = numeroHabitacion;}
    public int getPiso() {return piso;}
    public void setPiso(int piso) {this.piso = piso;}
    public boolean getEstaLimpia() {return estaLimpia;}
    public void setEstaLimpia(boolean estaLimpia) {this.estaLimpia = estaLimpia;}
    public boolean getEstaEnMalEstado() {return estaEnMalEstado;}
    public void setEstaEnMalEstado(boolean estaEnMalEstado) {this.estaEnMalEstado = estaEnMalEstado;}
    public boolean getEstaDisponible() {return estaDisponible;}
    public void setEstaDisponible(boolean estaDisponible) {this.estaDisponible = estaDisponible;}
    public int getCantidadPersonas() {return cantidadPersonas;}
    public void setCantidadPersonas(int cantidadPersonas) {this.cantidadPersonas = cantidadPersonas;}
    public double getPrecioNoche() {return precioNoche;}
    private void setPrecioNoche(double precioNoche) {this.precioNoche = precioNoche;}
    public TiposHabitaciones getTiposHabitaciones() {return tiposHabitaciones;}
    public void setTiposHabitaciones(TiposHabitaciones tiposHabitaciones) {this.tiposHabitaciones = tiposHabitaciones;}
}
