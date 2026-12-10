package com.example.clinicaveterinariahuellitas.model;

import java.time.LocalDate;
import java.util.Locale;
import com.example.clinicaveterinariahuellitas.interfaces.ICalculable;

public abstract class Atencion {
    private final String codigo;
    private LocalDate fecha;
    private String veterinario;
    private String observaciones;
    private String estado;
    private Mascota mascota;
    private double costoFinal;

    public Atencion(String codigo, LocalDate fecha, String veterinario,String observaciones, Mascota mascota){

        if (codigo == null || codigo.trim().isBlank()){
            throw new IllegalArgumentException("El codigo no puede estar vacio");
        }
        if(!codigo.matches("^ATN-[0-9]{4}$")){
            throw new IllegalArgumentException("El codigo es invalido");
        }

        this.codigo = codigo;
        setFecha(fecha);
        setVeterinario(veterinario);
        setObservaciones(observaciones);
        setEstado("REGISTRADA");
        setMascota(mascota);

    }

    public LocalDate getFecha() {
        return fecha;
    }

    public void setFecha(LocalDate fecha) {

        if(fecha == null){
            throw new IllegalArgumentException("La fecha no puede estar vacia");
        }

        this.fecha = fecha;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {

        if(estado == null){
            throw new IllegalArgumentException("El estado no es valido");
        }

        String estadoNormalizado = estado.trim().toUpperCase(Locale.ROOT);

        if(estadoNormalizado.isBlank()){
            throw  new IllegalArgumentException("El estado no puede estar vacio");
        }

        if(!"REGISTRADA".equals(estadoNormalizado) &&
           !"EN ATENCION".equals(estadoNormalizado) &&
           !"FINALIZADA".equals(estadoNormalizado) &&
           !"CANCELADA".equals(estadoNormalizado)){
            throw new IllegalArgumentException("El estado no es valido");
        }

        this.estado = estadoNormalizado;
    }

    public String getObservaciones() {
        return observaciones;
    }

    public void setObservaciones(String observaciones) {

        if(observaciones == null || observaciones.trim().isBlank()){
            throw new IllegalArgumentException("Las observaciones son obligatorias");
        }

        this.observaciones = observaciones.trim();
    }

    public String getVeterinario() {
        return veterinario;
    }

    public void setVeterinario(String veterinario) {

        if(veterinario == null || veterinario.trim().isBlank()){
            throw new IllegalArgumentException("El nombre del veterinario es obligatorio");
        }

        this.veterinario = veterinario.trim();
    }

    public void setMascota(Mascota mascota){

        if(mascota == null){
            throw new IllegalArgumentException("La mascota no puede estar vacia");
        }

        this.mascota = mascota;
    }

    public Mascota getMascota() {
        return mascota;
    }

    public String getCodigo() {
        return codigo;
    }

    public double getCostoFinal(){
        if(costoFinal <= 0 && this instanceof ICalculable calculable){
            return calculable.calcularCosto();
        }
        return costoFinal;
    }

    public void setCostoFinal (double costoFinal){
        this.costoFinal = costoFinal;
    }
}
