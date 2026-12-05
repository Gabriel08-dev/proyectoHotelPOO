package org.example.proyectohotel.controllers;

import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.collections.transformation.FilteredList;
import javafx.collections.transformation.SortedList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Alert;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import org.example.proyectohotel.domain.entities.Reservacion;
import org.example.proyectohotel.services.ServiceFactory;

import java.net.URL;
import java.util.ResourceBundle;

public class ReservacionController implements Initializable {
    private final ServiceFactory serviceFactory;
    private final AppControllerFactory controllerFactory;
    public ReservacionController(ServiceFactory serviceFactory, AppControllerFactory controllerFactory) {
        this.serviceFactory = serviceFactory;
        this.controllerFactory = controllerFactory;
    }
    private final ObservableList<Reservacion> reservaciones = FXCollections.observableArrayList();
    @FXML
    private TableColumn<Reservacion, String> colCheckIn;

    @FXML
    private TableColumn<Reservacion, String> colCheckOut;

    @FXML
    private TableColumn<Reservacion, String> colHabitacion;

    @FXML
    private TableColumn<Reservacion, String> colHuesped;

    @FXML
    private TableColumn<Reservacion, String> colId;

    @FXML
    private TableColumn<Reservacion, String> colNoches;

    @FXML
    private TableView<Reservacion> tablaReservaciones;

    @FXML
    private TextField txtBuscar;
    private void cargarDatosReservaciones() {
        reservaciones.setAll(serviceFactory.getReservacionService().listar());
    }
    private void configurarColumnas() {
        colCheckIn.setCellValueFactory(r -> new SimpleStringProperty(String.valueOf(r.getValue().getCheckIn())));
        colId.setCellValueFactory(r -> new SimpleStringProperty(String.valueOf(r.getValue().getId())));
        colCheckOut.setCellValueFactory(r -> new SimpleStringProperty(String.valueOf(r.getValue().getCheckOut())));
        colHabitacion.setCellValueFactory(r -> new SimpleStringProperty(String.valueOf(r.getValue().getHabitacion().getNumeroHabitacion())));
        colHuesped.setCellValueFactory(r -> new SimpleStringProperty(r.getValue().getHuesped().getNombre()));
        colNoches.setCellValueFactory(r -> new SimpleStringProperty(String.valueOf(r.getValue().getNochesReservadas())));
    }
    private FilteredList<Reservacion> filteredData = new FilteredList<>(reservaciones, p -> true);
    private SortedList<Reservacion> sortedData = new SortedList<>(filteredData);
    private void filtrarData() {
        txtBuscar.textProperty().addListener((obs, oldVal, newVal) ->
                updateFilter(filteredData, txtBuscar.getText()));
    }
    private void updateFilter(FilteredList<Reservacion> filteredData, String txt) {
        filteredData.setPredicate(r -> {
            return  ((txt == null) || txt.isEmpty()) || String.valueOf(r.getId()).contains(txt.toLowerCase())
                    || String.valueOf(r.getHuesped().getNombre()).toLowerCase().contains(txt.toLowerCase())
                    || String.valueOf(r.getHabitacion().getNumeroHabitacion()).toLowerCase().contains(txt.toLowerCase())
                    || String.valueOf(r.getCheckOut()).toLowerCase().contains(txt.toLowerCase())
                    || String.valueOf(r.getCheckIn()).toLowerCase().contains(txt.toLowerCase());
        });
    }
    @FXML
    void abrirFormularioReservacion(ActionEvent event) {
        controllerFactory.abrirFormulario("ReservacionForm", "Crear Reservacion", null);
        cargarDatosReservaciones();
    }

    @FXML
    void cancelarReservacion(ActionEvent event) {
        try {
            Reservacion reservacionSeleccionado = tablaReservaciones.getSelectionModel().getSelectedItem();
            if (reservacionSeleccionado != null) {
                serviceFactory.getReservacionService().eliminarReservacion(reservacionSeleccionado.getId());
            } else {
                controllerFactory.mostrarAlerta(Alert.AlertType.WARNING, "Empleado Seleccionado", "Porfavor Seleccione un Empleado");
            }
        } catch (Exception e) {
            controllerFactory.mostrarError("Error al Eliminar Reservaciones", e.getMessage());
        }
    }

    @Override
    public void initialize(URL location, ResourceBundle resources) {
        cargarDatosReservaciones();
        configurarColumnas();
        filtrarData();
        tablaReservaciones.setItems(sortedData);
    }
}
