package org.example.proyectohotel.controllers;

import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.stage.Modality;
import javafx.stage.Stage;
import javafx.util.Callback;
import org.example.proyectohotel.domain.entities.Empleado;
import org.example.proyectohotel.domain.entities.Habitacion;
import org.example.proyectohotel.domain.entities.Huesped;
import org.example.proyectohotel.domain.entities.Reservacion;
import org.example.proyectohotel.services.ServiceFactory;

import java.io.IOException;

public class AppControllerFactory implements Callback<Class<?>, Object> {

    private final ServiceFactory serviceFactory;

    public AppControllerFactory(ServiceFactory serviceFactory) {
        this.serviceFactory = serviceFactory;
    }
    public void abrirFormulario(String nombreVista, String titulo, Object objetoAEditar) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/org/example/proyectohotel/" +nombreVista+".fxml"));
            loader.setControllerFactory(this);
            Parent root = loader.load();
            if (objetoAEditar != null) {
                Object controller = loader.getController();
                if (controller instanceof EmpleadoFormController c) {
                    c.setEmpleadoEditar((Empleado) objetoAEditar);
                } else if (controller instanceof HabitacionFormController c) {
                    c.setHabitacionAEditar((Habitacion) objetoAEditar);
                } else if (controller instanceof HuespedFormController c) {
                    c.setHuespedAEditar((Huesped) objetoAEditar);
                }
            }
            Stage stage = new Stage();
            stage.setTitle(titulo);
            stage.setScene(new Scene(root));
            stage.initModality(Modality.APPLICATION_MODAL);
            stage.showAndWait();
        } catch (IOException e) {
            throw new RuntimeException("Error al abrir formulario", e);
        }
    }
    public void mostrarAlerta(Alert.AlertType tipo, String titulo, String mensaje) {
        Alert alert = new Alert(tipo);
        alert.setTitle(titulo);
        alert.setHeaderText(null);
        alert.setContentText(mensaje);
        alert.showAndWait();
    }
    public void mostrarError(String titulo, String mensaje) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle(titulo);
        alert.setHeaderText(null);
        alert.setContentText(mensaje != null ? mensaje : "Ocurrió un error inesperado.");
        alert.showAndWait();
    }
    @Override
    public Object call(Class<?> controllerClass) {

        if (controllerClass == MainController.class) {
            return new MainController(serviceFactory, this);
        }
        if (controllerClass == DashboardController.class) {
            return new DashboardController(serviceFactory);
        }
        if (controllerClass == EmpleadosController.class) {
            return new EmpleadosController(serviceFactory, this);
        }
        if (controllerClass == EstadiaController.class) {
            return new EstadiaController(serviceFactory, this);
        }
        if (controllerClass == FacturasController.class) {
            return new FacturasController(serviceFactory, this);
        }
        if (controllerClass == HabitacionController.class) {
            return new HabitacionController(serviceFactory, this);
        }
        if (controllerClass == HuespedController.class) {
            return new HuespedController(serviceFactory, this);
        }
        if (controllerClass == ReservacionController.class) {
            return new ReservacionController(serviceFactory, this);
        }
        if (controllerClass == EmpleadoFormController.class) {
            return new EmpleadoFormController(serviceFactory, this);
        }
        if (controllerClass == EstadiaFormController.class) {
            return new EstadiaFormController(serviceFactory, this);
        }
        if (controllerClass == HabitacionFormController.class) {
            return new HabitacionFormController(serviceFactory, this);
        }
        if (controllerClass == HotelFormController.class) {
            return new HotelFormController(serviceFactory);
        }
        if (controllerClass == HuespedFormController.class) {
            return new HuespedFormController(serviceFactory, this);
        }
        if (controllerClass == ReservacionFormController.class) {
            return  new ReservacionFormController(serviceFactory, this);
        }
        if (controllerClass == FacturaFormController.class) {
            return new FacturaFormController(serviceFactory, this);
        }
        throw new IllegalArgumentException(
                "Controlador no registrado: " + controllerClass.getName()
        );
    }
}
