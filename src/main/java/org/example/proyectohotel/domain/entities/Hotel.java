package org.example.proyectohotel.domain.entities;
import java.util.ArrayList;

public class Hotel {
    private int id;
    private String nombre;
    private String direccion;
    private String telefono;
    private String correo;
    private ArrayList<Empleado> empleados = new ArrayList<Empleado>();
    private ArrayList<Habitacion> habitaciones = new ArrayList<Habitacion>();
    private ArrayList<Huesped> huespedes = new ArrayList<Huesped>();
    public int getId() {return id;}
    public String getNombre() {return nombre;}
    public String getDireccion() {return direccion;}
    public String getTelefono() {return telefono;}
    public String getCorreo() {return correo;}
    public ArrayList<Empleado> getEmpleados() {return empleados;}
    public void agregarEmpleado(Empleado e) {empleados.add(e);}
    public void setId(int id) {this.id = id;}
    public void setNombre(String nombre) {this.nombre = nombre;}
    public void setDireccion(String direccion) {this.direccion = direccion;}
    public void setTelefono(String telefono) {this.telefono = telefono;}
    public void setCorreo(String correo) {this.correo = correo;}
    public ArrayList<Habitacion> getHabitaciones() {return habitaciones;}
    public void agregarHabitacion(Habitacion h) {habitaciones.add(h);}
    public ArrayList<Huesped> getHuespedes() {return huespedes;}
    public void agregarHuesped(Huesped huesped) {huespedes.add(huesped);}
    public void setEmpleados(ArrayList<Empleado> empleados) {this.empleados = empleados;}
    public void setHabitaciones(ArrayList<Habitacion> habitaciones) {this.habitaciones = habitaciones;}
    public void setHuespedes(ArrayList<Huesped> huespedes) {this.huespedes = huespedes;}
}
