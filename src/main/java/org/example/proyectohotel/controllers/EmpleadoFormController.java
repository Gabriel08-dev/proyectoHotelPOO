package org.example.proyectohotel.controllers;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.Node;
import javafx.scene.control.*;
import javafx.stage.Stage;
import org.example.proyectohotel.domain.entities.Empleado;
import org.example.proyectohotel.domain.entities.EmpleadoAdministracion;
import org.example.proyectohotel.domain.entities.EmpleadoAseo;
import org.example.proyectohotel.domain.entities.EmpleadoMantenimiento;
import org.example.proyectohotel.domain.enums.TipoEmpleado;
import org.example.proyectohotel.services.ServiceFactory;

import java.net.URL;
import java.util.ResourceBundle;

public class EmpleadoFormController implements Initializable {
    private final ServiceFactory serviceFactory;
    private final AppControllerFactory controllerFactory;
    private Empleado empleadoEditar;
    public EmpleadoFormController(ServiceFactory serviceFactory, AppControllerFactory controllerFactory) {
        this.serviceFactory = serviceFactory;
        this.controllerFactory = controllerFactory;
    }
    @FXML
    private TextField txtCorreo;
    @FXML
    private TextField txtTelefono;
    @FXML
    private TextField txtHorasLaborales;
    @FXML
    private Button btnSave;
    @FXML
    private Button btnCancel;
    @FXML
    private ComboBox<TipoEmpleado> cmbTipoEmpleado;
    @FXML
    private Label lblTitulo;
    @FXML
    private TextField txtNombre;
    @FXML
    private TextField txtSalario;

    @FXML
    void cancelar(ActionEvent event) {
        ((Stage) btnCancel.getScene().getWindow()).close();
    }

    @FXML
    void guardarEmpleado(ActionEvent event) {
        try {
            String correo = txtCorreo.getText();
            String telefono = txtTelefono.getText();
            int horasLaborales = Integer.parseInt(txtHorasLaborales.getText());
            String nombre = txtNombre.getText();
            double salario = Double.parseDouble(txtSalario.getText());
            TipoEmpleado empleado = cmbTipoEmpleado.getValue();
            if (empleadoEditar != null ) {
                serviceFactory.getEmpleadoService().actualizarEmpleado(empleadoEditar.getId(), nombre, correo, telefono, horasLaborales, salario);
            } else {
                serviceFactory.getEmpleadoService().crearEmpleado(nombre,correo,telefono,horasLaborales,salario,empleado);
            }
            //Cierra la ventana modal
            //Como abrirFormulario manda a llamar showAndWait, espera a que el modal se cierre para
            //Poder volver a tomar el control
            Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
            stage.close();
        } catch (Exception e) {
            controllerFactory.mostrarError("Error al crear Formulario", e.getMessage());
        }
    }
    public void setEmpleadoEditar(Empleado empleado) {
        this.empleadoEditar = empleado;
        lblTitulo.setText("Editar Empleado");
        btnSave.setText("Actualizar");

        txtNombre.setText(empleado.getNombre());
        txtCorreo.setText(empleado.getCorreo());
        txtTelefono.setText(empleado.getTelefono());
        txtHorasLaborales.setText(String.valueOf(empleado.getHorasLaborales()));
        txtSalario.setText(String.valueOf(empleado.getSalario()));

        if (empleado instanceof EmpleadoAdministracion) {
            cmbTipoEmpleado.setValue(TipoEmpleado.ADMINISTRACION);
        } else if (empleado instanceof EmpleadoAseo) {
            cmbTipoEmpleado.setValue(TipoEmpleado.ASEO);
        } else if (empleado instanceof EmpleadoMantenimiento) {
            cmbTipoEmpleado.setValue(TipoEmpleado.MANTENIMIENTO);
        }
        cmbTipoEmpleado.setDisable(true); // Evita cambiar la subclase al editar
    }
    @Override
    public void initialize(URL location, ResourceBundle resources) {
        cmbTipoEmpleado.getItems().addAll(TipoEmpleado.values());
        cmbTipoEmpleado.setValue(null);
    }
}

