package cl.duoc.retron.controller;

import cl.duoc.retron.model.Consola;
import javafx.fxml.FXML;
import javafx.scene.control.*;

public class ConsolaController {
    @FXML private TextField textFieldBuscarCodigo;
    @FXML private Button buttonBuscar;
    @FXML private Button buttonListarTodo;
    @FXML private TextField textFieldRutTienda;
    @FXML private TextField textFieldNombreLocal;
    @FXML private TextField textFieldTelefono;
    @FXML private TextField textFieldCapacidad;
    @FXML private Button buttonAgregarTienda;
    @FXML private Button buttonEliminarTienda;
    @FXML private ComboBox<String> comboBoxTipo;
    @FXML private Label labelPrefix;
    @FXML private TextField textFieldCodigo;
    @FXML private TextField textFieldModelo;
    @FXML private ComboBox<String> comboBoxRegion;
    @FXML private TextField textFieldCosto;
    @FXML private ComboBox<String> comboBoxEstado;
    @FXML private TextArea textAreaDescripcion;
    @FXML private DatePicker datePickerLanzamiento;
    @FXML private ComboBox<String> comboBoxConservacion;
    @FXML private Spinner<Integer> spinnerMesesGarantia;
    @FXML private Spinner<Integer> spinnerPiezasReemplazadas;
    @FXML private Spinner<Integer> spinnerCantidadDeJuegos;
    @FXML private ComboBox<String> comboBoxSalidaVideo;
    @FXML private Button buttonAgregar;
    @FXML private Button buttonModificar;
    @FXML private Button buttonLimpiar;
    @FXML private Button buttonEliminar;
    @FXML private Label labelMensaje;
    @FXML private TableView<Consola> tableViewConsola;
    @FXML private TableColumn<Consola, String> tableColumnModelo;
    @FXML private TableColumn<Consola, String> tableColumnCodigo;
    @FXML private TableColumn<Consola, String> tableColumnTienda;
    @FXML private TableColumn<Consola, String> tableColumnTipo;
    @FXML private TableColumn<Consola, String> tableColumnRegion;
    @FXML private TableColumn<Consola, Integer> tableColumnCosto;
    @FXML private TableColumn<Consola, Integer> tableColumnPrecioVenta;
    @FXML private TableColumn<Consola, String> tableColumnEstado;


}
