module cl.duoc.retron {
    requires javafx.controls;
    requires javafx.fxml;

    requires org.controlsfx.controls;
    requires com.dlsc.formsfx;
    requires java.sql;

    exports cl.duoc.retron;
    exports cl.duoc.retron.controller;
    exports cl.duoc.retron.model;

    opens cl.duoc.retron to javafx.fxml;
    opens cl.duoc.retron.controller to javafx.fxml;
    opens cl.duoc.retron.model to javafx.fxml;
}