package com.example.clinicaveterinariahuellitas.controller;

import com.example.clinicaveterinariahuellitas.alerta.GestorAlertas;
import com.example.clinicaveterinariahuellitas.model.*;
import com.example.clinicaveterinariahuellitas.service.AtencionService;
import com.example.clinicaveterinariahuellitas.validacion.MascotaValidacion;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import java.time.LocalDate;
import java.util.List;

public class FormularioAtencionController {
    @FXML
    private Label tituloFormLabel;
    @FXML
    private TextField codigoField;
    @FXML
    private DatePicker fechaPicker;
    @FXML
    private ComboBox<String> tipoCombo;
    @FXML
    private ComboBox<String> estadoCombo;
    @FXML
    private TextField veterinarioField;
    @FXML
    private TextArea observacionesArea;
    @FXML
    private VBox boxConsulta;
    @FXML
    private TextField motivoField;
    @FXML
    private ComboBox<String> urgenciaCombo;
    @FXML
    private VBox boxVacunacion;
    @FXML
    private ComboBox<String> vacunaCombo;
    @FXML
    private TextField dosisField;
    @FXML
    private VBox boxPeluqueria;
    @FXML
    private ComboBox<String> tamanoCombo;
    @FXML
    private ComboBox<String> pelajeCombo;
    @FXML
    private CheckBox chkNuevaMascota;
    @FXML
    private VBox boxMascotaExistente;
    @FXML
    private ComboBox<Mascota> mascotaCombo;
    @FXML
    private VBox boxMascotaNueva;
    @FXML
    private TextField nombreMascotaField;
    @FXML
    private ComboBox<String> especieCombo;
    @FXML
    private VBox boxOtraEspecie;
    @FXML
    private TextField otraEspecieField;
    @FXML
    private TextField razaField;
    @FXML
    private TextField edadField;
    @FXML
    private TextField nombreDuenoField;
    @FXML
    private TextField telefonoDuenoField;

    private AtencionService atencionService;
    private Atencion atencionAEditar;

    @FXML
    public void initialize(){
        tipoCombo.getItems().addAll("Consulta médica","Vacunación","Peluquería");
        estadoCombo.getItems().addAll("Registrada","En atencion","Finalizada","Cancelada");
        urgenciaCombo.getItems().addAll("Bajo","Medio","Alto");
        vacunaCombo.getItems().addAll("Triple felina","Antirrabica","Sextuple");
        tamanoCombo.getItems().addAll("Pequeño","Mediano","Grande");
        pelajeCombo.getItems().addAll("Normal","Enredado","Muy enredado");
        especieCombo.getItems().addAll("Perro","Gato","Otro");
        fechaPicker.setValue(LocalDate.now());
        estadoCombo.setValue("Registrada");
        estadoCombo.setDisable(true);//todas las atenciones nuevas comienzan con Registrada
    }

    public void inicializarDatos(AtencionService service, Atencion atencion){
        this.atencionService = service;
        this.atencionAEditar = atencion;

        List<Mascota> mascotas = atencionService.listarMascotas();
        mascotaCombo.getItems().setAll(mascotas);

        //si viene una atencion para editar llenamos el formulario
        if(atencion != null){
            tituloFormLabel.setText("Editar atención " + atencion.getCodigo());
            codigoField.setText(atencion.getCodigo());
            codigoField.setDisable(true); // no permite cambiar el codigo al editar
            fechaPicker.setValue(atencion.getFecha());
            veterinarioField.setText(atencion.getVeterinario());
            observacionesArea.setText(atencion.getObservaciones());

            estadoCombo.setDisable(false);
            seleccionarTexto(estadoCombo, atencion.getEstado());

            if(atencion instanceof ConsultaMedica){
                ConsultaMedica consulta = (ConsultaMedica) atencion;
                tipoCombo.setValue("Consulta médica");
                onTipoChanged();
                motivoField.setText(consulta.getMotivoConsulta());
                seleccionarTexto(urgenciaCombo, consulta.getNivelUrgencia());

            }else if(atencion instanceof Vacunacion){
                Vacunacion vacunacion = (Vacunacion) atencion;
                tipoCombo.setValue("Vacunación");
                onTipoChanged();
                seleccionarTexto(vacunaCombo, vacunacion.getTipoVacuna());
                dosisField.setText(String.valueOf(vacunacion.getDosisAplicada()));

            }else if (atencion instanceof Peluqueria){
                Peluqueria peluqueria = (Peluqueria) atencion;
                tipoCombo.setValue("Peluquería");
                onTipoChanged();
                seleccionarTexto(tamanoCombo, peluqueria.getTamano());
                seleccionarTexto(pelajeCombo, peluqueria.getEstadoPelaje());
            }
            //marca la mascota acual en el desplegable
            for (Mascota m : mascotas){
                if (m.getId() == atencion.getMascota().getId()){
                    mascotaCombo.setValue(m);
                    break;
                }
            }
        }
    }
    //Muestra solo los campos del tipo de atencion elegida
    @FXML
    private void onTipoChanged(){
        String tipo = tipoCombo.getValue();
        boolean esConsulta = "Consulta médica".equals(tipo);
        boolean esVacuna = "Vacunación".equals(tipo);
        boolean esPeluqueria = "Peluquería".equals(tipo);

        boxConsulta.setVisible(esConsulta);
        boxConsulta.setManaged(esConsulta);

        boxVacunacion.setVisible(esVacuna);
        boxVacunacion.setManaged(esVacuna);

        boxPeluqueria.setVisible(esPeluqueria);
        boxPeluqueria.setManaged(esPeluqueria);
    }
    //cambia entre elegir mascota existente o registrar una nueva
    @FXML
    private void onToggleNuevaMascota(){
        boolean esNueva = chkNuevaMascota.isSelected();

        boxMascotaNueva.setVisible(esNueva);
        boxMascotaNueva.setManaged(esNueva);

        boxMascotaExistente.setVisible(!esNueva);
        boxMascotaExistente.setManaged(!esNueva);
    }

    @FXML
    private void onEspecieChanged(){
        boolean esOtro = "Otro".equals(especieCombo.getValue());
        boxOtraEspecie.setVisible(esOtro);
        boxOtraEspecie.setManaged(esOtro);

        if(!esOtro){
            otraEspecieField.clear();
        }
    }

    @FXML
    private void onGuardar(){
        String codigo = codigoField.getText().trim().toUpperCase();
        LocalDate fecha = fechaPicker.getValue();
        String tipo = tipoCombo.getValue();
        String estado = estadoCombo.getValue();
        String veterinario = veterinarioField.getText().trim();
        String observaciones = observacionesArea.getText().trim();

        if(codigo.isEmpty() || fecha == null || tipo == null || estado == null || veterinario.isEmpty() ||
            observaciones.isEmpty()){
            GestorAlertas.mostrarAdvertencia("Datos incompletos", "Complete todos los campos generales.");
            return;
        }
        if(atencionAEditar != null){
            String estadoAnterior = atencionAEditar.getEstado();
            boolean cambioValido =(estadoAnterior.equalsIgnoreCase("REGISTRADA")
                    && (estado.equalsIgnoreCase("En ATENCION")
                    || estado.equalsIgnoreCase("CANCELADA")))
                    ||(estadoAnterior.equalsIgnoreCase("EN ATENCION")
                    && (estado.equalsIgnoreCase("FINALIZADA")
                    ||estado.equalsIgnoreCase("CANCELADA")))||
                    estadoAnterior.equalsIgnoreCase(estado);
            if(!cambioValido){
                GestorAlertas.mostrarAdvertencia("Cambio de estado no permitido",
                        "Solo se permite avanzar al siguiente estado o cancelar la atencion.");
                return;
            }

        }
        if (!codigo.matches("^ATN-[0-9]{4}$")){
            GestorAlertas.mostrarAdvertencia("Codigo invalido", "El código debe tener el formato ATN-0000.");
            return;
        }

        Mascota mascota = obtenerMascota();
        if(mascota == null){
            return;
        }

        Atencion atencion = crearAtencion(codigo, fecha, veterinario, observaciones, tipo, mascota);
        if(atencion == null){
            return;
        }

        atencion.setEstado(estado);
        try {
            if (atencionAEditar == null){
                atencionService.registrarAtencion(atencion);
                GestorAlertas.mostrarInformacion("Exito", "Atención registrada correctamente.");
            }else {
                atencionService.editarAtencion(atencion);
                GestorAlertas.mostrarInformacion("Exito", "Atención actualizada correctamente.");
            }
            cerrarVentana();
        }catch (Exception e){
            GestorAlertas.mostrarError("Error al guardar",e.getMessage());
        }
    }

    private Mascota obtenerMascota(){
        if(!chkNuevaMascota.isSelected()){
            Mascota seleccionada = mascotaCombo.getValue();
            if(seleccionada == null){
                GestorAlertas.mostrarAdvertencia("Mascota requerida","Seleccione una mascota de la lista.");
                return null;
            }
            return seleccionada;
        }

        String nombre = nombreMascotaField.getText().trim();
        String especie = especieCombo.getValue();
        String raza = razaField.getText().trim();
        String edadTexto = edadField.getText().trim();
        String nombreDueno = nombreDuenoField.getText().trim();
        String telefono = telefonoDuenoField.getText().trim();

        if (nombre.isEmpty() || especie == null || raza.isEmpty() || edadTexto.isEmpty() || nombreDueno.isEmpty() ||
            telefono.isEmpty()){
            GestorAlertas.mostrarAdvertencia("Datos incompletos","Complete todos los campos de la mascota.");
            return null;
        }

        String error = MascotaValidacion.validarNombreMascota(nombre);
        if (error != null){
            GestorAlertas.mostrarAdvertencia("Dato invalido",error);
            return null;

        }
        if("Otro".equals(especie)){
            String otra = otraEspecieField.getText().trim();
            if(otra.isEmpty()){
                GestorAlertas.mostrarAdvertencia("Especie requerida", "Indique la especie de la mascota.");
                return null;
            }

            error = MascotaValidacion.validarOtraEspecie(otra);
            if(error != null){
                GestorAlertas.mostrarAdvertencia("Dato invalido", error);
                return null;
            }
            especie = otra;
        }
        error = MascotaValidacion.validarRaza(raza);
        if (error != null){
            GestorAlertas.mostrarAdvertencia("Dato invalido", error);
            return null;
        }
        error = MascotaValidacion.validarEdad(edadTexto);
        if (error != null){
            GestorAlertas.mostrarAdvertencia("Dato invalido", error);
            return null;
        }
        error = MascotaValidacion.validarNombreDueno(nombreDueno);
        if (error != null){
            GestorAlertas.mostrarAdvertencia("Dato invalido", error);
            return null;
        }
        error = MascotaValidacion.validarTelefono(telefono);
        if (error != null){
            GestorAlertas.mostrarAdvertencia("Dato invalido", error);
            return null;
        }

        int edad = Integer.parseInt(edadTexto);
        return new Mascota(nombre,especie,raza,edad,nombreDueno,telefono);
    }

    private Atencion crearAtencion(String codigo, LocalDate fecha, String veterinario, String observaciones,
                                   String tipo, Mascota mascota){
        if("Consulta médica".equals(tipo)){
            String motivo = motivoField.getText().trim();
            String urgencia = urgenciaCombo.getValue();
            if(motivo.isEmpty() || urgencia == null){
                GestorAlertas.mostrarAdvertencia("Datos incompletos", "Complete el motivo y la urgencia.");
                return null;
            }
            return new ConsultaMedica(codigo, fecha, veterinario, observaciones, motivo, urgencia, mascota);
        }else if ("Vacunación".equals(tipo)){
            String vacuna = vacunaCombo.getValue();
            String dosisTexto = dosisField.getText().trim().replace(',','.');
            if (vacuna == null || dosisTexto.isEmpty()){
                GestorAlertas.mostrarAdvertencia("Datos incompletos", "Seleccione la vacuna e ingrese la dosis.");
                return null;
            }

            double dosis;
            try {
                dosis = Double.parseDouble(dosisTexto);
            }catch (NumberFormatException e){
                GestorAlertas.mostrarAdvertencia("Dosis invalida", "Ingrese un número válido para la dosis.");
                return null;
            }
            if (dosis < 0.1 || dosis > 5.0){
                GestorAlertas.mostrarAdvertencia("Dosis fuera de rango", "La dosis debe estar entre 0.1 y 5.0 ml.");
                return null;
            }
            return new Vacunacion(codigo, fecha, veterinario, observaciones, vacuna, dosis, mascota);
        }else if ("Peluquería".equals(tipo)){
            String tamano = tamanoCombo.getValue();
            String pelaje = pelajeCombo.getValue();
            if (tamano == null || pelaje == null){
                GestorAlertas.mostrarAdvertencia("Datos incompletos", "Seleccione tamaño y estado del pelaje.");
                return  null;
            }
            return new Peluqueria(tamano, pelaje, codigo, fecha, veterinario, observaciones, mascota);
        }
        return null;
    }

    //Busca el texto el comboBox sin importar mayusculas o minusculas
    private void seleccionarTexto(ComboBox<String> combo, String valor){
        if(valor == null){
            return;
        }
        for (String opcion : combo.getItems()){
            if(opcion.equalsIgnoreCase(valor)){
                combo.setValue(opcion);
                break;
            }
        }
    }

    @FXML
    private void onCancelar(){
        cerrarVentana();
    }
    private void cerrarVentana(){
        Stage ventana = (Stage) codigoField.getScene().getWindow();
        ventana.close();
    }
}
