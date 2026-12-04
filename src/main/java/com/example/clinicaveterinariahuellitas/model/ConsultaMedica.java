package com.example.clinicaveterinariahuellitas.model;

import java.time.LocalDate;

public class ConsultaMedica extends Atencion implements ICalculable{

    private String motivoConsulta;
    private String nivelUrgencia;

    public ConsultaMedica(String codigo, LocalDate fecha,
                          String veterinario, String observaciones,
                          String estado, String motivoConsulta,
                          String nivelUrgencia) {

        super(codigo, fecha, veterinario, observaciones, estado);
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

        if(!"Bajo".equals(nivelUrgencia) &&
           !"Medio".equals(nivelUrgencia) &&
           !"Alto".equals(nivelUrgencia)) {

            throw new IllegalArgumentException("El nivel de urgencia no es valido");
        }
        this.nivelUrgencia = nivelUrgencia;
    }

    //Con esto se calcula el precio dependiendo del nivel de urgencia
    @Override
    public double calcularCosto() {
        double costo = 18000;

        if("Alto".equals(nivelUrgencia)) {
            costo += 8000;
        }
        return costo;
    }



}
