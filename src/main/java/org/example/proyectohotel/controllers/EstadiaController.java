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
import org.example.proyectohotel.domain.entities.Estadia;
import org.example.proyectohotel.domain.entities.Huesped;
import org.example.proyectohotel.domain.enums.Servicios;
import org.example.proyectohotel.services.ServiceFactory;

import java.net.URL;
import java.util.ResourceBundle;
import java.util.stream.Collectors;

public class EstadiaController implements Initializable {
    private final ServiceFactory serviceFactory;
    private final AppControllerFactory controllerFactory;
    public EstadiaController(ServiceFactory serviceFactory, AppControllerFactory controllerFactory) {
        this.serviceFactory = serviceFactory;
        this.controllerFactory = controllerFactory;
    }
    private final ObservableList<Estadia> estadias = FXCollections.observableArrayList();
    @FXML
    private TableColumn<Estadia, String> colFechaCheckIn;

    @FXML
    private TableColumn<Estadia, String> colFechaCheckOut;

    @FXML
    private TableColumn<Estadia, String> colHabitacion;

    @FXML
    private TableColumn<Estadia, String> colHuesped;

    @FXML
    private TableColumn<Estadia, String> colId;

    @FXML
    private TableColumn<Estadia, String> colTotal;

    @FXML
    private TableView<Estadia> tablaEstadias;

    @FXML
    public TextField txtBuscar;

    private void cargarDatosEstadias() {
        estadias.setAll(serviceFactory.getEstadiaService().listar());
    }
    private void configurarColumnas() {
        colFechaCheckIn.setCellValueFactory(e -> new SimpleStringProperty(String.valueOf(e.getValue().getCheckIn())));
        colId.setCellValueFactory(e -> new SimpleStringProperty(String.valueOf(e.getValue().getId())));
        colFechaCheckOut.setCellValueFactory(e -> new SimpleStringProperty(String.valueOf(e.getValue().getCheckOut())));
        colHabitacion.setCellValueFactory(e -> new SimpleStringProperty(String.valueOf(e.getValue().getHabitacion().getNumeroHabitacion())));
        colHuesped.setCellValueFactory(e -> new SimpleStringProperty(e.getValue().getHuesped().getNombre()));
        colTotal.setCellValueFactory(e -> new SimpleStringProperty(String.valueOf(e.getValue().getTotalNoches())));
    }
    private final FilteredList<Estadia> filteredData = new FilteredList<>(estadias, p -> true);
    private final SortedList<Estadia> sortedData = new SortedList<>(filteredData);
    private void filtrarData() {
        txtBuscar.textProperty().addListener((obs, oldVal, newVal) ->
                updateFilter(filteredData, txtBuscar.getText()));
    }
    private void updateFilter(FilteredList<Estadia> filteredData, String txt) {
        filteredData.setPredicate(e -> {
            return  ((txt == null) || txt.isEmpty()) || String.valueOf(e.getId()).contains(txt.toLowerCase())
                    || String.valueOf(e.getHuesped().getNombre()).toLowerCase().contains(txt.toLowerCase())
                    || String.valueOf(e.getHabitacion().getNumeroHabitacion()).toLowerCase().contains(txt.toLowerCase())
                    || String.valueOf(e.getCheckOut()).toLowerCase().contains(txt.toLowerCase())
                    || String.valueOf(e.getCheckIn()).toLowerCase().contains(txt.toLowerCase());
        });
    }
    @FXML
    void registrarCheckIn(ActionEvent event) {
        controllerFactory.abrirFormulario("EstadiaForm", "Registrar Check In", null);
        cargarDatosEstadias();
    }

    @FXML
    void registrarCheckOut(ActionEvent event) {
        Estadia estadiaSeleccionada = tablaEstadias.getSelectionModel().getSelectedItem();
        if (estadiaSeleccionada == null) {
            controllerFactory.mostrarAlerta(Alert.AlertType.WARNING, "Seleccion Requerida", "Seleccione una Opcion");
            return;
        }
        try {
            serviceFactory.getEstadiaService().registrarCheckOut(estadiaSeleccionada.getId());
            cargarDatosEstadias();
        } catch (Exception e) {
            controllerFactory.mostrarAlerta(Alert.AlertType.ERROR, "Error al registrar check-out", e.getMessage());
        }
    }
    @Override
    public void initialize(URL location, ResourceBundle resources) {
        cargarDatosEstadias();
        configurarColumnas();
        filtrarData();
        tablaEstadias.setItems(sortedData);
    }
}
