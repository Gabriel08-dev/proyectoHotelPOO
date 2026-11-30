package org.example.proyectohotel.domain.entities;

import org.example.proyectohotel.domain.enums.MetodosDePago;
import org.example.proyectohotel.domain.enums.Servicios;
import java.util.ArrayList;

public class Huesped {
    private int id;
    private String nombre;
    private String correo;
    private String telefono;
    private Habitacion habitacionAsignada;
    private ArrayList<Servicios> servicios = new ArrayList<Servicios>();
    private MetodosDePago metodoDePago;
    public int getId() {return id;}
    public void setId(int id) {this.id = id;}
    public String getNombre() {return nombre;}
    public void setNombre(String nombre) {this.nombre = nombre;}
    public String getCorreo() {return correo;}
    public void setCorreo(String correo) {this.correo = correo;}
    public String getTelefono() {return telefono;}
    public void setTelefono(String telefono) {this.telefono = telefono;}
    public Habitacion getHabitacionAsignada() {return habitacionAsignada;}
    public void setHabitacionAsignada(Habitacion habitacionAsignada) {this.habitacionAsignada = habitacionAsignada;}
    public ArrayList<Servicios> getServicios() {return servicios;}
    public void setServicios(ArrayList<Servicios> servicios) {this.servicios = servicios;}
    public MetodosDePago getMetodoDePago() {return metodoDePago;}
    public void setMetodoDePago(MetodosDePago metodoDePago) {this.metodoDePago = metodoDePago;}
    public void requerirServicio(Servicios s) {
        this.servicios.add(s);
    }
    public void eliminarServicio(Servicios s) {
        this.servicios.remove(s);
    }
}
