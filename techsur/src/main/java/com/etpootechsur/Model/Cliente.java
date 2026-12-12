package com.etpootechsur.Model;

public class Cliente {
    private String Rut;
    private String Nombre;
    private String ApellidoMaterno;
    private String ApellidoPaterno;
    private String Telefono;
    private String CorreoPrincipal;
    private String CorreoRespaldo;

    public Cliente(String rut, String nombre, String apellidoMaterno, String apellidoPaterno, String telefono,
        String correoPrincipal, String correoRespaldo) {
        Rut = rut;
        Nombre = nombre;
        ApellidoMaterno = apellidoMaterno;
        ApellidoPaterno = apellidoPaterno;
        Telefono = telefono;
        CorreoPrincipal = correoPrincipal;
        CorreoRespaldo = correoRespaldo;
    }
    public String getRut() {
        return Rut;
    }
    public void setRut(String rut) {
        Rut = rut;
    }
    public String getNombre() {
        return Nombre;
    }
    public void setNombre(String nombre) {
        Nombre = nombre;
    }
    public String getApelldidoMaterno() {
        return ApellidoMaterno;
    }
    public void setApellidoMaterno(String apellidoMaterno) {
        ApellidoMaterno = apellidoMaterno;
    }
    public String getApellidoPaterno() {
        return ApellidoPaterno;
    }
    public void setApellidoPaterno(String apellidoPaterno) {
        ApellidoPaterno = apellidoPaterno;
    }
    public String getTelefono() {
        return Telefono;
    }
    public void setTelefono(String telefono) {
        Telefono = telefono;
    }
    public String getCorreoPrincipal() {
        return CorreoPrincipal;
    }
    public void setCorreoPrincipal(String correoPrincipal) {
        CorreoPrincipal = correoPrincipal;
    }
    public String getCorreoRespaldo() {
        return CorreoRespaldo;
    }
    public void setCorreoRespaldo(String correoRespaldo) {
        CorreoRespaldo = correoRespaldo;
    }  
}