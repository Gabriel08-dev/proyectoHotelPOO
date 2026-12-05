package org.example.proyectohotel;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;
import org.example.proyectohotel.controllers.AppControllerFactory;
import org.example.proyectohotel.services.ServiceFactory;

import java.io.IOException;

public class App extends Application {
    private static Scene scene;
    @Override
    public void start(Stage stage) throws IOException {
        ServiceFactory serviceFactory = new ServiceFactory();
        AppControllerFactory controllerFactory = new AppControllerFactory(serviceFactory);
        FXMLLoader loader = new FXMLLoader(
                App.class.getResource("/org/example/proyectohotel/MainView.fxml")
        );
        loader.setControllerFactory(controllerFactory);
        scene = new Scene(loader.load(), 1200, 760);
        stage.setTitle("Sistema de Administración Hotelera");
        stage.setScene(scene);
        stage.show();
    }
    public static void main(String[] args) {
        launch();
    }
}
