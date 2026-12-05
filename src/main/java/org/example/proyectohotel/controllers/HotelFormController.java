package org.example.proyectohotel.controllers;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import org.example.proyectohotel.services.ServiceFactory;

public class HotelFormController {
    private final ServiceFactory serviceFactory;
    public HotelFormController(ServiceFactory serviceFactory) {
        this.serviceFactory = serviceFactory;
    }
    @FXML
    private Label lblTitulo;

    @FXML
    private TextArea txtDescripcion;

    @FXML
    private TextField txtNombre;

    @FXML
    private TextField txtUbicacion;

    @FXML
    void cancelar(ActionEvent event) {

    }

    @FXML
    void guardarHotel(ActionEvent event) {

    }

}
