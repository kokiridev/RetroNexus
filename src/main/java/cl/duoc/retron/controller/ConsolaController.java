package cl.duoc.retron.controller;

import javafx.fxml.FXML;
import javafx.scene.control.Label;

public class ConsolaController {
    @FXML
    private Label welcomeText;

    @FXML
    protected void onHelloButtonClick() {
        welcomeText.setText("Welcome to JavaFX Application!");
    }
}
