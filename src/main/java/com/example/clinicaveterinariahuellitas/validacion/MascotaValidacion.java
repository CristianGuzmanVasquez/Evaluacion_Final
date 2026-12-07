package com.example.clinicaveterinariahuellitas.validacion;

public class MascotaValidacion {

    public static String validarEdad(String edad){

        int edadNumerica;

        try {
            edadNumerica = Integer.parseInt(edad);
        } catch (NumberFormatException e){
            return "La edad debe ser un numero entero.";
        }
        if (edadNumerica < 0 || edadNumerica > 30){
            return "la edad debe estar entre 0 y 30 años.";
        }
        return null;
    }

    public static String validarTelefono(String telefono){
        if(!telefono.matches("\\d{9}")){//significa que debe contener axac
            return "El teléfono debe contener exactamente 9 digitos.";
        }
        return null;
    }

    public static String validarNombreMascota(String nombre){
        if(!nombre.matches("[\\p{L} ]+")){//Permite letras de cualquier idioma como la ñ y los tildes
                                                // el + nos exige almenos un caracter
            return "El nombre de la mascota solo debe contener letras y espacios.";
        }
        return null;
    }

    public static String validarNombreDueno(String nombre){
        if (!nombre.matches("[\\p{L} ]+")) {
            return "El nombre del dueño solo debe contener letras y espacios.";
        }
        return null;
    }

    public static String validarRaza(String raza){
        if(!raza.matches("[\\p{L} ]+")){
            return "La raza solo debe contener letras y espacios.";
        }
        return null;
    }

    public static String validarOtraEspecie(String especie){
        if (!especie.matches("[\\p{L} ]+")){
            return "La especie solo debe contener letras y espacios.";
        }
        return null;
    }

}
