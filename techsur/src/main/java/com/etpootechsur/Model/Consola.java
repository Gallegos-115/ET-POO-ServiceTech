package com.etpootechsur.Model;

public class Consola extends Dispositivo {
    private String Generacion;
    private Boolean TieneLectorDisco = false;
    private int MandosIncluidos;

    public Consola(String id, String marca, String modelo, int añodefrabricacion, String estado,
        Double costobasediagnostico, String generacion, Boolean tieneLectorDisco, int mandosIncluidos) {
        super(id, marca, modelo, añodefrabricacion, estado, costobasediagnostico);
        Generacion = generacion;
        TieneLectorDisco = tieneLectorDisco != null ? tieneLectorDisco : false;
        MandosIncluidos = mandosIncluidos;
    }

    public String getGeneracion() {
        return Generacion;
    }

    public void setGeneracion(String generacion) {
        Generacion = generacion;
    }

    public Boolean getTieneLectorDisco() {
        return TieneLectorDisco;
    }

    public void setTieneLectorDisco(Boolean tieneLectorDisco) {
        TieneLectorDisco = tieneLectorDisco != null ? tieneLectorDisco : false;
    }

    public int getMandosIncluidos() {
        return MandosIncluidos;
    }

    public void setMandosIncluidos(int mandosIncluidos) {
        MandosIncluidos = mandosIncluidos;
    }

    @Override 
    public String getTipoDispositivo(){
        return "Consola";
    }

    @Override 
    public double calcularPresupuestoReparacion(){
        boolean conLector = Boolean.TRUE.equals(TieneLectorDisco);
        double ExtraLector = conLector ? 12000 : 6000;
        double ExtraMandos = MandosIncluidos * 4000.0;
        return getCostoBaseDiagnostico() + ExtraLector + ExtraMandos;
    }

    @Override 
    public String getDetalles(){
        boolean conLector = Boolean.TRUE.equals(TieneLectorDisco);
        String lector = conLector ? "Con lector" : "Digital";
        return  "Generación: " + getGeneracion() + " | " + lector + " | Mandos: " + getMandosIncluidos();
    }

    @Override
    public int obtenerDiaGarantia(){
        if("Entregado".equalsIgnoreCase(getEstado())){
            if(Boolean.TRUE.equals(TieneLectorDisco)){
                return 60;
            }
            return 45;
        }
        return 0;
    }

    @Override
    public String GenerarResumenGarantia(){
        return "ID" + getId() + " | " + getTipoDispositivo() + " | " + getMarca() + " | " + getModelo() 
        + " (" + getGeneracion() + ")  - Garantía: " + obtenerDiaGarantia() + "Dias - total: $" + (int) calcularPresupuestoReparacion();  
    }
}
