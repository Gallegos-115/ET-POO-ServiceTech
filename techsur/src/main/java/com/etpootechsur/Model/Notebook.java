package com.etpootechsur.Model;

public class Notebook extends Dispositivo {
    private Double PulgadasPantalla;
    private int RamGB;
    private String TipoDeAlmacencamiento;

    public Notebook(String id, String marca, String modelo, int añodefrabricacion, String estado,
        Double costobasediagnostico, Double pulgadasPantalla, int ramGB, String tipoDeAlmacencamiento) {
        super(id, marca, modelo, añodefrabricacion, estado, costobasediagnostico);
        PulgadasPantalla = pulgadasPantalla;
        RamGB = ramGB;
        TipoDeAlmacencamiento = tipoDeAlmacencamiento;
    }

    public Double getPulgadasPantalla() {
        return PulgadasPantalla;
    }

    public void setPulgadasPantalla(Double pulgadasPantalla) {
        PulgadasPantalla = pulgadasPantalla;
    }

    public int getRamGB() {
        return RamGB;
    }

    public void setRamGB(int ramGB) {
        RamGB = ramGB;
    }

    public String getTipoDeAlmacencamiento() {
        return TipoDeAlmacencamiento;
    }

    public void setTipoDeAlmacencamiento(String tipoDeAlmacencamiento) {
        TipoDeAlmacencamiento = tipoDeAlmacencamiento;
    }

    @Override
    public String getTipoDispositivo(){
        return "Notebook";
    }

    @Override 
    public double calcularPresupuestoReparacion(){
        double ExtraRamGb = (RamGB > 16) ? 15000 : 8000;
        double ExtraAlmacenamiento = "NVMe".equalsIgnoreCase(TipoDeAlmacencamiento) ? 10000 : 5000;
        return getCostoBaseDiagnostico() + ExtraRamGb + ExtraAlmacenamiento; 
    }

    @Override 
    public String getDetalles(){
        return "Pantalla: " + getPulgadasPantalla() + " | " + "Ram (Gb): " + getRamGB() + " | " + "Almacenamiento: " + getTipoDeAlmacencamiento();
    }

    @Override
    public int obtenerDiaGarantia(){
        if ("Entregado".equalsIgnoreCase(getEstado())) {
            return RamGB >= 16 ? 90: 60;
        }
        return  0;
    }

    @Override
    public String GenerarResumenGarantia(){
        return "ID" + getId() + " | " + getTipoDispositivo() + " | " + getMarca() + " | " + getModelo() 
        + "(" + RamGB + "GB, " + TipoDeAlmacencamiento + ") - Garantía: " + obtenerDiaGarantia() 
        + "Días - total: $" + (int) calcularPresupuestoReparacion(); 
       
    }

}
