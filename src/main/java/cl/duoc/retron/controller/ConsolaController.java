package cl.duoc.retron.controller;

import cl.duoc.retron.model.*;
import cl.duoc.retron.repository.ConsolaRepository;
import javafx.beans.property.ReadOnlyObjectWrapper;
import javafx.beans.value.ChangeListener;
import javafx.beans.value.ObservableValue;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.control.skin.ComboBoxListViewSkin;
import javafx.scene.image.Image;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

import java.sql.SQLException;
import java.time.LocalDate;
import java.util.Objects;

public class ConsolaController {
    @FXML private TextField textFieldBuscarCodigo;
    @FXML private Button buttonBuscar;
    @FXML private Button buttonListarTodo;
    @FXML private VBox vBoxDatosTienda;
    @FXML private VBox vBoxDatosConsola;
    @FXML private TextField textFieldRutTienda;
    @FXML private TextField textFieldNombreLocal;
    @FXML private TextField textFieldTelefono;
    @FXML private TextField textFieldCapacidad;
    @FXML private Button buttonAgregarTienda;
    @FXML private Button buttonEliminarTienda;
    @FXML private Button buttonLimpiarTienda;
    @FXML private ComboBox<String> comboBoxTipo;
    @FXML private Label labelPrefix;
    @FXML private TextField textFieldCodigo;
    @FXML private TextField textFieldModelo;
    @FXML private ComboBox<String> comboBoxRegion;
    @FXML private TextField textFieldCosto;
    @FXML private ComboBox<String> comboBoxEstado;
    @FXML private TextArea textAreaDescripcion;
    @FXML private VBox vBoxOriginal;
    @FXML private VBox vBoxReacondicionada;
    @FXML private VBox vBoxReplicaModerna;
    @FXML private DatePicker datePickerLanzamiento;
    @FXML private ComboBox<String> comboBoxConservacion;
    @FXML private Spinner<Integer> spinnerMesesGarantia;
    @FXML private Spinner<Integer> spinnerPiezasReemplazadas;
    @FXML private Spinner<Integer> spinnerCantidadDeJuegos;
    @FXML private ComboBox<String> comboBoxSalidaVideo;
    @FXML private ComboBox<Tienda> comboBoxTiendaAsociada;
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

    // AUXILIARES
    public void initialize() {
        // RECURSO DE STACKOVERFLOW PARA QUE X TEXTFIELD SEA DE TIPO NUMÉRICO:
        // Source - https://stackoverflow.com/a/30796829
        // Posted by Evan Knowles, modified by community.

        // force the field to be numeric only
        textFieldCodigo.textProperty().addListener((observable, oldValue, newValue) -> {
            if (!newValue.matches("\\d*")) {
                textFieldCodigo.setText(newValue.replaceAll("\\D", "")); //Reemplaza ABC por "" (String vacío).
            }
        });
        textFieldCosto.textProperty().addListener((observable, oldValue, newValue) -> {
            if (!newValue.matches("\\d*")) {
                textFieldCosto.setText(newValue.replaceAll("\\D", ""));
            }
        });
        textFieldTelefono.textProperty().addListener((observable, oldValue, newValue) -> {
            if (!newValue.matches("\\d*")) {
                textFieldTelefono.setText(newValue.replaceAll("\\D", ""));
            }
        });
        textFieldCapacidad.textProperty().addListener((observable, oldValue, newValue) -> {
            if (!newValue.matches("\\d*")) {
                textFieldCapacidad.setText(newValue.replaceAll("\\D", ""));
            }
        });
        spinnerCantidadDeJuegos.getEditor().textProperty().addListener((observable, oldValue, newValue) -> {
            if (!newValue.matches("\\d*")) {
                spinnerCantidadDeJuegos.getEditor().setText(newValue.replaceAll("\\D", ""));
            } else if (newValue.length() != 6) {
                spinnerCantidadDeJuegos.getEditor().setText(newValue.substring(0, 6));
            }
        });
        spinnerMesesGarantia.getEditor().textProperty().addListener((observable, oldValue, newValue) -> {
            if (!newValue.matches("\\d*")) {
                spinnerMesesGarantia.getEditor().setText(newValue.replaceAll("\\D", ""));
            } else if (newValue.length() != 2) {
                spinnerCantidadDeJuegos.getEditor().setText(newValue.substring(0, 2));
            }
        });
        spinnerPiezasReemplazadas.getEditor().textProperty().addListener((observable, oldValue, newValue) -> {
            if (!newValue.matches("\\d*")) {
                spinnerPiezasReemplazadas.getEditor().setText(newValue.replaceAll("\\D", ""));
            } else if (newValue.length() != 2) {
                spinnerCantidadDeJuegos.getEditor().setText(newValue.substring(0, 2));
            }
        });

        comboBoxRegion.getItems().addAll("NTSC-U","NTSC-J","PAL");
        comboBoxConservacion.getItems().addAll("EXCELENTE","BUENA","REGULAR");
        comboBoxSalidaVideo.getItems().addAll("HDMI","AV","AMBAS");
        comboBoxTipo.getItems().addAll("ORIGINAL","REACONDICIONADA","REPLICA");
        comboBoxEstado.getItems().addAll("INGRESADA","REVISION","LISTA PARA DESPACHO","DESPACHADA");

        vBoxOriginal.setDisable(true);
        vBoxReacondicionada.setDisable(true);
        vBoxReplicaModerna.setDisable(true);
        labelPrefix.setText("XX");
        comboBoxTipo.setOnAction(event -> {
            String tipo = comboBoxTipo.getValue();

            vBoxOriginal.setDisable(true);
            vBoxReacondicionada.setDisable(true);
            vBoxReplicaModerna.setDisable(true);

            datePickerLanzamiento.setValue(null);
            comboBoxConservacion.setValue(null);
            spinnerMesesGarantia.getValueFactory().setValue(2);
            spinnerPiezasReemplazadas.getValueFactory().setValue(1);
            spinnerCantidadDeJuegos.getValueFactory().setValue(1);
            comboBoxSalidaVideo.setValue(null);
            // recarga el promptText:
            comboBoxConservacion.setSkin(new ComboBoxListViewSkin<>(comboBoxConservacion));
            comboBoxSalidaVideo.setSkin(new ComboBoxListViewSkin<>(comboBoxSalidaVideo));

            if(tipo == null) {
                return;
            }

            if(tipo.equals("ORIGINAL")) {
                vBoxOriginal.setDisable(false);
                labelPrefix.setText("ORI");
            } else if (tipo.equals("REACONDICIONADA")) {
                vBoxReacondicionada.setDisable(false);
                labelPrefix.setText("REA");
            } else if (tipo.equals("REPLICA")){
                vBoxReplicaModerna.setDisable(false);
                labelPrefix.setText("REP");
            }
        });
        cargarTiendas();
        cargarTabla();
    }

    public void cargarTabla() {
        try{
            tableColumnModelo.setCellValueFactory(new PropertyValueFactory<>("modelo"));
            tableColumnCodigo.setCellValueFactory(new PropertyValueFactory<>("codigo"));
            tableColumnTienda.setCellValueFactory(valor ->
                    new ReadOnlyObjectWrapper<>(valor.getValue().getTienda().getNombre()));
            tableColumnTipo.setCellValueFactory(new PropertyValueFactory<>("tipo"));
            tableColumnRegion.setCellValueFactory(new PropertyValueFactory<>("region"));
            tableColumnCosto.setCellValueFactory(new PropertyValueFactory<>("costo"));
            tableColumnPrecioVenta.setCellValueFactory(valor ->
                    new ReadOnlyObjectWrapper<>(valor.getValue().calcularPrecioVenta()));
            tableColumnEstado.setCellValueFactory(new PropertyValueFactory<>("estado"));

            ObservableList<Consola> data = FXCollections.observableArrayList(
                    new ConsolaRepository().obtenerConsolas());
            tableViewConsola.setItems(data);
        } catch (Exception ex) {
            System.err.println(ex.getMessage());
        }
    }

    public void cargarTiendas() {
        comboBoxTiendaAsociada.getItems().clear();
        try {
            comboBoxTiendaAsociada.getItems().addAll(
                    new ConsolaRepository().obtenerTiendas()
            );
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public void mostrarMensaje(String mensaje) {
        Alert alerta = new Alert(Alert.AlertType.INFORMATION);
        alerta.setTitle("Retro Nexus");
        alerta.setHeaderText("Información");
        alerta.setContentText(mensaje);
        // configuración para mostrar el favicon en la ventana de Alert (mensajes/alertas):
        // Recurso: https://code.makery.ch/blog/javafx-dialogs-official/#styling-the-dialogs
        Stage stage = (Stage)
        alerta.getDialogPane().getScene().getWindow();
        stage.getIcons().add(new Image(Objects.requireNonNull(this.getClass().getResourceAsStream("/assets/imagenes/favicon.png"))));
        alerta.show();
    }

    // TIENDA
    public void agregarTienda() {
        try {
            String rutTienda = textFieldRutTienda.getText();
            String nombreLocal = textFieldNombreLocal.getText();
            String telefono = textFieldTelefono.getText();
            int capacidad = Integer.parseInt(textFieldCapacidad.getText());

            Tienda t = new Tienda(rutTienda,nombreLocal,telefono,capacidad);

            boolean resp = new ConsolaRepository().agregarTienda(t);
            if (resp) {
                mostrarMensaje("TIENDA AGREGADA");
                limpiarTienda();
                cargarTiendas();
            } else {
                cargarTiendas();
                mostrarMensaje("TIENDA NO AGREGADA");
            }

        } catch (NumberFormatException ex) {
            labelMensaje.setText("Ingrese valores numéricos en los campos correspondientes.");
        } catch (Exception ex) {
            labelMensaje.setText(ex.getMessage());
        }
    }

    public void eliminarTienda() {
        try {
            if (textFieldRutTienda.getText().isBlank()) {
                labelMensaje.setText("Tienda: Complete los campos necesarios.");
                return;
            }
            String rutTienda = textFieldRutTienda.getText();

            int consolaAsociada = new ConsolaRepository().verificarConsolaAsociada(rutTienda);
            if (consolaAsociada >= 1) {
                labelMensaje.setText("La tienda tiene consolas asociadas, no puede eliminarse.");
                return;
            }

            boolean resp = new ConsolaRepository().eliminarTienda(rutTienda);
            if (resp) {
                mostrarMensaje("TIENDA ELIMINADA");
                cargarTiendas();
                limpiarTienda();
            } else {
                mostrarMensaje("TIENDA NO ELIMINADA");
                cargarTiendas();
            }
        } catch (Exception ex) {
            labelMensaje.setText(ex.getMessage());
        }
    }

    public void limpiarTienda() {
        textFieldTelefono.setText("");
        textFieldCapacidad.setText("");
        textFieldNombreLocal.setText("");
        textFieldRutTienda.setText("");
        labelMensaje.setText("-");
        cargarTiendas();
    }

    // CONSOLA
    public void agregarConsola() {
        Consola c = null;
        try {
            Tienda tienda = comboBoxTiendaAsociada.getValue();
            String codigo = textFieldCodigo.getText();
            String modelo = textFieldModelo.getText();
            String region = comboBoxRegion.getValue();
            String descripcion = textAreaDescripcion.getText();
            int costo = Integer.parseInt(textFieldCosto.getText());
            String estado = comboBoxEstado.getValue();
            String tipo = comboBoxTipo.getValue();
            if("ORIGINAL".equals(tipo)) {
                LocalDate fechaLanzamiento = datePickerLanzamiento.getValue();
                String estadoConservacion = comboBoxConservacion.getValue();
                c = new Original("ORI-"+codigo,modelo,region,descripcion,estado,costo,tienda,tipo,estadoConservacion,fechaLanzamiento);
            } else if ("REACONDICIONADA".equals(tipo)) {
                // Al usar Integer en vez de int se puede verificar si el spinner se dejó null o no.
                // Así hay más control de lo que ingresa el usuario.
                Integer mesesGarantia = spinnerMesesGarantia.getValue();
                Integer piezasReemplazadas = spinnerPiezasReemplazadas.getValue();
                if (mesesGarantia == null || piezasReemplazadas == null) {
                    labelMensaje.setText("Complete los campos numéricos para continuar.");
                    return;
                }
                c = new Reacondicionada("REA-"+codigo,modelo,region,descripcion,estado,costo,tienda,tipo,mesesGarantia,piezasReemplazadas);
            } else if ("REPLICA".equals(tipo)) {
                Integer cantidadJuegos = spinnerCantidadDeJuegos.getValue();
                String salidaVideo = comboBoxSalidaVideo.getValue();
                if (cantidadJuegos == null) {
                    labelMensaje.setText("Complete los campos numéricos para continuar.");
                    return;
                }
                c = new ReplicaModerna("REP-"+codigo,modelo,region,descripcion,estado,costo,tienda,tipo,cantidadJuegos,salidaVideo);
            } else {
                labelMensaje.setText("Tipo de consola inválido, ingrese un tipo válido.");
                return;
            }

            if (tienda != null) {
                int capacidad = new ConsolaRepository().consultarCapacidad(tienda.getRut());
                if (capacidad <= 0) {
                    mostrarMensaje("La tienda " + tienda.getNombre() + " no tiene capacidad disponible.");
                    return;
                }
            }

            boolean resp = new ConsolaRepository().agregarConsola(c);
            if (resp) {
                mostrarMensaje("CONSOLA AGREGADA");
                cargarTabla();
                limpiarConsola();
            } else {
                mostrarMensaje("CONSOLA NO AGREGADA");
                cargarTabla();
            }
        } catch (NumberFormatException ex) {
            labelMensaje.setText("Ingrese números en los campos numéricos.");
        } catch (Exception ex) {
            labelMensaje.setText(ex.getMessage());
        }
    }

    public void modificarConsola() {
        Consola c = null;
        try {
            Tienda tienda = comboBoxTiendaAsociada.getValue();
            String codigo = textFieldCodigo.getText();
            String codigoCompleto = labelPrefix.getText()+"-"+codigo;
            String modelo = textFieldModelo.getText();
            String region = comboBoxRegion.getValue();
            String descripcion = textAreaDescripcion.getText();
            int costo = Integer.parseInt(textFieldCosto.getText());
            String estado = comboBoxEstado.getValue();
            String tipo = comboBoxTipo.getValue();
            if("ORIGINAL".equals(tipo)) {
                LocalDate fechaLanzamiento = datePickerLanzamiento.getValue();
                String estadoConservacion = comboBoxConservacion.getValue();
                c = new Original("ORI-"+codigo,modelo,region,descripcion,estado,costo,tienda,tipo,estadoConservacion,fechaLanzamiento);
            } else if ("REACONDICIONADA".equals(tipo)) {
                Integer mesesGarantia = spinnerMesesGarantia.getValue();
                Integer piezasReemplazadas = spinnerPiezasReemplazadas.getValue();
                if (mesesGarantia == null || piezasReemplazadas == null) {
                    labelMensaje.setText("Complete los campos numéricos para continuar.");
                    return;
                }
                c = new Reacondicionada("REA-"+codigo,modelo,region,descripcion,estado,costo,tienda,tipo,mesesGarantia,piezasReemplazadas);
            } else if ("REPLICA".equals(tipo)) {
                Integer cantidadJuegos = spinnerCantidadDeJuegos.getValue();
                String salidaVideo = comboBoxSalidaVideo.getValue();
                if (cantidadJuegos == null) {
                    labelMensaje.setText("Complete los campos numéricos para continuar.");
                    return;
                }
                c = new ReplicaModerna("REP-"+codigo,modelo,region,descripcion,estado,costo,tienda,tipo,cantidadJuegos,salidaVideo);
            } else {
                labelMensaje.setText("Tipo de consola inválido, ingrese un tipo válido.");
                return;
            }

            Consola consolaOriginal = new ConsolaRepository().obtenerConsola(codigoCompleto);
            if (consolaOriginal == null) {
                labelMensaje.setText("Esa consola no existe, búscala y luego modificala.");
            }

            if (tienda != null) {
                if (consolaOriginal.getTienda() == null || !consolaOriginal.getTienda().getRut().equals(tienda.getRut())) {
                    int capacidad = new ConsolaRepository().consultarCapacidad(tienda.getRut());
                    if (capacidad <= 0) {
                        mostrarMensaje("La tienda " + tienda.getNombre() + " no tiene capacidad disponible.");
                        return;
                    }
                }
            }

            boolean resp = new ConsolaRepository().modificarConsola(c);
            if (resp) {
                mostrarMensaje("CONSOLA MODIFICADA");
                cargarTabla();
                limpiarConsola();
            } else {
                mostrarMensaje("CONSOLA NO MODIFICADA");
                cargarTabla();
            }
        } catch (NumberFormatException ex) {
            labelMensaje.setText("Ingrese números en los campos numéricos.");
        } catch (Exception ex) {
            labelMensaje.setText(ex.getMessage());
        }
    }

    public void limpiarConsola() {
        limpiarTienda();
        vBoxDatosTienda.setDisable(false);
        textFieldBuscarCodigo.setText("");
        labelMensaje.setText("-");
        labelPrefix.setDisable(false);
        comboBoxTipo.setValue(null);
        comboBoxTipo.setDisable(false);
        comboBoxTipo.setSkin(new ComboBoxListViewSkin<>(comboBoxTipo)); // recarga el promptText
        labelPrefix.setText("XX");
        textFieldCodigo.setText("");
        textFieldCodigo.setDisable(false);
        textFieldModelo.setText("");
        comboBoxRegion.setValue(null);
        comboBoxRegion.setSkin(new ComboBoxListViewSkin<>(comboBoxRegion));
        textFieldCosto.setText("");
        comboBoxEstado.setValue(null);
        comboBoxEstado.setSkin(new ComboBoxListViewSkin<>(comboBoxEstado));
        textAreaDescripcion.setText("");
        vBoxOriginal.setDisable(true);
        vBoxReacondicionada.setDisable(true);
        vBoxReplicaModerna.setDisable(true);
        datePickerLanzamiento.setValue(null);
        comboBoxConservacion.setValue(null);
        comboBoxConservacion.setSkin(new ComboBoxListViewSkin<>(comboBoxConservacion));
        spinnerMesesGarantia.getValueFactory().setValue(2);
        spinnerPiezasReemplazadas.getValueFactory().setValue(1);
        spinnerCantidadDeJuegos.getValueFactory().setValue(1);
        comboBoxSalidaVideo.setValue(null);
        comboBoxSalidaVideo.setSkin(new ComboBoxListViewSkin<>(comboBoxSalidaVideo));
        comboBoxTiendaAsociada.setValue(null);
        comboBoxTiendaAsociada.setSkin(new ComboBoxListViewSkin<>(comboBoxTiendaAsociada));
    }

    public void eliminarConsola() {
        try {
            Consola c = tableViewConsola.getSelectionModel().getSelectedItem();
            if (c == null) {
                labelMensaje.setText("¡Debes seleccionar una consola!");
                return;
            }
            boolean resp = new ConsolaRepository().eliminarConsola(c.getCodigo());
            if (resp) {
                mostrarMensaje("CONSOLA ELIMINADA");
                cargarTabla();
                limpiarConsola();
            } else {
                mostrarMensaje("CONSOLA NO ELIMINADA");
                cargarTabla();
            }
        } catch (Exception ex) {
            labelMensaje.setText(ex.getMessage());
        }
    }

    public void buscar() {
        try {
            String codigo = textFieldBuscarCodigo.getText();
            Consola c = new ConsolaRepository().obtenerConsola(codigo);
            if (c == null) {
                mostrarMensaje("Consola no encontrada.");
            } else {
                textFieldCodigo.setText(c.getCodigo().substring(4));
                textFieldCodigo.setDisable(true);
                labelPrefix.setDisable(true);
                textFieldModelo.setText(c.getModelo());
                comboBoxRegion.setValue(c.getRegion());
                textFieldCosto.setText(String.valueOf(c.getCosto()));
                comboBoxEstado.setValue(c.getEstado());
                if (c.getDescripcion() == null || c.getDescripcion().isBlank()) {
                    textAreaDescripcion.setText("");
                } else {
                    textAreaDescripcion.setText(c.getDescripcion());
                }
                vBoxOriginal.setDisable(true);
                vBoxReacondicionada.setDisable(true);
                vBoxReplicaModerna.setDisable(true);
                comboBoxTipo.setDisable(true);

                if (c instanceof Original ori) {
                    comboBoxTipo.setValue("ORIGINAL");
                    labelPrefix.setText("ORI");
                    vBoxOriginal.setDisable(false);
                    datePickerLanzamiento.setValue(ori.getFechaLanzamiento());
                    comboBoxConservacion.setValue(ori.getEstadoConservacion());
                } else if (c instanceof Reacondicionada rea) {
                    comboBoxTipo.setValue("REACONDICIONADA");
                    labelPrefix.setText("REA");
                    vBoxReacondicionada.setDisable(false);
                    spinnerMesesGarantia.getValueFactory().setValue(rea.getMesesGarantia());
                    spinnerPiezasReemplazadas.getValueFactory().setValue(rea.getPiezasReemplazadas());
                } else if (c instanceof ReplicaModerna rep) {
                    comboBoxTipo.setValue("REPLICA");
                    labelPrefix.setText("REP");
                    vBoxReplicaModerna.setDisable(false);
                    spinnerMesesGarantia.getValueFactory().setValue(rep.mesesGarantia());
                    spinnerCantidadDeJuegos.getValueFactory().setValue(rep.getCantidadJuegos());
                    comboBoxSalidaVideo.setValue(rep.getSalidaVideo());
                }
                comboBoxTiendaAsociada.setValue(c.getTienda());

                vBoxDatosTienda.setDisable(true);
                textFieldTelefono.setText(c.getTienda().getTelefono());
                textFieldCapacidad.setText(String.valueOf(c.getTienda().getCapacidadTotal()));
                textFieldNombreLocal.setText(c.getTienda().getNombre());
                textFieldRutTienda.setText(c.getTienda().getRut());
            }
        } catch (NumberFormatException ex) {
            labelMensaje.setText("Debe ingresar números para campos numéricos.");
        } catch (Exception ex) {
            labelMensaje.setText(ex.getMessage());
        }
    }

    public void listarTodo() {
        cargarTabla();
        mostrarMensaje("Tabla recargada correctamente.");
    }

}
