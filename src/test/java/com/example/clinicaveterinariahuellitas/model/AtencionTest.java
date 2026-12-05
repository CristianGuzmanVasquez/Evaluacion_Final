package com.example.clinicaveterinariahuellitas.model;

// CLASE CREADA SOLO PARA COMPROBAR QUE LOS VALIDADORES FUNCIONEN CORRECTAMENTE

import java.time.LocalDate;
public class AtencionTest {

    public static void main(String[] args){
        Mascota mascota = new Mascota("Luna","Perro","Poodle",
                3,"Ana Perez", "912345678");

        ConsultaMedica consultaMedica = new ConsultaMedica("ATN-0001",LocalDate.now(),
                "Dr. Perez","Control general","Revision general",
                "bajo",mascota);

        Peluqueria peluqueria = new Peluqueria("mediano","enredado","ATN-0002",LocalDate.now(),
                "Dr. Juan", "sin observaciones", mascota);
        Vacunacion vacunacion = new Vacunacion("ATN-0003",LocalDate.now(),"Dr. Pepe",
                "pesao el weon","antirrabica",1,mascota);

        System.out.println("Datos creados correctamente");
        System.out.println(consultaMedica.getEstado());
        System.out.println(peluqueria.getEstado());
        System.out.println(vacunacion.getEstado());

    }

}
