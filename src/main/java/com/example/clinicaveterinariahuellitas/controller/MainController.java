package com.example.clinicaveterinariahuellitas.controller;

import javafx.fxml.FXML;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import com.example.clinicaveterinariahuellitas.validacion.MascotaValidacion;
import com.example.clinicaveterinariahuellitas.alerta.GestorAlertas;

public class MainController {
    @FXML
    private ComboBox<String> especieCombo;
    @FXML
    private Label otraEspecieLabel;
    @FXML
    private TextField otraEspecieField;
    @FXML
    private TextField nombreMascotaField;
    @FXML
    private TextField razaField;
    @FXML
    private TextField edadField;
    @FXML
    private TextField nombreDuenoField;
    @FXML
    private TextField telefonoDuenoField;

    @FXML
    public void initialize(){

        especieCombo.getItems().addAll(
                "Perro",
                "Gato",
                "Otro"
        );
        otraEspecieLabel.setVisible(false);
        otraEspecieLabel.setManaged(false);

        otraEspecieField.setVisible(false);
        otraEspecieField.setManaged(false);
    }

    @FXML
    private void onEspecieChanged(){
        boolean esOtro = "Otro".equals(especieCombo.getValue());

            otraEspecieField.setVisible(esOtro);
            otraEspecieField.setManaged(esOtro);

            otraEspecieLabel.setVisible(esOtro);
            otraEspecieLabel.setManaged(esOtro);

            if (!esOtro){
                otraEspecieField.clear();
            }
    }

    @FXML
    private void onRegistrarMascota() {
        String nombre = nombreMascotaField.getText().trim();
        String especie = especieCombo.getValue();
        String raza = razaField.getText().trim();
        String edad = edadField.getText().trim();
        String nombreDueno = nombreDuenoField.getText().trim();
        String telefono = telefonoDuenoField.getText().trim();

        if (nombre.isEmpty() ||
                especie == null ||
                raza.isEmpty() ||
                edad.isEmpty() ||
                nombreDueno.isEmpty() ||
                telefono.isEmpty()) {

            GestorAlertas.mostrarAdvertencia(
                    "Datos incompletos",
                    "por favor, complete todos los campos"
            );
            return;
        }

        String errorNombre = MascotaValidacion.validarNombreMascota(nombre);
        if (errorNombre != null){
            GestorAlertas.mostrarAdvertencia(
                    "Nombre incorrecto",
                    errorNombre
            );
            return;
        }

        String errorDueno = MascotaValidacion.validarNombreDueno(nombreDueno);
        if (errorDueno != null){
            GestorAlertas.mostrarAdvertencia(
                    "Nombre del dueño incorrecto",
                    errorDueno
            );
            return;
        }

        String errorRaza = MascotaValidacion.validarRaza(raza);
        if(errorRaza!=null){
            GestorAlertas.mostrarAdvertencia(
                    "Raza incorrecta",
                    errorRaza
            );
            return;
        }

        if ("Otro".equals(especie) && otraEspecieField.getText().trim().isEmpty()) {

            GestorAlertas.mostrarAdvertencia(
                    "Especie no especificada",
                    "Escriba la especie de la mascota"
            );
            return;
        }
        if("Otro".equals(especie)){
            String otraEspecie = otraEspecieField.getText().trim();
            String errorEspecie = MascotaValidacion.validarOtraEspecie(otraEspecie);
            if(errorEspecie != null){
                GestorAlertas.mostrarAdvertencia(
                        "Especie incorrecta",
                        errorEspecie
                );
                return;
            }
        }


        String errorEdad = MascotaValidacion.validarEdad(edad);
        if (errorEdad != null) {
            GestorAlertas.mostrarAdvertencia(
                    "Edad incorrecta",
                    errorEdad
            );
            return;
        }

        String errorTelefono = MascotaValidacion.validarTelefono(telefono);
        if(errorTelefono != null){
            GestorAlertas.mostrarAdvertencia(
                    "Teléfono incorrecto",
                    errorTelefono
            );
            return;
        }












        GestorAlertas.mostrarInformacion(
                "Registro de mascota",
                "Los datos de la mascota son correctos"
        );
    }
}
