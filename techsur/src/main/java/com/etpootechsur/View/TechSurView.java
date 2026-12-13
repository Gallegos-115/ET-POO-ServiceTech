package com.etpootechsur.View;

import java.util.List;

import com.etpootechsur.Controlador.ControllerCliente;
import com.etpootechsur.Controlador.ControllerDispositivo;
import com.etpootechsur.Model.Cliente;
import com.etpootechsur.Model.Dispositivo;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.collections.transformation.FilteredList;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.CheckBox;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.ListCell;
import javafx.scene.control.ListView;
import javafx.scene.control.Tab;
import javafx.scene.control.TabPane;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.VBox;

public class TechSurView  extends VBox{

    private static final List<String> ESTADOS_ORDENADOS = List.of(
            "Recibido",
            "En diagnóstico",
            "En reparación",
            "Listo",
            "Entregado"
    );

    private final ControllerDispositivo controllerDispositivo;
    private final ControllerCliente controllerCliente;

    private final ObservableList<Dispositivo> dispositivoobs = FXCollections.observableArrayList();
    private final FilteredList<Dispositivo> dispositivosFiltrados = new FilteredList<>(dispositivoobs, d -> true);
    private final ObservableList<Cliente> clienteobs = FXCollections.observableArrayList();

    private final ListView<Dispositivo> listarDipositivos = new ListView<>(dispositivoobs);
    private final ListView<Cliente> listaClientes = new ListView<>(clienteobs);

    private final TextArea areaDetalle = new TextArea();

    private final Label lblKpiTotal = new Label("0");
    private final Label lblKpiActivos = new Label("0");
    private final Label lblKpiListos = new Label("0");
    private final Label lblKpiEntregados = new Label("0");

    public TechSurView(){
        this.controllerDispositivo = new ControllerDispositivo();
        this.controllerCliente = new ControllerCliente();

        setPadding(new Insets(12));
        setSpacing(10);
        setStyle("-fx-background-color: #11151C;");

        TabPane tabpane = new TabPane();
        tabpane.setTabClosingPolicy(TabPane.TabClosingPolicy.UNAVAILABLE);
        
        Tab tabDispositivo = new Tab("Dipositivos", construirPanelDispositivos());
        Tab tabClientes = new Tab("Clientes", construirPanelClientes());
        tabpane.getTabs().addAll(tabDispositivo, tabClientes);

        VBox.setVgrow(tabpane, Priority.ALWAYS);
        getChildren().add(tabpane);

        refrescarDispositivos();
        refrescarClientes();

    }
        private VBox construirPanelDispositivos(){
            VBox panel = new VBox(10);
            panel.setPadding(new Insets(10));

            HBox barraKpi = new HBox(10,
                crearTarjetaKpi("Total", lblKpiTotal, "#2B5B84  "),
                crearTarjetaKpi("En proceso", lblKpiActivos, "#9A5B13"),
                crearTarjetaKpi("Listos", lblKpiListos, "#1E6B4B"),
                crearTarjetaKpi("Entregados", lblKpiEntregados, "#3A3F47")


            );

            ComboBox<String> cmbTipo = new ComboBox<>(FXCollections.observableArrayList("Consola", "Notebook", "Smartphone"));
            cmbTipo.setValue("Consola");

            TextField txtId = new TextField(); 
            txtId.setPromptText("Código / ID (Ej: NB-01)");

            TextField txtMarca = new TextField();
            txtMarca.setPromptText("Marca");

            TextField txtModelo = new TextField();
            txtModelo.setPromptText("Modelo");

            TextField txtanio = new TextField();
            txtanio.setPromptText("Año: (Ej: 2023)");

            ComboBox<String> cmbEstado = new ComboBox<>(
                FXCollections.observableArrayList("Ingresado", "En revisión", "Reparado", "Entregado"));
                cmbEstado.setValue("Ingresado");

            TextField txtCostoBase = new TextField();
            txtCostoBase.setPromptText("Costo base diagnóstico");
            
            TextField txtGeneracion = new TextField();
            txtGeneracion.setPromptText("Genneración (Ej: Gen 9)");
            CheckBox chkLector = new CheckBox("Tiene lector disco");
            TextField txtMandos = new TextField();
            txtMandos.setPromptText("Mandos Incluidos");

            TextField txtPulgadas = new TextField();
            txtPulgadas.setPromptText("Pulgadas (Ej: 15.6)");
            TextField txtRam = new TextField();
            txtRam.setPromptText("Ram Gb (Ej: 16)");
            TextField txtAlmacenamientoNote = new TextField();
            txtAlmacenamientoNote.setPromptText("Almacenamiento (Ej: SSD NVME 512GB)");

            TextField txtAlmacenamientoSmart = new TextField();
            txtAlmacenamientoSmart.setPromptText("Almacenamineto GB (Ej: 128)");
            TextField txtBateria = new TextField();
            txtBateria.setPromptText("Batería % (0-100)");
            CheckBox chk5G = new CheckBox("Soporte 5G");
            chk5G.setStyle("-fx-text-fill: #E2E8F0;");
            chkLector.setStyle("-fx-text-fill: #E2E8F0;");

            GridPane grid = new GridPane();
            grid.setHgap(8);
            grid.setVgap(8);
            grid.setStyle("-fx-background-color: #1A202C; -fx-background-radius: 6;");

            grid.add(etiquetaClara("Tipo:"), 0, 0);
            grid.add(cmbTipo, 1, 0);
            grid.add(etiquetaClara("ID:"), 2, 0);
            grid.add(txtId, 3, 0);
            
            grid.add(etiquetaClara("Marca:"), 0, 1);
            grid.add(txtMarca, 1, 1);
            grid.add(etiquetaClara("Modelo:"), 2, 1);
            grid.add(txtModelo, 3, 1);

            grid.add(etiquetaClara("Año:"), 0, 2);
            grid.add(txtanio, 1, 2);
            grid.add(etiquetaClara("Estado:"), 2, 2);
            grid.add(cmbEstado, 3, 2);

            grid.add(etiquetaClara("Costo base"), 0, 3);
            grid.add(txtCostoBase, 1, 3);

            Label lblExtra1 = etiquetaClara("Generación");
            Label lblExtra2 = etiquetaClara("Mandos");
            Label lblExtra3 = etiquetaClara("Lector");

            grid.add(lblExtra1, 0, 4);
            grid.add(txtGeneracion, 1, 4);
            grid.add(lblExtra2, 2, 4);
            grid.add(txtMandos, 3, 4);
            grid.add(lblExtra3, 0, 5);
            grid.add(chkLector, 1, 5);

            Runnable actualizarCamposTipo = () -> {
                String tipo = cmbTipo.getValue();
                grid.getChildren().removeAll(
                    lblExtra1, txtGeneracion, lblExtra2, txtMandos, lblExtra3, chkLector,
                    txtPulgadas, txtRam, txtAlmacenamientoNote,
                    txtAlmacenamientoSmart, txtBateria, chk5G);

                    if ("Consola".equals(tipo)) {
                        lblExtra1.setText("Generación:");
                        lblExtra2.setText("Mandos:");
                        lblExtra3.setText("Lector:");

                        grid.add(lblExtra1, 0, 4);
                        grid.add(txtGeneracion, 1, 4);
                        grid.add(lblExtra2, 2, 4);
                        grid.add(txtMandos, 3, 4);
                        grid.add(lblExtra3, 0, 5);
                        grid.add(chkLector, 1, 5);
                    }else if ("Notebook".equals(tipo)) {
                        lblExtra1.setText("Pulgadas:");
                        lblExtra2.setText("Ram (Gb):");
                        lblExtra3.setText("Almacenamiento:");

                        grid.add(lblExtra1, 0, 4);
                        grid.add(txtPulgadas, 1, 4);
                        grid.add(lblExtra2, 2, 4);
                        grid.add(txtRam, 3, 4);
                        grid.add(lblExtra3, 0, 5);
                        grid.add(txtAlmacenamientoNote, 1, 5);
                    }else{
                        lblExtra1.setText("Almacenamiento (Gb):");
                        lblExtra2.setText("Batería (%):");
                        lblExtra3.setText("Conectividad:");

                        grid.add(lblExtra1, 0, 4);
                        grid.add(txtAlmacenamientoSmart, 1, 4);
                        grid.add(lblExtra2, 2, 4);
                        grid.add(txtBateria, 3, 4);
                        grid.add(lblExtra3, 0, 5);
                        grid.add(chk5G, 1, 5);
                    }
            };
            cmbTipo.setOnAction(e -> actualizarCamposTipo.run());

            Button btnGuardar = new Button("Guardar");
            btnGuardar.setOnAction(e -> {
                try {
                    String tipo = cmbTipo.getValue();
                    String id = txtId.getText().trim();
                    String marca = txtMarca.getText().trim();
                    String modelo = txtModelo.getText().trim();
                    int anio = Integer.parseInt(txtanio.getText().trim());
                    String estado = cmbEstado.getValue();
                    Double costoBase = Double.parseDouble(txtCostoBase.getText().trim());

                    Dispositivo nuevo = null;
                    if("Consola".equals(tipo)){
                    int mandos = Integer.parseInt(txtMandos.getText().trim());
                    nuevo = controllerDispositivo.crearConsola(id, marca, modelo, anio, estado, costoBase, txtGeneracion.getText().trim(), chkLector.isSelected(), mandos);                    
                    }else if ("Notebook".equals(tipo)) {
                        double pulgadas = Double.parseDouble(txtPulgadas.getText().trim());
                        int ram = Integer.parseInt(txtRam.getText().trim());
                        nuevo = controllerDispositivo.crearNotebook(id, marca, modelo, anio, estado, costoBase, pulgadas, ram, txtAlmacenamientoNote.getText().trim());
                    }else if ("Smartphone".equals(tipo)) {
                        int almacenamineto = Integer.parseInt(txtAlmacenamientoSmart.getText().trim());
                        int bateria = Integer.parseInt(txtBateria.getText().trim());
                        nuevo = controllerDispositivo.crearSmartphone(id, marca, modelo, anio, estado, costoBase, almacenamineto, bateria, chk5G.isSelected());
                    }

                    if (nuevo != null && controllerDispositivo.GuardarDispositivo(nuevo)){
                        mostrarAlerta(Alert.AlertType.INFORMATION, "Dispositivo guardado correctamente.");
                        refrescarDispositivos();
                    }else{
                        mostrarAlerta(Alert.AlertType.ERROR, "No se pudo guardar el dispositivo.");
                    }
                } catch (NumberFormatException ex) {
                    mostrarAlerta(Alert.AlertType.WARNING, "Revise que los campos numericos esten correctos (año, costo, ram, bateria y etc.)");
                }
            });

            Button btnAvanzarEstado = new Button("Avanzar Estado");
            btnAvanzarEstado.setOnAction(e -> {
                Dispositivo seleccion = listarDipositivos.getSelectionModel().getSelectedItem();
                if (seleccion == null) {
                mostrarAlerta(Alert.AlertType.WARNING, "Seleccione un dispositivo de la lista.");
                return;
                }
                String actual = normalizarEstado(seleccion.getEstado());
                if ("Entregado".equals(actual)) {
                    mostrarAlerta(Alert.AlertType.ERROR, "El dispositivo ya se encuentra 'Entregado'");
                    return;
                }
                int idxActual = ESTADOS_ORDENADOS.indexOf(actual);
                if (idxActual < 0 || idxActual >= ESTADOS_ORDENADOS.size() - 1) {
                    mostrarAlerta(Alert.AlertType.WARNING, "No es posible avanzar desde el estado actual: " + actual);
                }
                String siguiente = ESTADOS_ORDENADOS.get(idxActual + 1);
                if (controllerDispositivo.CambiarEstado(seleccion, siguiente)) {
                    refrescarDispositivos();
                }else{
                    mostrarAlerta(Alert.AlertType.ERROR, "No se puede actualizar el estado a '" + siguiente + "'.");
                }
            });

            Button BtnEstado = new Button("Aplicar estado seleccionado");
            BtnEstado.setOnAction(e -> {
                Dispositivo seleccion = listarDipositivos.getSelectionModel().getSelectedItem();
                if (seleccion == null) {
                mostrarAlerta(Alert.AlertType.WARNING, "Seleccione un dispositivo de la lista.");
                return;
                }
                String actual = normalizarEstado(seleccion.getEstado());
                String destino = normalizarEstado(cmbEstado.getValue());

                if("Entregado".equals(actual)){
                    mostrarAlerta(Alert.AlertType.ERROR, "Operación bloqueada: un dispositivo 'Entregado' no puede modificarse.");
                    return;
                }

                int idxActual = ESTADOS_ORDENADOS.indexOf(actual);
                int idxDestino = ESTADOS_ORDENADOS.indexOf(destino);
                if (idxDestino != idxActual + 1) {
                    String esperado = (idxActual >= 0 && idxActual < ESTADOS_ORDENADOS.size() -1) ? ESTADOS_ORDENADOS.get(idxActual + 1) : "Ninguno";
                    mostrarAlerta(Alert.AlertType.WARNING, "Avance secuencial obligatorio: desde '" + actual + "' solo puedes avanzar a '" + esperado + "'.");
                    return;
                }

                if (controllerDispositivo.CambiarEstado(seleccion, destino)) {
                    refrescarDispositivos();
                }else{
                    mostrarAlerta(Alert.AlertType.ERROR, "No se pudo actualizar el estado.");
                }
            });

            Button btnRefrescar = new Button("Actualizar lista");
            btnRefrescar.setOnAction(e -> refrescarDispositivos());

            ComboBox<String> cmbFiltro = new ComboBox<>();
            cmbFiltro.getItems().add("Todos");
            cmbFiltro.getItems().addAll(ESTADOS_ORDENADOS);
            cmbFiltro.setValue("Todos");
            cmbFiltro.valueProperty().addListener((obs, oldval, nuevoFiltro) ->
            dispositivosFiltrados.setPredicate(item -> {
                if (nuevoFiltro == null || "Todos".equals(nuevoFiltro)) {
                    return true;
                }
                return nuevoFiltro.equals(normalizarEstado(item.getEstado()));
            }));

            Button btnPresupuesto = new Button("Ver Presupuesto y garantía");
            btnPresupuesto.setOnAction(e -> {
                Dispositivo seleccion = listarDipositivos.getSelectionModel().getSelectedItem();
                if (seleccion == null) {
                    mostrarAlerta(Alert.AlertType.WARNING, "Seleccione un dispositivo de la lista");
                    return;
                }
                double total = controllerDispositivo.CalcularPresupuesto(seleccion);
                int dias = controllerDispositivo.obtenerDiaGarantia(seleccion);
                String resumen = controllerDispositivo.ObtenerResumenGarantia(seleccion);
                areaDetalle.setText(resumen + "Detalle: " + seleccion.getDetalles()
                + " Días garantía: " + dias + " Presupuesto calculado: $" + total);
            });

            Button btnEliminar = new Button("Eliminar");
            btnEliminar.setOnAction(e -> {
                Dispositivo seleccion = listarDipositivos.getSelectionModel().getSelectedItem();
                if (seleccion == null) {
                    mostrarAlerta(Alert.AlertType.WARNING, "Seleecione un dispositvo para eliminar");
                    return;
                }
                if ("Entregado".equals(normalizarEstado(seleccion.getEstado()))) {
                    mostrarAlerta(Alert.AlertType.ERROR, "No se puede eliminar un dispositivo en estado 'Entregado'.");
                }
                if (controllerDispositivo.EliminarDispositivos(seleccion)) {
                    refrescarDispositivos();
                }else{
                    mostrarAlerta(Alert.AlertType.ERROR, "No se pudo eliminar el dispositivo"); 
                }
            });

            HBox barraFiltro = new HBox(8, etiquetaClara("Filtrar Estado:"), cmbFiltro);
            barraFiltro.setAlignment(Pos.CENTER_LEFT);
            
            HBox acciones = new HBox(8, btnGuardar, BtnEstado, btnAvanzarEstado ,btnPresupuesto, btnEliminar, btnRefrescar);
            barraFiltro.setAlignment(Pos.CENTER_LEFT);

            listarDipositivos.setStyle("-fx-background-color: #1A202C; -fx-control-inner-background: #1A202C;");
            listarDipositivos.setCellFactory(lv -> new ListCell<>(){
                @Override
                protected void updateItem(Dispositivo item, boolean empty){
                    super.updateItem(item, empty);
                    if (empty || item == null) {
                        setText(null);
                        setStyle("-fx-background-color: #1A202C;");
                    }else{
                        String estadoNormal = normalizarEstado(item.getEstado());
                        String colorHex = colorPorEstado(estadoNormal);
                        setText("[" + estadoNormal.toUpperCase() + "] " + "(" + item.getTipoDispositivo() + ")" + item.getId()
                        + " - " + item.getMarca() + " | " + item.getModelo()
                        +  " ( " + item.getEstado() + " ) ");
                        setStyle("-fx-background-color: " + colorHex + "; -fx-text-fill: white; -fx-font-weight: bold; -fx-padding: 6 10;");
                    }
                }
            });

            areaDetalle.setEditable(false);
            areaDetalle.setPrefRowCount(4);
            areaDetalle.setStyle("-fx-control-inner-background: #1A202C; -fx-text-fill: #E2E8F0;");

            VBox.setVgrow(listarDipositivos, Priority.ALWAYS);
            panel.getChildren().addAll(grid, acciones, listarDipositivos, areaDetalle);
            return panel;
        }
    
    private VBox crearTarjetaKpi(String titulo, Label lblvalor, String colorHex){
        Label lbltitulo = new Label(titulo);
        lbltitulo.setStyle("-fx-text-fill: #CBD5E1; -fx-font-size: 11px;");

        lblvalor.setStyle("-fx-text-fill: white; -fx-font-size: 18px; -fx-font-weight: bold;");

        VBox tarjeta = new VBox(2, lbltitulo, lblvalor);
        tarjeta.setPadding(new Insets(8,12,8,12));
        tarjeta.setStyle("-fx-background-color: #1A202C; -fx-border-color: " + colorHex + "; -fx-border-width: 0 0 3 0; -fx-background-radius: 5;");
        HBox.setHgrow(tarjeta, Priority.ALWAYS);
        return tarjeta;
    }

    private Label etiquetaClara(String texto){
        Label lbl = new Label(texto);
        lbl.setStyle("-fx-text-fill: #F1F5F9; -fx-font-weight: bold;");
        return lbl;
    }

    private String normalizarEstado(String estado){
        if (estado == null || estado.isBlank()) {
            return "Recibido";
        }
        String limpio = estado.trim().toLowerCase()
                .replace("á", "a")
                .replace("é", "e")
                .replace("í", "i")
                .replace("ó", "o")
                .replace("ú", "u");

        return switch (limpio) {
            case "recibido", "ingresado" -> "Recibido";
            case "en diagnostico", "en revision" -> "En diagnóstico";
            case "en reparacion", "reparado" -> "En reparación";
            case "listo" -> "Listo";
            case "entregado" -> "Entregado";
            default -> estado.trim();
        };
    }

    private String colorPorEstado(String estado){
        return switch (normalizarEstado(estado)){
            case "Recibido" -> "#2B5B84";
            case "En diagnóstico" -> "#5B3A82";
            case "En reparación" -> "#9A5B13";
            case "Listo" -> "#1E6B4B";
            case "Entregado" -> "#3A3F47";
            default -> "#2B5B84";
        };
    }

    private void actualizarKpis(){
        int total = dispositivoobs.size();
        int listos = 0;
        int entregados = 0;
        int enProceso = 0;

        for (Dispositivo d : dispositivoobs) {
            String est = normalizarEstado(d.getEstado());
            if ("Entregado".equals(est)) {
                entregados++;
            }else if ("Listo".equals(est)) {
                listos++;
            }else{
                enProceso++;
            }
        }

        lblKpiTotal.setText(String.valueOf(total));
        lblKpiActivos.setText(String.valueOf(enProceso));
        lblKpiListos.setText(String.valueOf(listos));
        lblKpiEntregados.setText(String.valueOf(entregados));

    }

    private VBox construirPanelClientes(){
        VBox panel = new VBox(10);
        panel.setPadding(new Insets(10));

        TextField txtRut = new TextField();
        txtRut.setPromptText("Rut (Ej: 11.111.111-1)");
        TextField txtNombre = new TextField();
        txtNombre.setPromptText("Nombre");

        TextField txtApellidoMaterno = new TextField();
        txtApellidoMaterno.setPromptText("Apellido Materno");

        TextField txtApellidoPaterno = new TextField();
        txtApellidoPaterno.setPromptText("Apellido Paterno");

        TextField txtTelefono = new TextField();
        txtTelefono.setPromptText("Teléfono (ej: +56 9 6767 6969)");

        TextField txtCorrecoPrincipal = new TextField();
        txtCorrecoPrincipal.setPromptText("Correo Principal (Ej: Elhachimakisupremo@gmail.com)");

        TextField txtCorreoSecundario = new TextField();
        txtCorreoSecundario.setPromptText("Correo Secundario (Ej: Elhachimakimegapro@gmail.com)");

        GridPane grid = new GridPane();
        grid.setHgap(8);
        grid.setVgap(8);
        grid.setStyle("-fx-background-color: #1A202C; -fx-background-radius: 6;");

        grid.add(etiquetaClara("Rut"), 0, 0);
        grid.add(txtRut, 1, 0);
        grid.add(etiquetaClara("Nombre"), 2, 0);
        grid.add(txtNombre, 3, 0);

        grid.add(etiquetaClara("Apellido Paterno"), 0, 1);
        grid.add(txtApellidoPaterno, 1, 1);
        grid.add(etiquetaClara("Apellido Materno"), 2, 1);
        grid.add(txtApellidoMaterno, 3, 1);

        grid.add(etiquetaClara("Teléfono"), 0, 2);
        grid.add(txtTelefono, 1, 2);
        grid.add(etiquetaClara("Correo Principal"), 2, 2);
        grid.add(txtCorrecoPrincipal, 3, 2);

        grid.add(etiquetaClara("Correo Secundario"), 0, 3);
        grid.add(txtCorreoSecundario, 1, 3);

        Button btnRegistrar = new Button("Registrar Clientes");
        btnRegistrar.setOnAction(e -> {
            boolean registro = controllerCliente.registrarCliente(
                txtRut.getText().trim(),
                txtNombre.getText().trim(),
                txtApellidoPaterno.getText().trim(),
                txtApellidoMaterno.getText().trim(),
                txtTelefono.getText().trim(),
                txtCorrecoPrincipal.getText().trim(),  
                txtCorreoSecundario.getText().trim());
                btnRegistrar.setStyle("-fx-background-color: #2B5B84; -fx-text-fill: white; -fx-font-weight: bold; -fx-padding: 6 14; -fx-background-radius: 5; -fx-cursor: hand;");
        
            if (registro){
                mostrarAlerta(Alert.AlertType.INFORMATION, "Cliente registrado");
                refrescarClientes();
            }else{
                mostrarAlerta(Alert.AlertType.WARNING, "Verifica los datos del cliente o la conexión");
            }
        });

        Button btnRefrescarClientes = new Button("Actualizar lista");
        btnRefrescarClientes.setOnAction(e -> refrescarClientes());
        btnRefrescarClientes.setStyle("-fx-background-color: #263042; -fx-text-fill: #E2E8F0; -fx-padding: 6 14; -fx-background-radius: 5; -fx-cursor: hand;");

        listaClientes.setCellFactory(lv -> new ListCell<>(){

            @Override
            protected void updateItem(Cliente item, boolean empty){
                super.updateItem(item, empty);
                if (empty || item == null) {
                    setText(null);
                    setStyle("-fx-background-color: #1A202C;");
                }else{
                    String NombreCompleto = item.getNombre() + " " + item.getApellidoPaterno() + (item.getApelldidoMaterno() != null && !item.getApelldidoMaterno().isBlank() ? " " + item.getApelldidoMaterno() : "");
                    String resplado = (item.getCorreoRespaldo() != null && !item.getCorreoRespaldo().isBlank()) ? " | Respaldo: " + item.getCorreoRespaldo() : " ";        
                    
                    setText("RUT: " + item.getRut()
                    + " |  " + NombreCompleto
                    + " |  Tel: " + item.getTelefono()
                    + " |  " + item.getCorreoPrincipal() + resplado); 
                    }

                    String fondo = isSelected() ? "#2B5B84" : "#1A202C";
                    setStyle("-fx-background-color: " + fondo + ";"
                    + "-fx-text-fill: #F1F5F9;"
                    + "-fx-font-size: 12.5px"
                    + "-fx-padding: 9 12" 
                    + "-fx-border-color: transparent transparent #2A3446 transparent;" 
                    + "-fx-border-width: 0 0 1 0" 
                    );
            }
        });
    
        listaClientes.setStyle("-fx-background-color: #1A202C; -fx-control-inner-background: #1A202C;");
        HBox btnCliente = new HBox(8, btnRegistrar, btnRefrescarClientes);
        btnCliente.setAlignment(Pos.CENTER_LEFT);

        VBox.setVgrow(listaClientes, Priority.ALWAYS);
        panel.getChildren().addAll(grid, btnCliente, listaClientes);
        return panel;
    }

    private void refrescarDispositivos(){
        dispositivoobs.setAll(controllerDispositivo.listarDispositivos());
    }

    private void refrescarClientes(){
        clienteobs.setAll(controllerCliente.obtenerClientes());
    }

    private void mostrarAlerta(Alert.AlertType tipo, String mensaje){
        Alert  alert = new Alert(tipo, mensaje); 
        alert.setHeaderText(null);
        alert.showAndWait();
    }
} 

