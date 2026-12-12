package com.etpootechsur.Dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

import com.etpootechsur.ConexionDB.ConexionTechSur;
import com.etpootechsur.Model.Cliente;

public class DaoCliente {

    public boolean guardar(Cliente c) {
        String sql = "INSERT INTO CLIENTE (rut, nombre, apellidopaterno, apellidomaterno, telefono, "
                + "correo, correorespaldo) VALUES (?, ?, ?, ?, ?, ?, ?)";

        try (Connection conn = ConexionTechSur.obtenerConexion();
                PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, c.getRut());
            ps.setString(2, c.getNombre());
            ps.setString(3, c.getApellidoPaterno());
            ps.setString(4, c.getApellidoPaterno());
            ps.setString(5, c.getTelefono());
            ps.setString(6, c.getCorreoPrincipal());
            ps.setString(7, c.getCorreoRespaldo());
            return ps.executeUpdate() > 0;

        } catch (SQLException error) {
            System.out.println("Error al guardar el cliente: " + error.getMessage());
            return false;
        }
    }

    public ArrayList<Cliente> obtenerTodos() {
        ArrayList<Cliente> lista = new ArrayList<>();
        String sql = "SELECT * FROM CLIENTE ORDER BY rut";

        try (Connection conn = ConexionTechSur.obtenerConexion();
                PreparedStatement ps = conn.prepareStatement(sql);
                ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                lista.add(new Cliente(rs.getString("rut"), rs.getString("nombre"),
                        rs.getString("apellidopaterno"), rs.getString("apellidomaterno"),
                        rs.getString("telefono"), rs.getString("correo"), rs.getString("correorespaldo")));
            }

        } catch (SQLException error) {
            System.out.println("Error al listar los clientes: " + error.getMessage());
        }
        return lista;
    }

    public boolean actualizar(Cliente c) {
        String sql = "UPDATE CLIENTE SET nombre = ?, apellidopaterno = ?, apellidomaterno = ?, "
                + "telefono = ?, correo = ?, correorespaldo = ? WHERE rut = ?";

        try (Connection conn = ConexionTechSur.obtenerConexion();
                PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, c.getNombre());
            ps.setString(2, c.getApellidoPaterno());
            ps.setString(3, c.getApelldidoMaterno());
            ps.setString(4, c.getTelefono());
            ps.setString(5, c.getCorreoPrincipal());
            ps.setString(6, c.getCorreoRespaldo());
            ps.setString(7, c.getRut());
            return ps.executeUpdate() > 0;

        } catch (SQLException error) {
            System.out.println("Error al actualizar el cliente: " + error.getMessage());
            return false;
        }
    }

    public boolean eliminar(String rut) {
        String sql = "DELETE FROM CLIENTE WHERE rut = ?";

        try (Connection conn = ConexionTechSur.obtenerConexion();
                PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, rut);
            return ps.executeUpdate() > 0;

        } catch (SQLException error) {
            System.out.println("Error al eliminar el cliente: " + error.getMessage());
            return false;
        }
    }
}
