module org.example.proyectohotel {
    requires javafx.controls;
    requires javafx.fxml;
    requires javafx.web;

    requires org.controlsfx.controls;
    requires com.dlsc.formsfx;
    requires net.synedra.validatorfx;
    requires org.kordamp.ikonli.javafx;
    requires org.kordamp.bootstrapfx.core;
    requires eu.hansolo.tilesfx;
    requires java.desktop;
    requires com.google.gson;

    opens org.example.proyectohotel.repository.dto to com.google.gson;
    opens org.example.proyectohotel.controllers to javafx.fxml;
    opens org.example.proyectohotel to javafx.fxml;
    exports org.example.proyectohotel;
}