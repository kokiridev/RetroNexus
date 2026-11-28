module cl.duoc.retron {
    requires javafx.controls;
    requires javafx.fxml;

    requires org.controlsfx.controls;
    requires com.dlsc.formsfx;

    opens cl.duoc.retron to javafx.fxml;
    exports cl.duoc.retron;
}