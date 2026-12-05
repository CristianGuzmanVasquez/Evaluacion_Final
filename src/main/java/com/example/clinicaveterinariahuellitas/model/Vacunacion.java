package com.example.clinicaveterinariahuellitas.model;

import java.time.LocalDate;

public class Vacunacion extends Atencion implements ICalculable{

    private String tipoVacuna;
    private double dosisAplicada;

    public Vacunacion(String codigo, LocalDate fecha,
                      String veterinario, String observaciones,
                      String estado, String tipoVacuna, double dosisAplicada) {

        super(codigo, fecha, veterinario, observaciones, estado);
        setTipoVacuna(tipoVacuna);
        setDosisAplicada(dosisAplicada);
    }

    public String getTipoVacuna() {
        return  tipoVacuna;
    }

    public double getDosisAplicada() {
        return dosisAplicada;
    }

    public void setTipoVacuna(String tipoVacuna) {
        if(!"Triple felina".equals(tipoVacuna) &&
           !"Antirrabica".equals(tipoVacuna) &&
           !"Sextuple".equals(tipoVacuna)) {

            throw new IllegalArgumentException("El tipo de vacuna no es valido");
        }
        this.tipoVacuna = tipoVacuna;
    }

    public void setDosisAplicada(double dosisAplicada) {
        if(dosisAplicada < 0.1 || dosisAplicada > 5) {
            throw new IllegalArgumentException("Error La dosis debe ser entre 0.1 y 5ml");
        }

        this.dosisAplicada = dosisAplicada;

    }

    //Aca se calculca el precio dependiendo del tipo de vacuna
    @Override
    public double calcularCosto() {
        double costo = 12000;

        if("Triple felina".equals(tipoVacuna)){
            costo += 5000;
        }
        else if ("Antirrabica".equals(tipoVacuna)) {
            costo += 3000;
        }
        else if ("Sextuple".equals(tipoVacuna)) {
            costo += 8000;
        }

        return costo;
    }

}
