package com.etpootechsur.Model;

public class Smartphone extends Dispositivo {
    private int Almacenamiento;
    private int EstadoBateriaPorcentaje;
    private Boolean Soporte5G = false;

    public Smartphone(String id, String marca, String modelo, int añodefrabricacion, String estado,
        Double costobasediagnostico, int almacenamiento, int estadoBaeriaPorcentaje, Boolean soporte5g) {
        super(id, marca, modelo, añodefrabricacion, estado, costobasediagnostico);
        Almacenamiento = almacenamiento;
        EstadoBateriaPorcentaje = estadoBaeriaPorcentaje;
        Soporte5G = soporte5g != null ? soporte5g : false;
    }

    public int getAlmacenamiento() {
        return Almacenamiento;
    }

    public void setAlmacenamiento(int almacenamiento) {
        Almacenamiento = almacenamiento;
    }

    public int getEstadoBaeriaPorcentaje() {
        return EstadoBateriaPorcentaje;
    }

    public void setEstadoBaeriaPorcentaje(int estadoBaeriaPorcentaje) {
        EstadoBateriaPorcentaje = estadoBaeriaPorcentaje;
    }

    public Boolean getSoporte5G() {
        return Soporte5G;
    }

    public void setSoporte5G(Boolean soporte5g) {
        Soporte5G = soporte5g;
    }


    @Override
    public String getTipoDispositivo(){
        return "SmartPhone";
    }

    @Override
    public double calcularPresupuestoReparacion(){
        double ExtraBateria = (EstadoBateriaPorcentaje < 80) ? 18000 : 0;
        double Extra5G = Soporte5G ? 7000 : 0;
        return getCostoBaseDiagnostico() + ExtraBateria + Extra5G;
    }

    @Override 
    public String getDetalles(){
        String red5G = Boolean.TRUE.equals(Soporte5G) ? "Sí" : "No";
        return "Almcanamiento: " + getAlmacenamiento() + " GB | " + " Batería: " + getEstadoBaeriaPorcentaje() + "% | 5G: " + red5G;
    }

    @Override
    public int obtenerDiaGarantia(){
        if ("Entregado".equalsIgnoreCase(getEstado())) {
            if(Boolean.TRUE.equals(Soporte5G)){
                return 60;
            }
            return 30;
        }
        return 0;
    }

    @Override
    public String GenerarResumenGarantia(){
        return "ID" + getId() + " | " + getTipoDispositivo() + " | " + getMarca() + " | " + getModelo() 
        + "(" + Almacenamiento + "GB, Batería " + getEstadoBaeriaPorcentaje() + "%) - Garantía: " + obtenerDiaGarantia() 
        + "Días - total: $" + (int) calcularPresupuestoReparacion(); 
       
    }
}
