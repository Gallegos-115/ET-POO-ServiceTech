package com.etpootechsur.Controlador;

import java.util.ArrayList;

import com.etpootechsur.Dao.DaoCliente;
import com.etpootechsur.Model.Cliente;

public class ControllerCliente {
    private final DaoCliente daoCliente;

    public ControllerCliente() {
        this.daoCliente = new DaoCliente();
    }

    public boolean registrarCliente(String rut, String nombre, String apellidoPaterno,
            String apellidoMaterno, String telefono, String correo, String correoRespaldo) {
        if (!datosValidos(rut, nombre, apellidoPaterno, telefono, correo)) {
            return false;
        }
        Cliente nuevo = new Cliente(rut.trim(), nombre.trim(), apellidoPaterno.trim(), apellidoMaterno,
                telefono.trim(), correo.trim(), correoRespaldo);
        return daoCliente.guardar(nuevo);
    }

    public ArrayList<Cliente> obtenerClientes() {
        return daoCliente.obtenerTodos();
    }

    public boolean actualizarCliente(String rut, String nombre, String apellidoPaterno,
            String apellidoMaterno, String telefono, String correo, String correoRespaldo) {
        if (!datosValidos(rut, nombre, apellidoPaterno, telefono, correo)) {
            return false;
        }
        Cliente editado = new Cliente(rut.trim(), nombre.trim(), apellidoPaterno.trim(), apellidoMaterno,
                telefono.trim(), correo.trim(), correoRespaldo);
        return daoCliente.actualizar(editado);
    }

    public boolean eliminarCliente(String rut) {
        if (rut == null || rut.isBlank()) {
            return false;
        }
        return daoCliente.eliminar(rut);
    }

    private boolean datosValidos(String rut, String nombre, String apellidoPaterno,
            String telefono, String correo) {
        if (rut == null || rut.isBlank() ||
                nombre == null || nombre.isBlank() ||
                apellidoPaterno == null || apellidoPaterno.isBlank() ||
                telefono == null || telefono.isBlank() ||
                correo == null || correo.isBlank()) {
            return false;
        }
        return correo.contains("@");
    }
}