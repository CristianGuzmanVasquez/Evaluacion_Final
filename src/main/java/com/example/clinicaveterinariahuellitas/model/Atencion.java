package com.example.clinicaveterinariahuellitas.model;

import java.time.LocalDate;

public abstract class Atencion {
    private final String codigo;
    private LocalDate fecha;
    private String estado;
    private Mascota mascota;

    public Atencion(String codigo, LocalDate fecha, String estado, Mascota mascota){
        this.codigo = codigo;
        this.fecha = fecha;
        this.estado = estado;
        this.mascota = mascota;

    }

    public LocalDate getFecha() {
        return fecha;
    }

    public void setFecha(LocalDate fecha) {
        this.fecha = fecha;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public Mascota getMascota() {
        return mascota;
    }

    public String getCodigo() {
        return codigo;
    }
}
