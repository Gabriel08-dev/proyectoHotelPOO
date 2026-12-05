package org.example.proyectohotel.domain.entities;
import java.util.UUID;

public abstract class Empleado {
    private int id;
    private String nombre;
    private String correo;
    private Hotel hotel;
    private String telefono;
    private int horasLaborales;
    private double bono;
    private double salarioH;

    public int getId() {return id;}
    public void setId(int id) {this.id = id;}
    public String getNombre() {return nombre;}
    public void setNombre(String nombre) {this.nombre = nombre;}
    public String getCorreo() {return correo;}
    public void setCorreo(String correo) {this.correo = correo;}
    public Hotel getHotel() {return hotel;}
    public void setHotel(Hotel hotel) {this.hotel = hotel;}
    public String getTelefono() {return telefono;}
    public void setTelefono(String telefono) {this.telefono = telefono;}
    public int getHorasLaborales() {return horasLaborales;}
    public void setHorasLaborales(int horasLaborales) {this.horasLaborales = horasLaborales;}
    public double getBono() {return bono;}
    public void setBono(double bono) {this.bono = bono;}
    public double getSalario() {return salarioH;}
    public void setSalario(double salario) {this.salarioH = salario;}

    public double calcularSalario() {
        return salarioH * horasLaborales;
    }
    public abstract double calcularBono();

    public char[] get() {
        return null;
    }
}
