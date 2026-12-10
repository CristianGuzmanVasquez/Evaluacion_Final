package com.example.clinicaveterinariahuellitas.service;

import com.example.clinicaveterinariahuellitas.dao.AtencionDAO;
import com.example.clinicaveterinariahuellitas.dao.AtencionDAOMySQL;
import com.example.clinicaveterinariahuellitas.dao.MascotaDAO;
import com.example.clinicaveterinariahuellitas.interfaces.ICalculable;
import com.example.clinicaveterinariahuellitas.model.Atencion;
import com.example.clinicaveterinariahuellitas.model.Mascota;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public class AtencionService {
    private AtencionDAO atencionDAO = new AtencionDAOMySQL();
    private MascotaDAO mascotaDAO = new MascotaDAO();

    public List<Atencion> listarAtenciones(){
        return atencionDAO.obtenerTodos();
    }

    public List<Mascota> listarMascotas(){
        return mascotaDAO.obtenerTodos();
    }

    //Buscar por codigo o el nombre de la mascota
    public List<Atencion> buscarAtenciones(String texto){
        List<Atencion> todas = atencionDAO.obtenerTodos();
        if(texto == null || texto.trim().isEmpty()){
            return todas;
        }

        String busqueda = texto.trim().toLowerCase();
        List<Atencion> filtradas = new ArrayList<>();

        for (Atencion a : todas){
            String codigo = a.getCodigo().toLowerCase();
            String mascota = a.getMascota().getNombre().toLowerCase();
            if (codigo.contains(busqueda) || mascota.contains(busqueda)){
                filtradas.add(a);
            }
        }
        return filtradas;
    }

    // Registrar nueva atencion
    public void registrarAtencion(Atencion nueva){
        //revisa el codigo para que no este repetido
        for (Atencion a : atencionDAO.obtenerTodos()){
            if(a.getCodigo().equalsIgnoreCase(nueva.getCodigo())){
                throw new IllegalArgumentException("Ya existe una atención con este código.");
            }
        }

        //todas las atenciones nuevas inician como registrada
        nueva.setEstado("REGISTRADA");
        // si la mascota es nueva la id se guarda como 0 primero en MySQL
        Mascota mascota = nueva.getMascota();
        if (mascota.getId() == 0){
            mascotaDAO.insertar(mascota);
        }
        //calcula el precio normar y lo guarda
        double costo = ((ICalculable) nueva).calcularCosto();
        nueva.setCostoFinal(costo);
        atencionDAO.insertar(nueva);
        // aplica el descuenbto del 10% si le corresponde
        actualizarDescuentoMascota(mascota.getId());
    }

    //Editar atención existente
    public  void editarAtencion(Atencion editada){
        int idMascotaAnterior = -1;
        for (Atencion a : atencionDAO.obtenerTodos()){
            if (a.getCodigo().equals(editada.getCodigo())){
                idMascotaAnterior = a.getMascota().getId();
                break;
            }
        }

        Mascota mascotaActual = editada.getMascota();
        if(mascotaActual.getId()==0){
            mascotaDAO.insertar(mascotaActual);
        }

        double costo = ((ICalculable) editada).calcularCosto();
        editada.setCostoFinal(costo);
        atencionDAO.actualizar(editada);

        //Recalcula es costo para la mascota actual
        actualizarDescuentoMascota(mascotaActual.getId());
        if (idMascotaAnterior != -1 && idMascotaAnterior != mascotaActual.getId()){
            actualizarDescuentoMascota(idMascotaAnterior);
        }
    }

    //Eliminar atencion

    public void eliminarAtencion(String codigo){
        int idMascota = -1;
        for (Atencion a : atencionDAO.obtenerTodos()){
            if(a.getCodigo().equals(codigo)){
                idMascota = a.getMascota().getId();
                break;
            }
        }
        atencionDAO.eliminar(codigo);

        //si bajo de 3 atenciones se le quita el descuento a las que quedan
        if (idMascota != -1){
            actualizarDescuentoMascota(idMascota);
        }
    }

    //10% de descuento si la mascota tiene 3 o mas atenciones
    private void actualizarDescuentoMascota(int idMascota){
        List<Atencion> deEstaMascota = new ArrayList<>();
        for (Atencion a : atencionDAO.obtenerTodos()){
            if (a.getMascota().getId() == idMascota){
                deEstaMascota.add(a);
            }
        }
        boolean tieneDescuento = deEstaMascota.size() >= 3;
        for (Atencion a : deEstaMascota){
            double costoBase = ((ICalculable) a).calcularCosto();
            double costoFinal;
            if (tieneDescuento){
                costoFinal = costoBase * 0.90;
            }else {
                costoFinal = costoBase;
            }
            a.setCostoFinal(costoFinal);
            atencionDAO.actualizar(a);
        }
    }
}
