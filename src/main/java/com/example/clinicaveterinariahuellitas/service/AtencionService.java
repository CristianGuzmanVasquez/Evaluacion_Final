package com.example.clinicaveterinariahuellitas.service;

import com.example.clinicaveterinariahuellitas.dao.AtencionDAO;
import com.example.clinicaveterinariahuellitas.dao.AtencionDAOMySQL;
import com.example.clinicaveterinariahuellitas.dao.MascotaDAO;
import com.example.clinicaveterinariahuellitas.interfaces.ICalculable;
import com.example.clinicaveterinariahuellitas.model.*;

import java.util.ArrayList;
import java.util.List;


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
        Mascota mascota = nueva.getMascota();
        validarLimites(nueva,null);
        if(mascota.getId()== 0){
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
        validarLimites(editada, editada.getCodigo());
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
        for(Atencion a : atencionDAO.obtenerTodos()){
            if(a.getMascota().getId() == idMascota && esActiva(a)){
                deEstaMascota.add(a);
            }
        }
        boolean tieneDescuento = deEstaMascota.size() >= 3;
        for(Atencion a : atencionDAO.obtenerTodos()){
            if(a.getMascota().getId() == idMascota){
                double costoBase = ((ICalculable) a).calcularCosto();
                double costoFinal = costoBase;

                if(tieneDescuento && esActiva(a)){
                    costoFinal = costoBase * 0.90;
                }
                a.setCostoFinal(costoFinal);
                atencionDAO.actualizar(a);
            }
        }

    }
    // Valida los limites
    private void validarLimites(Atencion atencion, String codigoExcluir){
        List<Atencion> todas = atencionDAO.obtenerTodos();

        int totalMascota = 0;
        int totalTipoActivo = 0;

        for(Atencion existente : todas){
            if(codigoExcluir != null && existente.getCodigo().equalsIgnoreCase(codigoExcluir)){
                continue;
            }
            if(existente.getMascota().getId() == atencion.getMascota().getId()){
                totalMascota++;
            }
            if(existente.getClass().equals(atencion.getClass()) && existente.getEstado() != null
                && !existente.getEstado().equalsIgnoreCase("FINALIZADA")
                && !existente.getEstado().equalsIgnoreCase("CANCELADA")){
               totalTipoActivo++;
            }
        }
        if (totalMascota >= 5){
            throw new IllegalArgumentException("Esta mascota ya tiene el maximo de 5 atenciones registradas.");
        }
        int limite = obtenerLimitePorTipo(atencion);

        if(esActiva(atencion) && totalTipoActivo >= limite){
            throw new IllegalArgumentException("Se alcanzo la capacidad maxima de este tipo de atencion.");
        }
    }

    private int obtenerLimitePorTipo(Atencion atencion){
        if(atencion instanceof ConsultaMedica){
            return  10;
        }
        if(atencion instanceof Vacunacion){
            return 15;
        }
        if(atencion instanceof Peluqueria){
            return 8;
        }
        throw new IllegalArgumentException("Tipo de atencion no valido.");
    }

    private boolean esActiva(Atencion atencion){
        String estado = atencion.getEstado();
        return  estado != null
            &&!estado.equalsIgnoreCase("FINALIZADA")
            && !estado.equalsIgnoreCase("CANCELADA");
    }


}
