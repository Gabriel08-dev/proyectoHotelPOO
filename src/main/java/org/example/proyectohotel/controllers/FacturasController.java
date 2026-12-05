package org.example.proyectohotel.controllers;

import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.collections.transformation.FilteredList;
import javafx.collections.transformation.SortedList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import org.example.proyectohotel.domain.entities.Factura;
import org.example.proyectohotel.domain.entities.Reservacion;
import org.example.proyectohotel.services.ServiceFactory;

import java.net.URL;
import java.util.ResourceBundle;

public class FacturasController implements Initializable {
    private final ServiceFactory serviceFactory;
    private final AppControllerFactory controllerFactory;
    public FacturasController(ServiceFactory serviceFactory, AppControllerFactory controllerFactory) {
        this.serviceFactory = serviceFactory;
        this.controllerFactory = controllerFactory;
    }
    private final ObservableList<Factura> facturas = FXCollections.observableArrayList();
    @FXML
    private TableColumn<Factura, String> colFacturaFecha;

    @FXML
    private TableColumn<Factura, String> colFacturaHuesped;

    @FXML
    private TableColumn<Factura, String> colFacturaId;

    @FXML
    private TableColumn<Factura, String> colFacturaImpuestos;

    @FXML
    private TableColumn<Factura, String> colFacturaSubtotal;

    @FXML
    private TableColumn<Factura, String> colFacturaTotal;

    @FXML
    private TableColumn<Factura, String> colFacturaMultas;

    @FXML
    private TableColumn<Factura, String> colFacturaDescuentos;

    @FXML
    private TableView<Factura> tablaFacturas;

    @FXML
    private TextField txtBuscarFactura;
    private void cargarDatosFacturas() {
        facturas.setAll(serviceFactory.getFacturaService().listar());
    }
    private void configurarColumnas() {
        colFacturaFecha.setCellValueFactory(r -> new SimpleStringProperty(String.valueOf(r.getValue().getCheckOut())));
        colFacturaId.setCellValueFactory(r -> new SimpleStringProperty(String.valueOf(r.getValue().getId())));
        colFacturaImpuestos.setCellValueFactory(r -> new SimpleStringProperty(String.valueOf(r.getValue().getImpuestos())));
        colFacturaSubtotal.setCellValueFactory(r -> new SimpleStringProperty(String.valueOf(r.getValue().getSubTotal())));
        colFacturaTotal.setCellValueFactory(r -> new SimpleStringProperty(String.valueOf(r.getValue().getTotal())));
        colFacturaHuesped.setCellValueFactory(r -> new SimpleStringProperty(r.getValue().getCliente()));
        colFacturaMultas.setCellValueFactory(r -> new SimpleStringProperty(String.valueOf(r.getValue().getMultas())));
        colFacturaDescuentos.setCellValueFactory(r -> new SimpleStringProperty(String.valueOf(r.getValue().getDescuentos())));

    }
    private FilteredList<Factura> filteredData = new FilteredList<>(facturas, p -> true);
    private SortedList<Factura> sortedData = new SortedList<>(filteredData);
    private void filtrarData() {
        txtBuscarFactura.textProperty().addListener((obs, oldVal, newVal) ->
                updateFilter(filteredData, txtBuscarFactura.getText()));
    }
    private void updateFilter(FilteredList<Factura> filteredData, String txt) {
        filteredData.setPredicate(r -> {
            return  ((txt == null) || txt.isEmpty()) || String.valueOf(r.getId()).contains(txt.toLowerCase())
                    || String.valueOf(r.getCliente()).toLowerCase().contains(txt.toLowerCase())
                    || String.valueOf(r.getCheckOut()).toLowerCase().contains(txt.toLowerCase());
        });
    }

    @FXML
    void generarFactura(ActionEvent event) {
        controllerFactory.abrirFormulario("FacturasForm", "Generar Factura", null);
        cargarDatosFacturas();
    }

    @FXML
    void verDetalleFactura(ActionEvent event) {

    }

    @Override
    public void initialize(URL location, ResourceBundle resources) {
        cargarDatosFacturas();
        configurarColumnas();
        filtrarData();
        tablaFacturas.setItems(sortedData);
    }
}
