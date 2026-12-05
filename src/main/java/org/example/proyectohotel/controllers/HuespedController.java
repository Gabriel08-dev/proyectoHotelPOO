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
import org.example.proyectohotel.domain.entities.Habitacion;
import org.example.proyectohotel.domain.entities.Huesped;
import org.example.proyectohotel.domain.enums.EstadoHabitacion;
import org.example.proyectohotel.domain.enums.Servicios;
import org.example.proyectohotel.services.ServiceFactory;

import java.net.URL;
import java.util.ResourceBundle;

public class HuespedController implements Initializable {
    private final ServiceFactory serviceFactory;
    private final AppControllerFactory controllerFactory;
    public HuespedController(ServiceFactory serviceFactory, AppControllerFactory controllerFactory) {
        this.controllerFactory = controllerFactory;
        this.serviceFactory = serviceFactory;
    }
    private final ObservableList<Huesped> huespedes = FXCollections.observableArrayList();

    @FXML
    private TableColumn<Huesped, String> colHuespedCorreo;

    @FXML
    private TableColumn<Huesped, String> colHuespedId;

    @FXML
    private TableColumn<Huesped, String> colHuespedNombre;

    @FXML
    private TableColumn<Huesped, String> colHuespedTelefono;

    @FXML
    private TableColumn<Huesped, String> colHuespedServicios;

    @FXML
    private TableView<Huesped> tablaHuespedes;

    @FXML
    private TextField txtBuscarHuesped;
    private void cargarDatosHuespedes() {
        huespedes.setAll(serviceFactory.getHuespedService().listar());
    }
    private void configurarColumnas() {
        colHuespedId.setCellValueFactory(c -> new SimpleStringProperty(String.valueOf(c.getValue().getId())));
        colHuespedCorreo.setCellValueFactory(c -> new SimpleStringProperty(String.valueOf(c.getValue().getCorreo())));
        colHuespedNombre.setCellValueFactory(c -> new SimpleStringProperty(String.valueOf(c.getValue().getNombre())));
        colHuespedTelefono.setCellValueFactory(c -> new SimpleStringProperty(String.valueOf(c.getValue().getTelefono())));
        colHuespedServicios.setCellValueFactory(c -> new SimpleStringProperty(String.valueOf(c.getValue().getServicios())));
    }
    private FilteredList<Huesped> filteredData = new FilteredList<>(huespedes, p -> true);
    private SortedList<Huesped> sortedData = new SortedList<>(filteredData);
    private void filtrarData() {
        txtBuscarHuesped.textProperty().addListener((obs, oldVal, newVal) ->
                updateFilter(filteredData, txtBuscarHuesped.getText()));
    }
    private void updateFilter(FilteredList<Huesped> filteredData, String txt) {
        filteredData.setPredicate(h -> {
            return  ((txt == null) || txt.isEmpty()) || String.valueOf(h.getId()).contains(txt.toLowerCase())
                    || String.valueOf(h.getNombre()).toLowerCase().contains(txt.toLowerCase())
                    || String.valueOf(h.getCorreo()).toLowerCase().contains(txt.toLowerCase())
                    || String.valueOf(h.getTelefono()).toLowerCase().contains(txt.toLowerCase());
        });
    }
    @FXML
    void abrirFormularioHuesped(ActionEvent event) {
        controllerFactory.abrirFormulario("HuespedForm", "Crear Huesped", null);
        cargarDatosHuespedes();
    }

    @FXML
    void editarHuesped(ActionEvent event) {
        Huesped huespedSeleccionado = tablaHuespedes.getSelectionModel().getSelectedItem();
        if (huespedSeleccionado == null) {
            controllerFactory.mostrarAlerta(Alert.AlertType.WARNING, "Empleado Seleccionado", "Porfavor Seleccione un Empleado");
        } else {
            controllerFactory.abrirFormulario("HuespedForm", "Editar Huesped", huespedSeleccionado);
            cargarDatosHuespedes();
        }
    }

    @FXML
    void eliminarHuesped(ActionEvent event) {
        Huesped huespedSeleccionado = tablaHuespedes.getSelectionModel().getSelectedItem();
        try {
            if (huespedSeleccionado != null) {
                serviceFactory.getHuespedService().eliminarHuesped(huespedSeleccionado.getId());
                cargarDatosHuespedes();
            } else {
                controllerFactory.mostrarAlerta(Alert.AlertType.WARNING, "Huesped Seleccionado", "Porfavor Seleccione un Huesped");
            }
        } catch (Exception e) {
             controllerFactory.mostrarError("Error al Eliminar Huesped", e.getMessage());
        }
    }

    @Override
    public void initialize(URL location, ResourceBundle resources) {
        cargarDatosHuespedes();
        configurarColumnas();
        filtrarData();
        tablaHuespedes.setItems(sortedData);
    }
}
