package com.example.clinicaveterinariahuellitas.model;

import com.example.clinicaveterinariahuellitas.interfaces.ICalculable;

import java.time.LocalDate;
import java.util.Locale;

public class ConsultaMedica extends Atencion implements ICalculable {

    private String motivoConsulta;
    private String nivelUrgencia;

    public ConsultaMedica(String codigo, LocalDate fecha,
                          String veterinario, String observaciones,
                          String motivoConsulta, String nivelUrgencia, Mascota mascota) {

        super(codigo, fecha, veterinario, observaciones, mascota);
        setMotivoConsulta(motivoConsulta);
        setNivelUrgencia(nivelUrgencia);

    }

    public String getMotivoConsulta() {
        return motivoConsulta;
    }

    public String getNivelUrgencia() {
        return  nivelUrgencia;
    }

    public void setMotivoConsulta(String motivoConsulta) {

        if (motivoConsulta == null || motivoConsulta.isBlank()) {
            throw new IllegalArgumentException("El motivo de la consulta es obligatorio");
        }

        this.motivoConsulta = motivoConsulta;
    }

    public void setNivelUrgencia(String nivelUrgencia) {

        if(nivelUrgencia == null){
            throw new IllegalArgumentException("El nivel de urgencia no es valido");
        }
        String urgencia = nivelUrgencia.trim().toUpperCase(Locale.ROOT);

        if(urgencia.isBlank()){
            throw new IllegalArgumentException("El nivel de urgencia no puede estar vacio");
        }
        if(!"BAJO".equals(urgencia) &&
           !"MEDIO".equals(urgencia) &&
           !"ALTO".equals(urgencia)) {

            throw new IllegalArgumentException("El nivel de urgencia no es valido");
        }
        this.nivelUrgencia = urgencia;
    }

    //Con esto se calcula el precio dependiendo del nivel de urgencia
    @Override
    public double calcularCosto() {
        double costo = 18000;

        if("ALTO".equals(nivelUrgencia)) {
            costo += 8000;
        }
        return costo;
    }

}
