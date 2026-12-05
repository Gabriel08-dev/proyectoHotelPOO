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
import org.example.proyectohotel.domain.entities.*;
import org.example.proyectohotel.domain.enums.EstadoHabitacion;
import org.example.proyectohotel.domain.enums.TipoEmpleado;
import org.example.proyectohotel.domain.enums.TiposHabitaciones;
import org.example.proyectohotel.services.ServiceFactory;

import java.net.URL;
import java.util.ResourceBundle;

public class HabitacionFormController implements Initializable {
    private final ServiceFactory serviceFactory;
    private final AppControllerFactory controllerFactory;
    private Habitacion habitacionAEditar;
    public HabitacionFormController(ServiceFactory serviceFactory, AppControllerFactory controllerFactory) {
        this.serviceFactory = serviceFactory;
        this.controllerFactory = controllerFactory;
    }
    @FXML
    private TextField txtPiso;

    @FXML
    private TextField txtCantidad;

    @FXML
    private ComboBox<TiposHabitaciones> cmbTipo;

    @FXML
    private Label lblTitulo;

    @FXML
    private TextField txtNumero;

    @FXML
    private TextField txtPrecio;

    @FXML
    private Button btnCancelar;

    @FXML
    private Button btnGuardar;

    @FXML
    void cancelar(ActionEvent event) {
        ((Stage) btnCancelar.getScene().getWindow()).close();
    }

    @FXML
    void guardarHabitacion(ActionEvent event) {
        try {
            int piso = Integer.parseInt(txtPiso.getText());
            int numero = Integer.parseInt(txtNumero.getText());
            double precio = Double.parseDouble(txtPrecio.getText());
            TiposHabitaciones tipoHabitacion = cmbTipo.getValue();
            if (habitacionAEditar != null) {
                serviceFactory.getHabitacionService().actualizarHabitacion(habitacionAEditar.getId(), numero, piso, tipoHabitacion, EstadoHabitacion.DISPONIBLE, precio);
            } else {
                serviceFactory.getHabitacionService().crearHabitacion(numero,piso,tipoHabitacion,precio);
            }
            Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
            stage.close();
        } catch (Exception e) {
            controllerFactory.mostrarError("Error al Crear Habitacion" , e.getMessage());
        }
    }
    public void setHabitacionAEditar(Habitacion h) {
        this.habitacionAEditar = h;
        lblTitulo.setText("Editar Empleado");
        btnGuardar.setText("Actualizar");

        txtNumero.setText(String.valueOf(h.getNumeroHabitacion()));
        txtPiso.setText(String.valueOf(h.getPiso()));
        txtCantidad.setText(String.valueOf(h.getCantidadPersonas()));
        txtPrecio.setText(String.valueOf(h.getPrecioNoche()));
        cmbTipo.setValue(h.getTiposHabitaciones());
    }

    @Override
    public void initialize(URL location, ResourceBundle resources) {
        cmbTipo.getItems().addAll(TiposHabitaciones.values());
        cmbTipo.setValue(null);
    }
}
