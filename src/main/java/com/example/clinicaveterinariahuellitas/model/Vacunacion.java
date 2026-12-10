package com.example.clinicaveterinariahuellitas.model;

import com.example.clinicaveterinariahuellitas.interfaces.ICalculable;

import java.time.LocalDate;
import java.util.Locale;

public class Vacunacion extends Atencion implements ICalculable {

    private String tipoVacuna;
    private double dosisAplicada;

    public Vacunacion(String codigo, LocalDate fecha,
                      String veterinario, String observaciones,
                      String tipoVacuna, double dosisAplicada, Mascota mascota) {

        super(codigo, fecha, veterinario, observaciones, mascota);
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

        if(tipoVacuna == null){
            throw  new IllegalArgumentException("El tipo de vacuna no es valida");
        }

        String vacuna = tipoVacuna.trim().toUpperCase(Locale.ROOT);

        if(vacuna.isBlank()){
            throw new IllegalArgumentException("El tipo de vacuna no puede estar vacio");
        }
        if(!"TRIPLE FELINA".equals(vacuna) &&
           !"ANTIRRABICA".equals(vacuna) &&
           !"SEXTUPLE".equals(vacuna)) {

            throw new IllegalArgumentException("El tipo de vacuna no es valido");
        }
        this.tipoVacuna = vacuna;
    }

    public void setDosisAplicada(double dosisAplicada) {
        if(!Double.isFinite(dosisAplicada) || dosisAplicada < 0.1 || dosisAplicada > 5) {
            throw new IllegalArgumentException("Error La dosis debe ser entre 0.1 y 5ml");
        }

        this.dosisAplicada = dosisAplicada;

    }

    //Aca se calcula el precio dependiendo del tipo de vacuna
    @Override
    public double calcularCosto() {
        double costo = 12000;

        if("TRIPLE FELINA".equals(tipoVacuna)){
            costo += 5000;
        }
        else if ("ANTIRRABICA".equals(tipoVacuna)) {
            costo += 3000;
        }
        else if ("SEXTUPLE".equals(tipoVacuna)) {
            costo += 8000;
        }

        return costo;
    }

}
