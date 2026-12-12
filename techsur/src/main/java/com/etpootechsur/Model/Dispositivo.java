package com.etpootechsur.Model;

import com.etpootechsur.Interface.GarantiaReparable;

public abstract class Dispositivo implements GarantiaReparable{
    private String Id;
    private String Marca;
    private String Modelo;
    private int añoDeFabricacion;
    private String Estado;
    private Double CostoBaseDiagnostico;

    public Dispositivo(String id, String marca, String modelo, int añodefrabricacion, String estado, Double costobasediagnostico){
        this.Id = id;
        this.Marca = marca;
        this.Modelo = modelo;
        this.añoDeFabricacion = añodefrabricacion;
        this.Estado = estado;
        this.CostoBaseDiagnostico = costobasediagnostico;
    }

    public String getId() {
        return Id;
    }

    public void setId(String id) {
        Id = id;
    }

    public String getMarca() {
        return Marca;
    }

    public void setMarca(String marca) {
        Marca = marca;
    }

    public String getModelo() {
        return Modelo;
    }

    public void setModelo(String modelo) {
        Modelo = modelo;
    }

    public int getAñoDeFabricacion() {
        return añoDeFabricacion;
    }

    public void setAñoDeFabricacion(int añoDeFabricacion) {
        this.añoDeFabricacion = añoDeFabricacion;
    }

    public String getEstado() {
        return Estado;
    }

    public void setEstado(String estado) {
        Estado = estado;
    }

    public Double getCostoBaseDiagnostico() {
        return CostoBaseDiagnostico;
    }

    public void setCostoBaseDiagnostico(Double costoBaseDiagnostico) {
        CostoBaseDiagnostico = costoBaseDiagnostico;
    }

    public abstract double calcularPresupuestoReparacion();
    public abstract String getTipoDispositivo();
    public abstract String getDetalles();
}
