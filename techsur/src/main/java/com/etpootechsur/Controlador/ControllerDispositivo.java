package com.etpootechsur.Controlador;

import java.util.ArrayList;

import com.etpootechsur.Dao.DaoDispositivo;
import com.etpootechsur.Model.Consola;
import com.etpootechsur.Model.Dispositivo;
import com.etpootechsur.Model.Notebook;
import com.etpootechsur.Model.Smartphone;

public class ControllerDispositivo {

    private final DaoDispositivo daoDispositivo;

    public ControllerDispositivo(){
        this.daoDispositivo = new DaoDispositivo();
    }

    public boolean GuardarDispositivo(Dispositivo dispositivo){
        if(dispositivo == null){
            return false;
        }
        return daoDispositivo.guardar(dispositivo);
    }

    public ArrayList<Dispositivo> listarDispositivos(){
        return daoDispositivo.obtenerTodos();
    }

    public boolean  ActualizarDispositivo(Dispositivo dispositivo){
        if(dispositivo == null){
            return false;
        }
        return  daoDispositivo.actualizar(dispositivo);
    }

    public boolean CambiarEstado(Dispositivo dispositivo, String nuevoEstado){
        if(dispositivo == null || nuevoEstado == null || nuevoEstado.isBlank()){
            return false;
        }
        dispositivo.setEstado(nuevoEstado);
        return daoDispositivo.actualizarEstado(dispositivo);
    }

    public boolean EliminarDispositivos(Dispositivo dispositivo){
        if(dispositivo == null){
            return false;
        }
        return daoDispositivo.eliminar(dispositivo);
    }

    public double CalcularPresupuesto(Dispositivo dispositivo){
        if(dispositivo == null){
            return 0.0;
        }
        return dispositivo.calcularPresupuestoReparacion();
    }

    public int obtenerDiaGarantia(Dispositivo dispositivo){
        if (dispositivo == null) {
            return 0;
        }
        return dispositivo.obtenerDiaGarantia();
    }

    public String ObtenerResumenGarantia(Dispositivo dispositivo){
        if (dispositivo == null) {
            return "";
        }
        return dispositivo.GenerarResumenGarantia();
    }

    public Consola crearConsola(String id, String marca, String modelo, int añodefabricacion, String estado, Double costobasediagnostico,
        String generacion, boolean tienelectordisco, int mandosIncluidos){
            return new Consola(id, marca, modelo, añodefabricacion, estado, costobasediagnostico, generacion, null, mandosIncluidos);
        }

    public Notebook crearNotebook(String id, String marca, String modelo, int añodefabricacion, String estado, Double costobasediagnostico,
        Double pulgadaspantalla, int ramGB, String tipoAlmacenamiento){
            return  new Notebook(id, marca, modelo, añodefabricacion, estado, costobasediagnostico, pulgadaspantalla, ramGB, tipoAlmacenamiento);
        }

    public Smartphone crearSmartphone(String id, String marca, String modelo, int añodefabricacion, String estado, Double costobasediagnostico,
        int Almacenamiento, int estadoBateriaPorcentaje, boolean Soporte5G){
            return new Smartphone(id, marca, modelo, añodefabricacion, estado, costobasediagnostico, Almacenamiento, estadoBateriaPorcentaje, null);
        }
}
