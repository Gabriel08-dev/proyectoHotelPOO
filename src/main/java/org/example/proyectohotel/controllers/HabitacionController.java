package org.example.proyectohotel.controllers;

import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.collections.transformation.FilteredList;
import javafx.collections.transformation.SortedList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.*;
import org.example.proyectohotel.domain.entities.Empleado;
import org.example.proyectohotel.domain.entities.Habitacion;
import org.example.proyectohotel.domain.enums.EstadoHabitacion;
import org.example.proyectohotel.services.HabitacionService;
import org.example.proyectohotel.services.ServiceFactory;

import java.net.URL;
import java.util.ResourceBundle;

public class HabitacionController implements Initializable {
    private final ServiceFactory serviceFactory;
    private final AppControllerFactory controllerFactory;
    private final ObservableList<Habitacion> habitaciones = FXCollections.observableArrayList();
    public HabitacionController(ServiceFactory serviceFactory, AppControllerFactory controllerFactory) {
        this.serviceFactory = serviceFactory;
        this.controllerFactory = controllerFactory;
    }
    @FXML
    private ComboBox<EstadoHabitacion> cmbFiltroEstado;

    @FXML
    private TableColumn<Habitacion, String> colEstado;

    @FXML
    private TableColumn<Habitacion, String> colId;

    @FXML
    private TableColumn<Habitacion, String> colNumero;

    @FXML
    private TableColumn<Habitacion, String> colPrecio;

    @FXML
    private TableColumn<Habitacion, String> colTipo;

    @FXML
    private TableColumn<Habitacion, String> colPiso;

    @FXML
    private TableView<Habitacion> tablaHabitaciones;

    @FXML
    private TextField txtBuscar;

    private void cargarDatosHabitaciones() {
        habitaciones.setAll(serviceFactory.getHabitacionService().listar());
    }
    private void configurarColumnas() {
        colEstado.setCellValueFactory(c -> new SimpleStringProperty(String.valueOf(c.getValue().getEstado())));
        colId.setCellValueFactory(c -> new SimpleStringProperty(String.valueOf(c.getValue().getId())));
        colNumero.setCellValueFactory(c -> new SimpleStringProperty(String.valueOf(c.getValue().getNumeroHabitacion())));
        colPrecio.setCellValueFactory(c -> new SimpleStringProperty(String.valueOf(c.getValue().getPrecioNoche())));
        colTipo.setCellValueFactory(c -> new SimpleStringProperty(String.valueOf(c.getValue().getTiposHabitaciones())));
        colPiso.setCellValueFactory(c -> new SimpleStringProperty(String.valueOf(c.getValue().getPiso())));
    }
    private FilteredList<Habitacion> filteredData = new FilteredList<>(habitaciones, p -> true);
    private SortedList<Habitacion> sortedData = new SortedList<>(filteredData);
    private void filtrarData() {
        txtBuscar.textProperty().addListener((obs, oldVal, newVal) ->
                updateFilter(filteredData, txtBuscar.getText(), cmbFiltroEstado.getValue()));
        cmbFiltroEstado.valueProperty().addListener((obs, oldVal, newVal) ->
                updateFilter(filteredData, txtBuscar.getText(), cmbFiltroEstado.getValue()));
    }
    private void updateFilter(FilteredList<Habitacion> filteredData, String txt, EstadoHabitacion estado) {
        filteredData.setPredicate(h -> {
           boolean matchTxt = ((txt == null) || txt.isEmpty()) || String.valueOf(h.getId()).contains(txt.toLowerCase())
                   || String.valueOf(h.getTiposHabitaciones()).toLowerCase().contains(txt.toLowerCase())
                   || String.valueOf(h.getNumeroHabitacion()).toLowerCase().contains(txt.toLowerCase())
                   || String.valueOf(h.getEstado()).toLowerCase().contains(txt.toLowerCase());
           boolean matchCbo = (estado == null) || String.valueOf(h.getEstado()).equalsIgnoreCase(estado.toString());
           return matchCbo && matchTxt;
        });
    }
    @FXML
    void abrirFormularioHabitacion(ActionEvent event) {
        controllerFactory.abrirFormulario("HabitacionForm", "Crear Habitacion", null);
        cargarDatosHabitaciones();
    }

    @FXML
    void editarHabitacion(ActionEvent event) {
        Habitacion habitacionSeleccionada = tablaHabitaciones.getSelectionModel().getSelectedItem();
        if (habitacionSeleccionada == null) {
            controllerFactory.mostrarAlerta(Alert.AlertType.WARNING, "Habitacion Seleccionada", "Porfavor Seleccione una Habitacion");
        } else {
            controllerFactory.abrirFormulario("HabitacionForm", "Editar Habitacion", habitacionSeleccionada);
            cargarDatosHabitaciones();
        }
    }

    @FXML
    void eliminarHabitacion(ActionEvent event) {
        try {
            Habitacion habitacionSeleccionado = tablaHabitaciones.getSelectionModel().getSelectedItem();
            if (habitacionSeleccionado != null) {
                serviceFactory.getHabitacionService().eliminarHabitacion(habitacionSeleccionado.getId());
                cargarDatosHabitaciones();
            } else {
                controllerFactory.mostrarAlerta(Alert.AlertType.WARNING, "Habitacion Seleccionada", "Porfavor Seleccione una Habitacion");
            }
        } catch (Exception e) {
             controllerFactory.mostrarError("Error al Eliminar Habitacion", e.getMessage());
        }
    }
    @Override
    public void initialize(URL location, ResourceBundle resources) {
        cmbFiltroEstado.getItems().addAll(EstadoHabitacion.values());
        cmbFiltroEstado.setValue(null);
        cargarDatosHabitaciones();
        configurarColumnas();
        filtrarData();
        tablaHabitaciones.setItems(sortedData);
    }
}
