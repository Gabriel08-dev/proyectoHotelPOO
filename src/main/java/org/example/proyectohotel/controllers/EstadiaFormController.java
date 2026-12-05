package org.example.proyectohotel.controllers;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.Node;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.stage.Stage;
import javafx.util.StringConverter;
import org.example.proyectohotel.domain.entities.Estadia;
import org.example.proyectohotel.domain.entities.Reservacion;
import org.example.proyectohotel.services.ServiceFactory;

import java.net.URL;
import java.util.ResourceBundle;

public class EstadiaFormController implements Initializable {
    private final ServiceFactory serviceFactory;
    private final AppControllerFactory controllerFactory;
    public EstadiaFormController(ServiceFactory serviceFactory, AppControllerFactory controllerFactory) {
        this.serviceFactory = serviceFactory;
        this.controllerFactory = controllerFactory;
    }
    @FXML
    private ComboBox<Reservacion> cmbReservacion;

    @FXML
    private Label lblTitulo;

    @FXML
    private Button btnCancelar;

    @FXML
    private Button btnGuardar;

    @FXML
    void cancelar(ActionEvent event) {
        ((Stage) btnCancelar.getScene().getWindow()).close();
    }

    @FXML
    void guardarEstadia(ActionEvent event) {
        try {
            Reservacion reservacion = cmbReservacion.getValue();
            int habitacionId = reservacion.getHabitacion().getId();
            int huespedId = reservacion.getHuesped().getId();
            serviceFactory.getEstadiaService().registrarCheckIn(habitacionId, huespedId, reservacion.getId());
            Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
            stage.close();
        } catch (Exception e) {
            controllerFactory.mostrarError("Error al registrar estadia", e.getMessage());
        }
    }
    private void configurarComboR() {
        for(Reservacion reservacion: serviceFactory.getReservacionService().listar()) {
            cmbReservacion.getItems().add(reservacion);
        }
        cmbReservacion.setConverter(new StringConverter<>() {
            @Override
            public String toString(Reservacion object) {
                return "Reservacion #" + object.getId() + " Habitacion #" + object.getHabitacion().getNumeroHabitacion()
                        + " Huesped: " + object.getHuesped().getNombre();
            }
            @Override
            public Reservacion fromString(String string) {
                return null;
            }
        });
    }

    @Override
    public void initialize(URL location, ResourceBundle resources) {
        configurarComboR();
    }
}
