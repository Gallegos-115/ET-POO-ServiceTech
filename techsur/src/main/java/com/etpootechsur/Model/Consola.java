package com.etpootechsur.Model;

public class Consola extends Dispositivo {
    private String Generacion;
    private Boolean TieneLectorDisco;
    private int MandosIncluidos;

    public Consola(String id, String marca, String modelo, int añodefrabricacion, String estado,
        Double costobasediagnostico, String generacion, Boolean tieneLectorDisco, int mandosIncluidos) {
        super(id, marca, modelo, añodefrabricacion, estado, costobasediagnostico);
        Generacion = generacion;
        TieneLectorDisco = tieneLectorDisco;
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
        TieneLectorDisco = tieneLectorDisco;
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
        double ExtraLector = TieneLectorDisco ? 12000 : 6000;
        double ExtraMandos = MandosIncluidos * 4000.0;
        return getCostoBaseDiagnostico() + ExtraLector + ExtraMandos;
    }

    @Override 
    public String getDetalles(){
        String lector = TieneLectorDisco ? "Con lector" : "Digital";
        return  "Generación: " + getGeneracion() + " | " + lector + " | Mandos: " + getMandosIncluidos();
    }

    @Override 
    public int obtenerDiaGatantia(){
        if("Entrado".equalsIgnoreCase(getEstado())){
            if (TieneLectorDisco !=null && TieneLectorDisco) {
                return 60;
            }
            return 45;
        }
        return 0;
    }

    @Override 
    public String GenerarResumenGarantia(){
        return "ID" + getId() + " | " + getTipoDispositivo() + " " + getMarca() + " " + getModelo() 
        + " (" + getGeneracion() + ") - Garantía: " + obtenerDiaGatantia() 
        + "Días - total: $" + (int) calcularPresupuestoReparacion();
    }
}
