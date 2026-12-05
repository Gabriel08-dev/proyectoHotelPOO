package org.example.proyectohotel.controllers;

import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.collections.transformation.FilteredList;
import javafx.collections.transformation.SortedList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.stage.Modality;
import javafx.stage.Stage;
import org.example.proyectohotel.domain.entities.Empleado;
import org.example.proyectohotel.domain.entities.EmpleadoAdministracion;
import org.example.proyectohotel.domain.entities.EmpleadoAseo;
import org.example.proyectohotel.domain.entities.Habitacion;
import org.example.proyectohotel.domain.enums.EstadoHabitacion;
import org.example.proyectohotel.domain.enums.TipoEmpleado;
import org.example.proyectohotel.domain.enums.TiposHabitaciones;
import org.example.proyectohotel.services.ServiceFactory;

import java.net.URL;
import java.util.ResourceBundle;

public class EmpleadosController implements Initializable {
    private final ServiceFactory serviceFactory;
    private final AppControllerFactory controllerFactory;
    public EmpleadosController(ServiceFactory serviceFactory, AppControllerFactory controllerFactory) {
        this.serviceFactory = serviceFactory;
        this.controllerFactory = controllerFactory;
    }
    private final ObservableList<Empleado> empleados = FXCollections.observableArrayList();
    @FXML
    private TableColumn<Empleado, String> colId;

    @FXML
    private TableColumn<Empleado, String> colNombre;

    @FXML
    private TableColumn<Empleado, String> colSalario;

    @FXML
    private TableColumn<Empleado, String> colTipo;

    @FXML
    private TableColumn<Empleado, String> colBono;

    @FXML
    private TableColumn<Empleado, String> colHoras;

    @FXML
    private TableColumn<Empleado, String> colSalarioTotal;

    @FXML
    private TableView<Empleado> tablaEmpleados;

    @FXML
    private TextField txtBuscar;
    private void cargarDatosEmpleados() {
        empleados.setAll(serviceFactory.getEmpleadoService().listar());
    }
    private TipoEmpleado getTipoEmpleado(Empleado e) {
        TipoEmpleado tipoEmpleado;
        if (e instanceof EmpleadoAdministracion) {
            tipoEmpleado = TipoEmpleado.ADMINISTRACION;
        } else if (e instanceof EmpleadoAseo) {
            tipoEmpleado = TipoEmpleado.ASEO;
        } else {
            tipoEmpleado = TipoEmpleado.MANTENIMIENTO;
        }
        return tipoEmpleado;
    }
    private void configurarColumnas() {
        colNombre.setCellValueFactory(e -> new SimpleStringProperty(e.getValue().getNombre()));
        colId.setCellValueFactory(e -> new SimpleStringProperty(String.valueOf(e.getValue().getId())));
        colSalario.setCellValueFactory(e -> new SimpleStringProperty(String.valueOf(e.getValue().getSalario())));
        colTipo.setCellValueFactory(e -> new SimpleStringProperty(String.valueOf(getTipoEmpleado(e.getValue()))));
        colSalarioTotal.setCellValueFactory(e -> new SimpleStringProperty(String.valueOf(e.getValue().calcularSalario())));
        colHoras.setCellValueFactory(e -> new SimpleStringProperty(String.valueOf(e.getValue().getHorasLaborales())));
        colBono.setCellValueFactory(e -> new SimpleStringProperty(String.valueOf(e.getValue().calcularBono())));
    }
    private final FilteredList<Empleado> filteredData = new FilteredList<>(empleados, p -> true);
    private final SortedList<Empleado> sortedData = new SortedList<>(filteredData);
    private void filtrarData() {
        txtBuscar.textProperty().addListener((obs, oldVal, newVal) ->
                updateFilter(filteredData, txtBuscar.getText()));}
    private void updateFilter(FilteredList<Empleado> filteredData, String txt) {
        filteredData.setPredicate(e -> {
            return ((txt == null) || txt.isEmpty()) || String.valueOf(e.getId()).toLowerCase().contains(txt.toLowerCase())
                    || e.getNombre().toLowerCase().contains(txt.toLowerCase())
                    || String.valueOf(getTipoEmpleado(e)).toLowerCase().contains(txt.toLowerCase());
        });
    }
    @FXML
    void abrirFormularioEmpleado(ActionEvent event) {
        controllerFactory.abrirFormulario("EmpleadoForm", "Crear Empleado", null);
        cargarDatosEmpleados();
    }

    @FXML
    void editarEmpleado(ActionEvent event) {
        Empleado empleadoSeleccionado = tablaEmpleados.getSelectionModel().getSelectedItem();
        if (empleadoSeleccionado == null) {
            controllerFactory.mostrarAlerta(Alert.AlertType.WARNING, "Empleado Seleccionado", "Porfavor Seleccione un Empleado");
        } else {
            controllerFactory.abrirFormulario("EmpleadoForm", "Editar Empleado", empleadoSeleccionado);
            cargarDatosEmpleados();
        }
    }

    @FXML
    void eliminarEmpleado(ActionEvent event) {
        try {
            Empleado empleadoSeleccionado = tablaEmpleados.getSelectionModel().getSelectedItem();
            if (empleadoSeleccionado != null) {
                serviceFactory.getEmpleadoService().eliminarEmpleado(empleadoSeleccionado.getId());
                cargarDatosEmpleados();
            } else {
                controllerFactory.mostrarAlerta(Alert.AlertType.WARNING, "Empleado Seleccionado", "Porfavor Seleccione un Empleado");
            }
        } catch (Exception e) {
             controllerFactory.mostrarError("Error al Eliminar Empleado", e.getMessage());
        }
    }

    @Override
    public void initialize(URL location, ResourceBundle resources) {
        cargarDatosEmpleados();
        configurarColumnas();
        filtrarData();
        tablaEmpleados.setItems(sortedData);
    }
}
