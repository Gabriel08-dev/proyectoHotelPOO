package org.example.proyectohotel.controllers;

import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Label;
import org.example.proyectohotel.domain.entities.Habitacion;
import org.example.proyectohotel.domain.entities.Hotel;
import org.example.proyectohotel.domain.entities.Huesped;
import org.example.proyectohotel.domain.entities.Reservacion;
import org.example.proyectohotel.domain.enums.EstadoHabitacion;
import org.example.proyectohotel.services.ServiceFactory;

import java.net.URL;
import java.util.ArrayList;
import java.util.ResourceBundle;

public class DashboardController implements Initializable {
    private final ServiceFactory serviceFactory;
    public DashboardController(ServiceFactory serviceFactory) {
        this.serviceFactory = serviceFactory;
    }
    @FXML
    private Label lblHabitacionesDisponibles;

    @FXML
    private Label lblHabitacionesOcupadas;

    @FXML
    private Label lblNombreHotel;

    @FXML
    private Label lblTotalHabitaciones;

    @FXML
    private Label lblTotalHuespedes;

    @FXML
    private Label lblTotalReservaciones;

    @Override
    public void initialize(URL location, ResourceBundle resources) {
        cargarDatosHotel();
        cargarDatosHabitaciones();
        cargarDatosHuespedes();
        cargarDatosReservaciones();
    }
    private void cargarDatosHotel() {
        Hotel hotel = serviceFactory.getHotelService().buscarPorId(0);
        if (hotel != null && !hotel.getNombre().isEmpty()) {
            //Como es un sistema que maneja solo un hotel a la vez, su id siempre va a ser 0 al crearlo.
            lblNombreHotel.setText(serviceFactory.getHotelService().buscarPorId(0).getNombre());
        } else {
            lblNombreHotel.setText("Hotel No Configurado.");
        }
    }
    private void cargarDatosHabitaciones() {
        ArrayList<Habitacion> habitaciones = serviceFactory.getHabitacionService().listar();
        if (habitaciones != null) {
            int contadorHabitacion = habitaciones.size();
            int contadorHabitacionesDisponibles = 0;
            int contadorHabitacionesOcupadas = 0;
            for(Habitacion habitacion:habitaciones) {
                if(habitacion.getEstado() == EstadoHabitacion.DISPONIBLE) {
                    contadorHabitacionesDisponibles +=1;
                }
                if(habitacion.getEstado() == EstadoHabitacion.OCUPADA) {
                    contadorHabitacionesOcupadas +=1;
                }
            }
            lblTotalHabitaciones.setText(String.valueOf(contadorHabitacion));
            lblHabitacionesDisponibles.setText(String.valueOf(contadorHabitacionesDisponibles));
            lblHabitacionesOcupadas.setText(String.valueOf(contadorHabitacionesOcupadas));
        } else {
            lblTotalHabitaciones.setText("0");
            lblHabitacionesOcupadas.setText("0");
            lblHabitacionesOcupadas.setText("0");
        }
    }
    private void cargarDatosHuespedes() {
        ArrayList<Huesped> huespedes = serviceFactory.getHuespedService().listar();
        if (huespedes != null) {
            int contadorHuespedes = huespedes.size();
            lblTotalHuespedes.setText(String.valueOf(contadorHuespedes));
        } else {
            lblTotalHuespedes.setText("No Hay Huespedes Registrados.");
        }
    }
    private void cargarDatosReservaciones() {
        ArrayList<Reservacion> reservaciones = serviceFactory.getReservacionService().listar();
        if (reservaciones != null) {
            int contadorReservaciones = reservaciones.size();
            lblTotalReservaciones.setText(String.valueOf(contadorReservaciones));
        } else {
            lblTotalReservaciones.setText("No Hay Reservaciones.");
        }
    }
}
