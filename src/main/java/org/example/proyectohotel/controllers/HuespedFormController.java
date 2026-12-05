package org.example.proyectohotel.controllers;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.Node;
import javafx.scene.control.*;
import javafx.stage.Stage;
import org.example.proyectohotel.domain.entities.Habitacion;
import org.example.proyectohotel.domain.entities.Huesped;
import org.example.proyectohotel.domain.enums.MetodosDePago;
import org.example.proyectohotel.domain.enums.Servicios;
import org.example.proyectohotel.services.ServiceFactory;

import java.net.URL;
import java.util.ArrayList;
import java.util.List;
import java.util.ResourceBundle;

public class HuespedFormController implements Initializable {
    private final ServiceFactory serviceFactory;
    private final AppControllerFactory controllerFactory;
    private Huesped huespedAEditar;
    public HuespedFormController(ServiceFactory serviceFactory, AppControllerFactory controllerFactory) {
        this.serviceFactory = serviceFactory;
        this.controllerFactory = controllerFactory;
    }
    @FXML
    private Label lblTitulo;
    @FXML
    private Button btnCancelar;
    @FXML
    private Button btnGuardar;
    @FXML
    private TextField txtCorreo;
    @FXML
    private CheckBox chkWifi;
    @FXML
    private CheckBox chkSpa;
    @FXML
    private CheckBox chkMiniBar;
    @FXML
    private CheckBox chkTransport;
    @FXML
    private TextField txtNombre;
    @FXML
    private TextField txtTelefono;
    @FXML
    private ComboBox<MetodosDePago> cmbMtp;

    private void configuarMtp() {
        cmbMtp.getItems().addAll(MetodosDePago.values());
    }

    @FXML
    void cancelar(ActionEvent event) {
        ((Stage) btnCancelar.getScene().getWindow()).close();
    }

    @FXML
    void guardarHuesped(ActionEvent event) {
        try {
            ArrayList<Servicios> servicios = new ArrayList<>();
            if (chkMiniBar.isSelected()) servicios.add(Servicios.MINIBAR);
            if (chkSpa.isSelected()) servicios.add(Servicios.SPA);
            if (chkTransport.isSelected()) servicios.add(Servicios.TRANSPORTE);
            if (chkWifi.isSelected()) servicios.add(Servicios.WiFi);
            String nombre = txtNombre.getText();
            String correo = txtCorreo.getText();
            String telefono = txtTelefono.getText();
            MetodosDePago mtp = cmbMtp.getValue();
            if (huespedAEditar == null) {
                serviceFactory.getHuespedService().crearHuesped(nombre, correo, telefono, servicios, mtp);
            } else {
                serviceFactory.getHuespedService().actualizarHuesped(huespedAEditar.getId(), nombre, correo, telefono, servicios, mtp);
            }
            Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
            stage.close();
        } catch (Exception e) {
            controllerFactory.mostrarError("Error al Crear Huesped", e.getMessage());
        }
    }
    public void setHuespedAEditar(Huesped h) {
        this.huespedAEditar = h;
        lblTitulo.setText("Editar Empleado");
        btnGuardar.setText("Actualizar");
        txtNombre.setText(h.getNombre());
        txtCorreo.setText(h.getCorreo());
        txtTelefono.setText(h.getTelefono());
        List<Servicios> actuales = h.getServicios() != null ? h.getServicios() : List.of();
        chkMiniBar.setSelected(actuales.contains(Servicios.MINIBAR));
        chkSpa.setSelected(actuales.contains(Servicios.SPA));
        chkWifi.setSelected(actuales.contains(Servicios.WiFi));
        chkTransport.setSelected(actuales.contains(Servicios.TRANSPORTE));
        cmbMtp.setValue(h.getMetodoDePago());
    }

    @Override
    public void initialize(URL location, ResourceBundle resources) {
        configuarMtp();
    }
}
