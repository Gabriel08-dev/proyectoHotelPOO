package org.example.proyectohotel.controllers;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.Node;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TextField;
import javafx.stage.Stage;
import javafx.util.StringConverter;
import org.example.proyectohotel.domain.entities.Estadia;
import org.example.proyectohotel.services.ServiceFactory;

import java.net.URL;
import java.util.ResourceBundle;

public class FacturaFormController implements Initializable {
    private final ServiceFactory serviceFactory;
    private final AppControllerFactory appControllerFactory;

    public FacturaFormController(ServiceFactory serviceFactory, AppControllerFactory controllerFactory) {
        this.serviceFactory = serviceFactory;
        this.appControllerFactory = controllerFactory;
    }
    @FXML
    public ComboBox<Estadia> cmbEstadia;
    @FXML
    private TextField txtRtn;
    @FXML
    private TextField txtDescuentos;
    @FXML
    private Button btnGuardar;
    @FXML
    private Button btnCancelar;

    @FXML
    private void cancelar(ActionEvent event) {
        ((Stage) btnCancelar.getScene().getWindow()).close();
    }

    @FXML
    private void guardarFactura(ActionEvent event) {
        try{
            Estadia estadia = cmbEstadia.getValue();
            String rtn = txtRtn.getText();
            double descuentos = Double.parseDouble(txtDescuentos.getText());
            serviceFactory.getFacturaService().generarFactura(estadia.getId(), rtn, descuentos);
            Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
            stage.close();
        } catch (Exception e) {
            appControllerFactory.mostrarError("Error al Crear Factura", e.getMessage());
        }
    }

    private void configurarComboF() {
        for(Estadia estadia: serviceFactory.getEstadiaService().listar()) {
            cmbEstadia.getItems().add(estadia);
        }
        cmbEstadia.setConverter(new StringConverter<Estadia>() {
            @Override
            public String toString(Estadia object) {
                return "Estadia Id: " + object.getId() + " - Huesped: " + object.getHuesped().getNombre() + " - Habitacion: "
                        + object.getHabitacion().getNumeroHabitacion();
            }
            @Override
            public Estadia fromString(String string) {
                return null;
            }
        });
    }
    @Override
    public void initialize(URL location, ResourceBundle resources) {
        configurarComboF();
    }
}
