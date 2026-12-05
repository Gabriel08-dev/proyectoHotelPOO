package org.example.proyectohotel.controllers;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Parent;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.StackPane;
import org.example.proyectohotel.services.ServiceFactory;

import java.io.IOException;
import java.net.URL;
import java.util.ResourceBundle;

public class MainController implements Initializable {
    private final ServiceFactory serviceFactory;
    private final AppControllerFactory controllerFactory;
    public MainController(ServiceFactory serviceFactory, AppControllerFactory controllerFactory) {
        this.serviceFactory = serviceFactory;
        this.controllerFactory = controllerFactory;
    }
    private void cargarVista(String nombreVista, String titulo) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/org/example/proyectohotel/" +nombreVista+".fxml" ));
            loader.setControllerFactory(controllerFactory);
            Parent vista = loader.load();
            contentArea.getChildren().setAll(vista);
            lblTituloModulo.setText(titulo);
        } catch (IOException e) {
            throw new RuntimeException("Error al cargar vista: " + e);
        }
    }
    @FXML
    private Button btn_dashboard;
    @FXML
    private StackPane contentArea;
    @FXML
    private Label lblTituloModulo;
    @FXML
    private Button btn_empleados;
    @FXML
    private Button btn_habitaciones;
    @FXML
    private Button btn_reservaciones;
    @FXML
    private Button btn_estadias;
    @FXML
    private Button btn_facturas;
    @FXML
    private Button btn_huespedes;

    @FXML
    void mostrarDashboard(ActionEvent event) {
        cargarVista("Dashboard", "Dashboard");
    }
    @FXML
    void mostrarEmpleados(ActionEvent event) {
        cargarVista("EmpleadosView", "Empleados");
    }
    @FXML
    void mostrarEstadias(ActionEvent event) {
        cargarVista("EstadiaView", "Estadias");
    }
    @FXML
    void mostrarHabitaciones(ActionEvent event) {
        cargarVista("HabitacionView", "Habitaciones");
    }
    @FXML
    void mostrarFacturas(ActionEvent event) {
        cargarVista("FacturasView", "Facturas");
    }
    @FXML
    void mostrarReservaciones(ActionEvent event) {
        cargarVista("ReservacionView", "Reservacion");
    }
    @FXML
    void mostrarHuespedes(ActionEvent event) {cargarVista("HuespedView", "Huespedes");}

    @Override
    public void initialize(URL location, ResourceBundle resources) {
        cargarVista("Dashboard", "Dashboard");
    }
}
