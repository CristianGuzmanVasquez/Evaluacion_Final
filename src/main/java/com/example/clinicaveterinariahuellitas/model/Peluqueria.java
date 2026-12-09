package com.example.clinicaveterinariahuellitas.model;

import com.example.clinicaveterinariahuellitas.interfaces.ICalculable;

import java.time.LocalDate;
import java.util.Locale;

public class Peluqueria extends Atencion implements ICalculable {
    private String tamano;
    private String estadoPelaje;

    public Peluqueria(String tamano, String estadoPelaje, String codigo, LocalDate fecha,
                     String veterinario, String observaciones, Mascota mascota){

        super(codigo,fecha,veterinario,observaciones,mascota);
        setTamano(tamano);
        setEstadoPelaje(estadoPelaje);
    }

    public String getTamano() {
        return tamano;
    }

    public void setTamano(String tamano) {

        if(tamano == null){
            throw  new IllegalArgumentException("El tamaño no es valido");
        }

        String porte = tamano.trim().toUpperCase(Locale.ROOT);

        if(porte.isBlank()){
            throw  new IllegalArgumentException("El tamaño no puede estar vacio");
        }
        if(!"PEQUEÑO".equals(porte) &&
           !"MEDIANO".equals(porte) &&
           !"GRANDE".equals(porte)){
            throw new IllegalArgumentException("El tamaño no es valido");
        }
        this.tamano = porte;

    }

    public String getEstadoPelaje() {
        return estadoPelaje;
    }

    public void setEstadoPelaje(String estadoPelaje) {
        if(estadoPelaje == null){
            throw  new IllegalArgumentException("El estado del pelaje no es valido");
        }
        String pelaje = estadoPelaje.trim().toUpperCase(Locale.ROOT);

        if(pelaje.isBlank()){
            throw  new IllegalArgumentException("El estado del pelaje no puede estar vacio");
        }
        if(!"NORMAL".equals(pelaje) &&
                !"ENREDADO".equals(pelaje) &&
                !"MUY ENREDADO".equals(pelaje)){

            throw new IllegalArgumentException("El estado del pelaje no es valido");
        }
        this.estadoPelaje = pelaje;
    }

    @Override
    public double calcularCosto(){
        double costo = 0;
        if("PEQUEÑO".equals(tamano)){
            costo = 10000;
        } else if ("MEDIANO".equals(tamano)){
            costo = 15000;
        } else if ("GRANDE".equals(tamano)) {
            costo = 20000;
        }
        if ("ENREDADO".equals(estadoPelaje)){
            costo += 3000;
        } else if ("MUY ENREDADO".equals(estadoPelaje)){
            costo += 5000;
        }
        return costo;
    }
}
