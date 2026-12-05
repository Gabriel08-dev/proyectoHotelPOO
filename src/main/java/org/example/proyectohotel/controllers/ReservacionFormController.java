package org.example.proyectohotel.controllers;

import javafx.util.StringConverter;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.Node;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.DatePicker;
import javafx.scene.control.Label;
import javafx.stage.Stage;
import org.example.proyectohotel.domain.entities.Habitacion;
import org.example.proyectohotel.domain.entities.Huesped;
import org.example.proyectohotel.domain.enums.EstadoHabitacion;
import org.example.proyectohotel.services.ServiceFactory;

import java.net.URL;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.ResourceBundle;

public class ReservacionFormController implements Initializable {
    private final ServiceFactory serviceFactory;
    private final AppControllerFactory controllerFactory;
    public ReservacionFormController(ServiceFactory serviceFactory, AppControllerFactory controllerFactory) {
        this.serviceFactory = serviceFactory;
        this.controllerFactory = controllerFactory;
    }
    @FXML
    private ComboBox<Habitacion> cmbHabitacion;

    @FXML
    private ComboBox<Huesped> cmbHuesped;

    @FXML
    private Button btnGuardar;

    @FXML
    private Button btnCancelar;

    @FXML
    private DatePicker dpCheckIn;

    @FXML
    private DatePicker dpCheckOut;

    @FXML
    private Label lblTitulo;

    @FXML
    void cancelar(ActionEvent event) {
        ((Stage) btnCancelar.getScene().getWindow()).close();
    }

    @FXML
    void guardarReservacion(ActionEvent event) {
        try {
            int idHuesped = cmbHuesped.getValue().getId();
            int idHabitacion = cmbHabitacion.getValue().getId();
            LocalDate checkIn = dpCheckIn.getValue();
            LocalDate checkOut = dpCheckOut.getValue();
            serviceFactory.getReservacionService().crearReservacion(idHuesped, idHabitacion, checkIn, checkOut);
            Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
            stage.close();
        } catch (Exception e) {
            controllerFactory.mostrarError("Error Al Crear Reservacion", e.getMessage());
        }
    }

    @Override
    public void initialize(URL location, ResourceBundle resources) {
        configurarComboHabitaciones();
        configurarComboHuespedes();
    }
    private void configurarComboHabitaciones() {
        for (Habitacion habitacion : serviceFactory.getHabitacionService().listar()) {
            if (habitacion.getEstado() == EstadoHabitacion.DISPONIBLE) {
                cmbHabitacion.getItems().add(habitacion);
            }
        }
        cmbHabitacion.setConverter(new StringConverter<>() {
            @Override
            public String toString(Habitacion h) {
                if (h == null) return "";
                return "Habitación #" + h.getNumeroHabitacion() + " - " + h.getTiposHabitaciones();
            }

            @Override
            public Habitacion fromString(String string) {
                return null;
            }
        });
    }
    private void configurarComboHuespedes() {
        cmbHuesped.getItems().addAll(serviceFactory.getHuespedService().listar());
        cmbHuesped.setConverter(new StringConverter<>() {
            @Override
            public String toString(Huesped h) {
                if (h == null) return "";
                return h.getId() + " - " + h.getNombre();
            }
            @Override
            public Huesped fromString(String string) {
                return null;
            }
        });
    }
}
