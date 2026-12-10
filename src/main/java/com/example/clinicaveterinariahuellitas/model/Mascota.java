package com.example.clinicaveterinariahuellitas.model;

public class Mascota {

    private int id;
    private String nombre;
    private String especie;
    private String raza;
    private int edad;
    private String nombreDueno;
    private String telefonoDueno;

    public Mascota(String nombre, String especie, String raza, int edad,
                   String nombreDueno, String telefonoDueno){

        setNombre(nombre);
        setEspecie(especie);
        this.raza = raza;
        setEdad(edad);
        setNombreDueno(nombreDueno);
        setTelefonoDueno(telefonoDueno);

    }

    public int getId() {
        return  id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        if (nombre == null || nombre.trim().isEmpty()){
            throw new IllegalArgumentException("El nombre de la mascota no puede estar vacio");
        }
        this.nombre = nombre;
    }

    public String getEspecie() {
        return especie;
    }

    public void setEspecie(String especie) {
        if(especie == null || especie.trim().isEmpty()) {
            throw new IllegalArgumentException("La especie no puede estar vacia");
        }
        this.especie = especie.trim();
    }

    public String getRaza() {
        return raza;
    }

    public void setRaza(String raza) {
        this.raza = raza;
    }

    public String getNombreDueno() {
        return nombreDueno;
    }

    public void setNombreDueno(String nombreDueno) {
        if (nombreDueno== null || nombreDueno.trim().isEmpty()){
            throw new IllegalArgumentException("El nombre del dueño no puede estar vacio");
        }
        this.nombreDueno = nombreDueno;
    }

    public int getEdad() {
        return edad;
    }

    public void setEdad(int edad) {
        if (edad < 0 || edad > 30){
            throw new IllegalArgumentException("La edad de la mascota no puede ser menor a 0 ni mayor a 30 años");
        }
        this.edad = edad;
    }

    public String getTelefonoDueno() {
        return telefonoDueno;
    }

    public void setTelefonoDueno(String telefonoDueno) {
        if (telefonoDueno == null || !telefonoDueno.matches("[0-9]{9}")){ // solo acepta numeros del 0 al 9
                                                                                // y un limite de 9 digitos
            throw new IllegalArgumentException("Numero de telefono invalido");
        }
        this.telefonoDueno = telefonoDueno;
    }

    @Override
    public String toString(){
        return nombre + "(" + especie + "- Dueño: " + nombreDueno +")";
    }
}
