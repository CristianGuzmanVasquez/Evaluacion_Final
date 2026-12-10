package com.example.clinicaveterinariahuellitas.controller;

import com.example.clinicaveterinariahuellitas.App;
import com.example.clinicaveterinariahuellitas.alerta.GestorAlertas;
import com.example.clinicaveterinariahuellitas.model.Atencion;
import com.example.clinicaveterinariahuellitas.model.ConsultaMedica;
import com.example.clinicaveterinariahuellitas.model.Peluqueria;
import com.example.clinicaveterinariahuellitas.model.Vacunacion;
import com.example.clinicaveterinariahuellitas.service.AtencionService;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.stage.Modality;
import javafx.stage.Stage;
import java.util.List;

public class MainController {

    @FXML
    private TextField buscadorField;
    @FXML
    private TableView<Atencion> tablaAtenciones;
    @FXML
    private TableColumn<Atencion, String> colCodigo;
    @FXML
    private TableColumn<Atencion, String> colTipo;
    @FXML
    private TableColumn<Atencion, String> colMascota;
    @FXML
    private TableColumn<Atencion, String> colEstado;
    @FXML
    private TableColumn<Atencion, String> colCosto;

    private final AtencionService atencionService = new AtencionService();

    @FXML
    public void initialize(){
        configurarTabla();
        cargarTabla();

    }

    private void configurarTabla(){
        colCodigo.setCellValueFactory(dato -> new SimpleStringProperty(dato.getValue().getCodigo()));
        colTipo.setCellValueFactory(dato -> new SimpleStringProperty(obtenerTipo(dato.getValue())));
        colMascota.setCellValueFactory(dato -> new SimpleStringProperty(dato.getValue().getMascota().getNombre()));
        colEstado.setCellValueFactory(dato -> new SimpleStringProperty(dato.getValue().getEstado()));
        colCosto.setCellValueFactory(dato -> new SimpleStringProperty("$" + (int) dato.getValue().getCostoFinal()));
    }

    private String obtenerTipo(Atencion atencion){
        if(atencion instanceof ConsultaMedica){
            return "Consulta medica";
        } else if (atencion instanceof Vacunacion){
            return "Vacunación";
        }else if (atencion instanceof Peluqueria){
            return "Peluquería";
        }
        return "Otro";
    }

    private void cargarTabla(){
        try {
            List<Atencion> lista = atencionService.listarAtenciones();
            tablaAtenciones.setItems(FXCollections.observableArrayList(lista));
        }catch (Exception e){
            GestorAlertas.mostrarError("Error", "No fue posible cargar las atenciones: " + e.getMessage());
        }
    }

    @FXML
    private void onBuscar(){
        String filtro = buscadorField.getText();
        List<Atencion> filtradas = atencionService.buscarAtenciones(filtro);
        tablaAtenciones.setItems(FXCollections.observableArrayList(filtradas));
    }

    @FXML
    private void onRegistrarAtencion(){
        abrirFormulario(null);
    }

    @FXML
    private void onEditarAtencion(){
        Atencion seleccionada = tablaAtenciones.getSelectionModel().getSelectedItem();
        if(seleccionada == null){
            GestorAlertas.mostrarAdvertencia("Aviso", "Seleccione una opcion de la tabla para editar.");
            return;
        }
        abrirFormulario(seleccionada);
    }

    @FXML
    private void onEliminarAtencion(){
        Atencion seleccionada = tablaAtenciones.getSelectionModel().getSelectedItem();
        if(seleccionada == null){
            GestorAlertas.mostrarAdvertencia("Aviso", "Selecione una atencion de la tabla para eliminar");
            return;
        }
        boolean confirmar = GestorAlertas.mostrarConfirmcion(
                "Confirmar eliminacion",
                "¿Desea eliminar la atencion " + seleccionada.getCodigo() + "?"
        );
        if(confirmar){
            try {
                atencionService.eliminarAtencion(seleccionada.getCodigo());
                cargarTabla();
                GestorAlertas.mostrarInformacion("Exito", "Antencion eliminada correctamente");
            }catch (Exception e){
                GestorAlertas.mostrarError("Error","No se pudo eliminar: " + e.getMessage());
            }
        }
    }

    private void abrirFormulario(Atencion atencion){
        try {
            FXMLLoader loader = new FXMLLoader(App.class.getResource("view/atencion-form.fxml"));
            Scene scene = new Scene(loader.load());

            scene.getStylesheets().add(App.class.getResource("view/styles.css").toExternalForm());

            FormularioAtencionController controller = loader.getController();
            controller.inicializarDatos(atencionService, atencion);

            Stage ventana = new Stage();
            ventana.setTitle(atencion == null ? "Registrar Atencion" : "Editar Atencion");
            ventana.initModality(Modality.APPLICATION_MODAL);
            ventana.setScene(scene);
            ventana.showAndWait();
            cargarTabla();
        }catch (Exception e){
            GestorAlertas.mostrarError("Error", "No se pudo abrir el formulario: " + e.getMessage());
        }
    }
}
