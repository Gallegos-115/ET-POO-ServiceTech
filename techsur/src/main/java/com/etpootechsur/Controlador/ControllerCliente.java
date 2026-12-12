package com.etpootechsur.Controlador;

import com.etpootechsur.Dao.DaoCliente;
import com.etpootechsur.Model.Cliente;

import java.util.ArrayList;

public class ControllerCliente {
    private DaoCliente clienteDAO;

    public ClienteController() {
        this.clienteDAO = new ClienteDAO();
    }

    public boolean registrarCliente(String rut, String nombre, String apellidoPaterno,
            String apellidoMaterno, String telefono, String correo, String correoRespaldo) {
        if (!datosValidos(rut, nombre, apellidoPaterno, telefono, correo)) {
            return false;
        }
        Cliente nuevo = new Cliente(rut.trim(), nombre.trim(), apellidoPaterno.trim(), apellidoMaterno,
                telefono.trim(), correo.trim(), correoRespaldo);
        return clienteDAO.guardar(nuevo);
    }

    public ArrayList<Cliente> obtenerClientes() {
        return clienteDAO.obtenerTodos();
    }

    public boolean actualizarCliente(String rut, String nombre, String apellidoPaterno,
            String apellidoMaterno, String telefono, String correo, String correoRespaldo) {
        if (!datosValidos(rut, nombre, apellidoPaterno, telefono, correo)) {
            return false;
        }
        Cliente editado = new Cliente(rut.trim(), nombre.trim(), apellidoPaterno.trim(), apellidoMaterno,
                telefono.trim(), correo.trim(), correoRespaldo);
        return clienteDAO.actualizar(editado);
    }

    public boolean eliminarCliente(String rut) {
        if (rut == null || rut.isBlank()) {
            return false;
        }
        return clienteDAO.eliminar(rut);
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