package org.example.proyectohotel.domain.entities;

import org.example.proyectohotel.domain.enums.EstadoHabitacion;
import org.example.proyectohotel.domain.enums.TiposHabitaciones;

public class Habitacion {
    private int id;
    private int numeroHabitacion;
    private int piso;
    private TiposHabitaciones tiposHabitaciones;
    private EstadoHabitacion estado = EstadoHabitacion.DISPONIBLE;
    private int cantidadPersonas;
    private double precioNoche;
    public int getId() {return id;}
    public void setId(int id) {this.id = id;}
    public int getNumeroHabitacion() {return numeroHabitacion;}
    public void setNumeroHabitacion(int numeroHabitacion) {this.numeroHabitacion = numeroHabitacion;}
    public int getPiso() {return piso;}
    public void setPiso(int piso) {this.piso = piso;}
    public int getCantidadPersonas() {return cantidadPersonas;}
    public void setCantidadPersonas(int cantidadPersonas) {this.cantidadPersonas = cantidadPersonas;}
    public double getPrecioNoche() {return precioNoche;}
    public void setPrecioNoche(double precioNoche) {this.precioNoche = precioNoche;}
    public TiposHabitaciones getTiposHabitaciones() {return tiposHabitaciones;}
    public void setTiposHabitaciones(TiposHabitaciones tiposHabitaciones) {this.tiposHabitaciones = tiposHabitaciones;}
    public EstadoHabitacion getEstado() {return estado;}
    public void setEstado(EstadoHabitacion estado) {this.estado = estado;}
    public void marcarComoOcupada() {this.estado = EstadoHabitacion.OCUPADA;}
    public void marcarComoFueraDeServicio() {this.estado = EstadoHabitacion.FUERA_DE_SERVICIO;}
    public void marcarComoSucia() {this.estado = EstadoHabitacion.SUCIA;}
    public void marcarComoDisponible() {this.estado = EstadoHabitacion.DISPONIBLE;}
    public void marcarComoReservada() {this.estado = EstadoHabitacion.RESERVADA;}
}
