package cl.duoc.mediastock.controller;

import cl.duoc.mediastock.DAO.ArriendoDAO;
import cl.duoc.mediastock.DAO.AudioDAO;
import cl.duoc.mediastock.DAO.CableadoDAO;
import cl.duoc.mediastock.DAO.VideoDAO;
import cl.duoc.mediastock.model.Arrendador;
import cl.duoc.mediastock.model.Arriendo;
import cl.duoc.mediastock.model.Cableado;
import cl.duoc.mediastock.model.EquipoAudio;
import cl.duoc.mediastock.model.EquipoVideo;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.collections.transformation.FilteredList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.DatePicker;
import javafx.scene.control.Label;
import javafx.scene.control.Tab;
import javafx.scene.control.TabPane;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.VBox;

import java.net.URL;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.ResourceBundle;

/**
 * Controlador principal de la interfaz gráfica JavaFX (MainView.fxml).
 * Coordina la visualización en tablas, búsqueda en tiempo real, alta/baja de inventario
 * y el flujo completo de arriendos y devoluciones contra Oracle Cloud.
 */
public class MainController implements Initializable {

    // Contenedores de pestañas y paneles laterales dinámicos
    @FXML private TabPane tabPaneCategorias;
    @FXML private Tab tabAudio;
    @FXML private Tab tabVideo;
    @FXML private Tab tabCableado;
    @FXML private Tab tabArriendos;
    @FXML private Label lblEstado;

    @FXML private VBox panelInventario;
    @FXML private VBox panelArriendo;

    // Componentes de la tabla Equipos de Audio
    @FXML private TextField txtBuscarAudio;
    @FXML private TableView<EquipoAudio> tblAudio;
    @FXML private TableColumn<EquipoAudio, String> colAudioCodigo;
    @FXML private TableColumn<EquipoAudio, String> colAudioMarca;
    @FXML private TableColumn<EquipoAudio, String> colAudioNombre;
    @FXML private TableColumn<EquipoAudio, String> colAudioModelo;
    @FXML private TableColumn<EquipoAudio, String> colAudioEstado;
    @FXML private TableColumn<EquipoAudio, String> colAudioConexion;
    @FXML private TableColumn<EquipoAudio, Integer> colAudioCanales;

    // Componentes de la tabla Equipos de Video
    @FXML private TextField txtBuscarVideo;
    @FXML private TableView<EquipoVideo> tblVideo;
    @FXML private TableColumn<EquipoVideo, String> colVideoCodigo;
    @FXML private TableColumn<EquipoVideo, String> colVideoMarca;
    @FXML private TableColumn<EquipoVideo, String> colVideoNombre;
    @FXML private TableColumn<EquipoVideo, String> colVideoModelo;
    @FXML private TableColumn<EquipoVideo, String> colVideoEstado;
    @FXML private TableColumn<EquipoVideo, String> colVideoResolucion;
    @FXML private TableColumn<EquipoVideo, Integer> colVideoZoom;
    @FXML private TableColumn<EquipoVideo, Integer> colVideoBateria;

    // Componentes de la tabla Cableado
    @FXML private TextField txtBuscarCable;
    @FXML private TableView<Cableado> tblCableado;
    @FXML private TableColumn<Cableado, String> colCableCodigo;
    @FXML private TableColumn<Cableado, String> colCableMarca;
    @FXML private TableColumn<Cableado, String> colCableNombre;
    @FXML private TableColumn<Cableado, String> colCableModelo;
    @FXML private TableColumn<Cableado, String> colCableEstado;
    @FXML private TableColumn<Cableado, String> colCableTipo;
    @FXML private TableColumn<Cableado, Double> colCableLargo;

    // Componentes de la tabla Gestión de Arriendos
    @FXML private TableView<Arriendo> tblArriendos;
    @FXML private TableColumn<Arriendo, Integer> colArrId;
    @FXML private TableColumn<Arriendo, String> colArrRut;
    @FXML private TableColumn<Arriendo, String> colArrNombre;
    @FXML private TableColumn<Arriendo, String> colArrCodigo;
    @FXML private TableColumn<Arriendo, String> colArrCategoria;
    @FXML private TableColumn<Arriendo, LocalDate> colArrInicio;
    @FXML private TableColumn<Arriendo, LocalDate> colArrTermino;
    @FXML private TableColumn<Arriendo, Integer> colArrDias;
    @FXML private TableColumn<Arriendo, Double> colArrTotal;
    @FXML private TableColumn<Arriendo, String> colArrEstado;

    // Campos del formulario lateral de Inventario
    @FXML private ComboBox<String> cmbCategoria;
    @FXML private TextField txtCodigo;
    @FXML private TextField txtMarca;
    @FXML private TextField txtNombre;
    @FXML private TextField txtModelo;
    @FXML private ComboBox<String> cmbEstado;
    @FXML private Label lblDato1;
    @FXML private TextField txtDato1;
    @FXML private Label lblDato2;
    @FXML private TextField txtDato2;
    @FXML private Label lblDato3;
    @FXML private TextField txtDato3;
    @FXML private Button btnGuardar;
    @FXML private Button btnEliminar;
    @FXML private Button btnLimpiar;

    // Campos del formulario lateral de Arriendos
    @FXML private TextField txtArrRut;
    @FXML private TextField txtArrNombre;
    @FXML private TextField txtArrDireccion;
    @FXML private TextField txtArrTelefono;
    @FXML private ComboBox<String> cmbArrCategoria;
    @FXML private TextField txtArrCodigoEquipo;
    @FXML private DatePicker dpFechaInicio;
    @FXML private DatePicker dpFechaTermino;
    @FXML private Label lblPrecioCalculado;

    // Instancias de los DAOs para comunicación con Oracle
    private final AudioDAO audioDAO = new AudioDAO();
    private final VideoDAO videoDAO = new VideoDAO();
    private final CableadoDAO cableadoDAO = new CableadoDAO();
    private final ArriendoDAO arriendoDAO = new ArriendoDAO();

    // Listas observables que sincronizan automáticamente los datos con las TableView
    private final ObservableList<EquipoAudio> listaAudio = FXCollections.observableArrayList();
    private final ObservableList<EquipoVideo> listaVideo = FXCollections.observableArrayList();
    private final ObservableList<Cableado> listaCableado = FXCollections.observableArrayList();
    private final ObservableList<Arriendo> listaArriendos = FXCollections.observableArrayList();

    // Envoltorios de filtrado para las búsquedas por texto en inventario
    private FilteredList<EquipoAudio> filtroAudio;
    private FilteredList<EquipoVideo> filtroVideo;
    private FilteredList<Cableado> filtroCableado;

    /**
     * Se ejecuta automáticamente al cargar el FXML.
     * Inicializa combos, fechas por defecto, listeners de cambio de pestaña, columnas y datos iniciales.
     */
    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        cmbCategoria.setItems(FXCollections.observableArrayList("Audio", "Video", "Cableado"));
        cmbCategoria.getSelectionModel().selectFirst();

        cmbArrCategoria.setItems(FXCollections.observableArrayList("Audio", "Video", "Cableado"));
        cmbArrCategoria.getSelectionModel().selectFirst();

        cmbEstado.setItems(FXCollections.observableArrayList("EN BODEGA", "ARRENDADO", "DEVUELTO", "EN REVISIÓN"));
        cmbEstado.getSelectionModel().selectFirst();

        // Valores iniciales para el formulario de arriendo (1 día desde hoy)
        dpFechaInicio.setValue(LocalDate.now());
        dpFechaTermino.setValue(LocalDate.now().plusDays(1));

        // Listener que intercambia el formulario derecho según si el usuario está en Inventario o en Arriendos
        tabPaneCategorias.getSelectionModel().selectedItemProperty().addListener((obs, oldTab, newTab) -> {
            boolean esArriendo = (newTab == tabArriendos);
            panelInventario.setVisible(!esArriendo);
            panelInventario.setManaged(!esArriendo);
            panelArriendo.setVisible(esArriendo);
            panelArriendo.setManaged(esArriendo);
        });

        actualizarEtiquetasFormulario("Audio");
        handleRecalcularPrecio(null);
        configurarColumnas();
        configurarFiltros();
        cargarDatosDesdeBD();
    }

    /**
     * Enlaza cada columna de las 4 tablas con el atributo correspondiente de su clase modelo.
     */
    private void configurarColumnas() {
        colAudioCodigo.setCellValueFactory(new PropertyValueFactory<>("codigo"));
        colAudioMarca.setCellValueFactory(new PropertyValueFactory<>("marca"));
        colAudioNombre.setCellValueFactory(new PropertyValueFactory<>("nombre"));
        colAudioModelo.setCellValueFactory(new PropertyValueFactory<>("modelo"));
        colAudioEstado.setCellValueFactory(new PropertyValueFactory<>("estado"));
        colAudioConexion.setCellValueFactory(new PropertyValueFactory<>("tipoConexion"));
        colAudioCanales.setCellValueFactory(new PropertyValueFactory<>("cantCanales"));

        colVideoCodigo.setCellValueFactory(new PropertyValueFactory<>("codigo"));
        colVideoMarca.setCellValueFactory(new PropertyValueFactory<>("marca"));
        colVideoNombre.setCellValueFactory(new PropertyValueFactory<>("nombre"));
        colVideoModelo.setCellValueFactory(new PropertyValueFactory<>("modelo"));
        colVideoEstado.setCellValueFactory(new PropertyValueFactory<>("estado"));
        colVideoResolucion.setCellValueFactory(new PropertyValueFactory<>("resolucion"));
        colVideoZoom.setCellValueFactory(new PropertyValueFactory<>("zoom"));
        colVideoBateria.setCellValueFactory(new PropertyValueFactory<>("bateria"));

        colCableCodigo.setCellValueFactory(new PropertyValueFactory<>("codigo"));
        colCableMarca.setCellValueFactory(new PropertyValueFactory<>("marca"));
        colCableNombre.setCellValueFactory(new PropertyValueFactory<>("nombre"));
        colCableModelo.setCellValueFactory(new PropertyValueFactory<>("modelo"));
        colCableEstado.setCellValueFactory(new PropertyValueFactory<>("estado"));
        colCableTipo.setCellValueFactory(new PropertyValueFactory<>("tipoCable"));
        colCableLargo.setCellValueFactory(new PropertyValueFactory<>("largoCable"));

        colArrId.setCellValueFactory(new PropertyValueFactory<>("idArriendo"));
        colArrRut.setCellValueFactory(new PropertyValueFactory<>("rutArrendador"));
        colArrNombre.setCellValueFactory(new PropertyValueFactory<>("nombreArrendador"));
        colArrCodigo.setCellValueFactory(new PropertyValueFactory<>("codigoImplemento"));
        colArrCategoria.setCellValueFactory(new PropertyValueFactory<>("categoria"));
        colArrInicio.setCellValueFactory(new PropertyValueFactory<>("fechaInicio"));
        colArrTermino.setCellValueFactory(new PropertyValueFactory<>("fechaTermino"));
        colArrDias.setCellValueFactory(new PropertyValueFactory<>("dias"));
        colArrTotal.setCellValueFactory(new PropertyValueFactory<>("totalPagar"));
        colArrEstado.setCellValueFactory(new PropertyValueFactory<>("estadoArriendo"));
    }

    /**
     * Asocia las listas observables y sus filtros a cada TableView.
     */
    private void configurarFiltros() {
        filtroAudio = new FilteredList<>(listaAudio, p -> true);
        tblAudio.setItems(filtroAudio);

        filtroVideo = new FilteredList<>(listaVideo, p -> true);
        tblVideo.setItems(filtroVideo);

        filtroCableado = new FilteredList<>(listaCableado, p -> true);
        tblCableado.setItems(filtroCableado);

        tblArriendos.setItems(listaArriendos);
    }

    /**
     * Consulta las 4 tablas en Oracle Cloud y actualiza la interfaz gráfica y la barra de estado.
     */
    private void cargarDatosDesdeBD() {
        listaAudio.setAll(audioDAO.listarTodos());
        listaVideo.setAll(videoDAO.listarTodos());
        listaCableado.setAll(cableadoDAO.listarTodos());
        listaArriendos.setAll(arriendoDAO.listarTodos());

        int total = listaAudio.size() + listaVideo.size() + listaCableado.size();
        lblEstado.setText("Inventario actualizado desde Oracle (" + total + " implementos, " + listaArriendos.size() + " arriendos).");
    }

    /**
     * Recalcula y muestra el monto estimado en tiempo real cada vez que cambia la categoría o las fechas.
     */
    @FXML
    void handleRecalcularPrecio(ActionEvent event) {
        String cat = cmbArrCategoria.getValue();
        LocalDate inicio = dpFechaInicio.getValue();
        LocalDate termino = dpFechaTermino.getValue();

        if (cat == null || inicio == null || termino == null) return;

        long dias = ChronoUnit.DAYS.between(inicio, termino);
        if (dias <= 0) dias = 1;

        double tarifa = Arriendo.obtenerTarifaDiaria(cat);
        double total = dias * tarifa;
        lblPrecioCalculado.setText(String.format("Total estimado: $%,.0f (%d %s)", total, dias, dias == 1 ? "día" : "días"));
    }

    /**
     * Valida los datos del formulario de arriendo, normaliza el código del equipo (ej. S5863 -> S-5863),
     * construye el objeto Arrendador y persiste la transacción en Oracle.
     */
    @FXML
    void handleConfirmarArriendo(ActionEvent event) {
        try {
            String rut = txtArrRut.getText().trim().toUpperCase();
            String nombre = txtArrNombre.getText().trim();
            String direccion = txtArrDireccion.getText().trim();
            int telefono = Integer.parseInt(txtArrTelefono.getText().trim());
            String categoria = cmbArrCategoria.getValue();
            String codigoEquipo = txtArrCodigoEquipo.getText().trim().toUpperCase();
            LocalDate inicio = dpFechaInicio.getValue();
            LocalDate termino = dpFechaTermino.getValue();

            // Normaliza el código si el usuario omitió el guion (ej: S5863 -> S-5863)
            if (codigoEquipo.matches("^[A-Z]\\d{4}$")) {
                codigoEquipo = codigoEquipo.charAt(0) + "-" + codigoEquipo.substring(1);
            }

            if (codigoEquipo.isEmpty() || inicio == null || termino == null) {
                mostrarAlerta(Alert.AlertType.WARNING, "Datos incompletos", "Ingresa el código del equipo y ambas fechas.");
                return;
            }
            if (termino.isBefore(inicio)) {
                mostrarAlerta(Alert.AlertType.WARNING, "Fechas inválidas", "La fecha de término no puede ser anterior a la fecha de inicio.");
                return;
            }

            // Ejecuta las validaciones de negocio de la clase Arrendador
            Arrendador arrendador = new Arrendador(nombre, rut, direccion, telefono);

            boolean registrado = arriendoDAO.registrarArriendo(arrendador, codigoEquipo, categoria, inicio, termino);
            if (registrado) {
                cargarDatosDesdeBD();
                handleLimpiarArriendo(null);
                lblEstado.setText("Arriendo registrado para " + arrendador.getNombre() + " (Equipo " + codigoEquipo + ").");
            } else {
                mostrarAlerta(Alert.AlertType.ERROR, "Error en Oracle", "No se pudo guardar el arriendo. Revisa la consola.");
            }
        } catch (NumberFormatException e) {
            mostrarAlerta(Alert.AlertType.WARNING, "Teléfono inválido", "El teléfono debe ser un número de 9 dígitos.");
        } catch (IllegalArgumentException e) {
            mostrarAlerta(Alert.AlertType.WARNING, "Validación de arriendo", e.getMessage());
        }
    }

    /**
     * Procesa la devolución de un contrato seleccionado en la tabla de arriendos,
     * liberando el equipo en su tabla de inventario correspondiente.
     */
    @FXML
    void handleDevolverArriendo(ActionEvent event) {
        Arriendo sel = tblArriendos.getSelectionModel().getSelectedItem();
        if (sel == null) {
            lblEstado.setText("Selecciona un arriendo activo en la tabla para registrar su devolución.");
            return;
        }
        if (!"ACTIVO".equalsIgnoreCase(sel.getEstadoArriendo())) {
            mostrarAlerta(Alert.AlertType.INFORMATION, "Arriendo ya finalizado", "Este arriendo ya fue devuelto anteriormente.");
            return;
        }

        if (arriendoDAO.devolverArriendo(sel.getIdArriendo(), sel.getCodigoImplemento(), sel.getCategoria())) {
            cargarDatosDesdeBD();
            lblEstado.setText("Devolución registrada. Equipo " + sel.getCodigoImplemento() + " actualizado a DEVUELTO.");
        } else {
            mostrarAlerta(Alert.AlertType.ERROR, "Error en Oracle", "No se pudo registrar la devolución.");
        }
    }

    /**
     * Limpia los campos del formulario de arriendo y restablece las fechas al día actual.
     */
    @FXML
    void handleLimpiarArriendo(ActionEvent event) {
        txtArrRut.clear();
        txtArrNombre.clear();
        txtArrDireccion.clear();
        txtArrTelefono.clear();
        txtArrCodigoEquipo.clear();
        dpFechaInicio.setValue(LocalDate.now());
        dpFechaTermino.setValue(LocalDate.now().plusDays(1));
        handleRecalcularPrecio(null);
    }

    @FXML
    void handleCambioCategoria(ActionEvent event) {
        actualizarEtiquetasFormulario(cmbCategoria.getValue());
    }

    /**
     * Adapta las etiquetas y campos habilitados del formulario de inventario según la subclase elegida.
     */
    private void actualizarEtiquetasFormulario(String categoria) {
        if ("Audio".equals(categoria)) {
            lblDato1.setText("Tipo Conexión (CABLEADO/INALAMBRICO):");
            txtDato1.setPromptText("CABLEADO");
            lblDato2.setText("Cant. Canales (1 - 32):");
            txtDato2.setPromptText("Ej: 8");
            lblDato3.setDisable(true);
            txtDato3.setDisable(true);
            txtDato3.clear();
        } else if ("Video".equals(categoria)) {
            lblDato1.setText("Resolución (HD / FULL HD / 4K):");
            txtDato1.setPromptText("FULL HD");
            lblDato2.setText("Zoom óptico (1 - 50):");
            txtDato2.setPromptText("Ej: 20");
            lblDato3.setDisable(false);
            txtDato3.setDisable(false);
            lblDato3.setText("Batería hrs (1 - 50):");
            txtDato3.setPromptText("Ej: 6");
        } else {
            lblDato1.setText("Tipo Cable (AUDIO/VIDEO/DATOS/CARGA/ALIMENTACION):");
            txtDato1.setPromptText("AUDIO");
            lblDato2.setText("Largo Cable en metros (0.5 - 100):");
            txtDato2.setPromptText("Ej: 10.0");
            lblDato3.setDisable(true);
            txtDato3.setDisable(true);
            txtDato3.clear();
        }
    }

    /**
     * Valida los datos de un nuevo implemento (Audio, Video o Cableado) y lo inserta en Oracle.
     */
    @FXML
    void handleGuardar(ActionEvent event) {
        String categoria = cmbCategoria.getValue();
        String codigo = txtCodigo.getText().trim().toUpperCase();
        String marca = txtMarca.getText().trim();
        String nombre = txtNombre.getText().trim();
        String modelo = txtModelo.getText().trim();
        String estado = cmbEstado.getValue();
        String dato1 = txtDato1.getText().trim().toUpperCase();
        String dato2 = txtDato2.getText().trim();
        String dato3 = txtDato3.getText().trim();

        if (codigo.isEmpty() || marca.isEmpty() || nombre.isEmpty() || modelo.isEmpty() || dato1.isEmpty() || dato2.isEmpty()
                || ("Video".equals(categoria) && dato3.isEmpty())) {
            mostrarAlerta(Alert.AlertType.WARNING, "Campos incompletos",
                    "Completa todos los campos obligatorios antes de guardar.");
            return;
        }

        try {
            boolean guardado = false;

            switch (categoria) {
                case "Audio" -> {
                    int canales = Integer.parseInt(dato2);
                    EquipoAudio audio = new EquipoAudio(codigo, marca, nombre, modelo, estado, dato1, canales);
                    audio.setTipoConexion(dato1);
                    audio.setCantCanales(canales);
                    guardado = audioDAO.agregar(audio);
                    tabPaneCategorias.getSelectionModel().select(tabAudio);
                }
                case "Video" -> {
                    int zoom = Integer.parseInt(dato2);
                    int bateria = Integer.parseInt(dato3);
                    EquipoVideo video = new EquipoVideo(codigo, marca, nombre, modelo, estado, dato1, zoom, bateria);
                    guardado = videoDAO.agregar(video);
                    tabPaneCategorias.getSelectionModel().select(tabVideo);
                }
                case "Cableado" -> {
                    double largo = Double.parseDouble(dato2);
                    Cableado cable = new Cableado(codigo, marca, nombre, modelo, estado, dato1, largo);
                    cable.setTipoCable(dato1);
                    cable.setLargoCable(largo);
                    guardado = cableadoDAO.agregar(cable);
                    tabPaneCategorias.getSelectionModel().select(tabCableado);
                }
            }

            if (guardado) {
                cargarDatosDesdeBD();
                handleLimpiar(null);
                lblEstado.setText("Implemento " + codigo + " guardado en Oracle.");
            } else {
                mostrarAlerta(Alert.AlertType.ERROR, "Error en Oracle",
                        "No se pudo insertar el registro en la base de datos. Revisa la consola para ver el detalle SQL.");
            }

        } catch (NumberFormatException e) {
            mostrarAlerta(Alert.AlertType.WARNING, "Dato numérico inválido",
                    "Revisa que canales, zoom, batería o largo sean números válidos.");
        } catch (IllegalArgumentException e) {
            mostrarAlerta(Alert.AlertType.WARNING, "Validación de modelo", e.getMessage());
        }
    }

    /**
     * Elimina de Oracle el implemento seleccionado en la tabla de inventario activa.
     */
    @FXML
    void handleEliminar(ActionEvent event) {
        Tab pestanaActiva = tabPaneCategorias.getSelectionModel().getSelectedItem();
        boolean eliminado = false;
        String codigoEliminado = "";

        if (pestanaActiva == tabAudio) {
            EquipoAudio sel = tblAudio.getSelectionModel().getSelectedItem();
            if (sel != null) {
                codigoEliminado = sel.getCodigo();
                eliminado = audioDAO.eliminar(codigoEliminado);
            }
        } else if (pestanaActiva == tabVideo) {
            EquipoVideo sel = tblVideo.getSelectionModel().getSelectedItem();
            if (sel != null) {
                codigoEliminado = sel.getCodigo();
                eliminado = videoDAO.eliminar(codigoEliminado);
            }
        } else if (pestanaActiva == tabCableado) {
            Cableado sel = tblCableado.getSelectionModel().getSelectedItem();
            if (sel != null) {
                codigoEliminado = sel.getCodigo();
                eliminado = cableadoDAO.eliminar(codigoEliminado);
            }
        }

        if (eliminado) {
            cargarDatosDesdeBD();
            lblEstado.setText("Implemento " + codigoEliminado + " eliminado de Oracle.");
        } else {
            lblEstado.setText("Selecciona una fila en la tabla activa antes de eliminar.");
        }
    }

    // Métodos de filtrado en memoria para cada categoría de inventario
    @FXML
    void handleBuscarAudio(ActionEvent event) {
        String f = txtBuscarAudio.getText().trim().toLowerCase();
        filtroAudio.setPredicate(item -> f.isEmpty()
                || item.getCodigo().toLowerCase().contains(f)
                || item.getMarca().toLowerCase().contains(f)
                || item.getNombre().toLowerCase().contains(f));
    }

    @FXML
    void handleBuscarVideo(ActionEvent event) {
        String f = txtBuscarVideo.getText().trim().toLowerCase();
        filtroVideo.setPredicate(item -> f.isEmpty()
                || item.getCodigo().toLowerCase().contains(f)
                || item.getMarca().toLowerCase().contains(f)
                || item.getNombre().toLowerCase().contains(f));
    }

    @FXML
    void handleBuscarCable(ActionEvent event) {
        String f = txtBuscarCable.getText().trim().toLowerCase();
        filtroCableado.setPredicate(item -> f.isEmpty()
                || item.getCodigo().toLowerCase().contains(f)
                || item.getMarca().toLowerCase().contains(f)
                || item.getTipoCable().toLowerCase().contains(f));
    }

    /**
     * Limpia los filtros de búsqueda y recarga todos los registros desde Oracle Cloud.
     */
    @FXML
    void handleRefrescar(ActionEvent event) {
        txtBuscarAudio.clear();
        txtBuscarVideo.clear();
        txtBuscarCable.clear();
        filtroAudio.setPredicate(p -> true);
        filtroVideo.setPredicate(p -> true);
        filtroCableado.setPredicate(p -> true);
        cargarDatosDesdeBD();
    }

    /**
     * Limpia los campos de entrada del formulario de inventario.
     */
    @FXML
    void handleLimpiar(ActionEvent event) {
        txtCodigo.clear();
        txtMarca.clear();
        txtNombre.clear();
        txtModelo.clear();
        txtDato1.clear();
        txtDato2.clear();
        txtDato3.clear();
        lblEstado.setText("Formulario limpio.");
    }

    /**
     * Utilidad centralizada para desplegar ventanas modales de advertencia, error o información.
     */
    private void mostrarAlerta(Alert.AlertType tipo, String titulo, String mensaje) {
        Alert alert = new Alert(tipo);
        alert.setTitle(titulo);
        alert.setHeaderText(null);
        alert.setContentText(mensaje);
        alert.showAndWait();
    }
}