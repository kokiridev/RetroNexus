package cl.duoc.retron;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.image.Image;
import javafx.stage.Stage;

import java.io.IOException;
import java.util.Objects;

public class App extends Application {
    @Override
    public void start(Stage stage) throws IOException {
        Image icon = new Image(
                Objects.requireNonNull(getClass().getResourceAsStream("/assets/favicon.png"))
        );

        FXMLLoader fxmlLoader = new FXMLLoader(App.class.getResource("view/consola-view.fxml"));
        Scene scene = new Scene(fxmlLoader.load(), 600, 400);
        stage.setTitle("Retro Nexus");
        stage.setScene(scene);
        stage.getIcons().add(icon);
        stage.show();
    }
}
