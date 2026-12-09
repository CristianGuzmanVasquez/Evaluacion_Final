package com.example.clinicaveterinariahuellitas.dao;

import com.example.clinicaveterinariahuellitas.model.Atencion;

import java.util.List;

public interface AtencionDAO {


    List<Atencion> obtenerTodos();

    void insertar(Atencion atencion);

    void actualizar(Atencion atencion);

    void eliminar(String codigo);


}
