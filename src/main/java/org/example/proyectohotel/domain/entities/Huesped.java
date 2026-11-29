package org.example.proyectohotel.domain.entities;

import org.example.proyectohotel.domain.enums.MetodosDePago;
import org.example.proyectohotel.domain.enums.Servicios;
import java.util.ArrayList;
import java.time.LocalDate;

public class Huesped {
    private int id;
    private String nombre;
    private String correo;
    private String telefono;
    private Habitacion habitacionAsignada;
    private ArrayList<Servicios> servicios;
    private MetodosDePago metodoDePago;
}
