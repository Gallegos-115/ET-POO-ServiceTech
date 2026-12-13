package com.etpootechsur.Dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

import com.etpootechsur.ConexionDB.ConexionTechSur;
import com.etpootechsur.Model.Consola;
import com.etpootechsur.Model.Dispositivo;
import com.etpootechsur.Model.Notebook;
import com.etpootechsur.Model.Smartphone;

public class DaoDispositivo {

    public boolean guardar(Dispositivo dispo) {
        String sql = "INSERT INTO DISPOSITIVO (MARCA, MODELO, ANIO_FABRICACION, COSTO_BASE_DIAGNOSTICO, "
                + "CODIGO_DISPOSITIVO, ESTADO, TIPO_DISPOSITIVO) VALUES (?, ?, ?, ?, ?, ?, ?)";

        try (Connection conn = ConexionTechSur.obtenerConexion();
                PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, dispo.getMarca());
            ps.setString(2, dispo.getModelo());
            ps.setInt(3, dispo.getAñoDeFabricacion());
            ps.setDouble(4, dispo.getCostoBaseDiagnostico());
            ps.setString(5, dispo.getId());
            ps.setString(6, dispo.getEstado());
            ps.setString(7, dispo.getTipoDispositivo().toUpperCase());
            ps.executeUpdate();

            if (dispo instanceof Consola) {
                Consola con = (Consola) dispo;
                PreparedStatement ps2 = conn.prepareStatement(
                        "INSERT INTO CONSOLA (ID_CONSOLA, GENERACION, TIENE_LECTOR_DISCO, MANDOS_INCLUIDOS)" 
                        + "VALUES ((SELECT ID FROM DISPOSITIVO WHERE CODIGO_DISPOSITIVO = ?), ?, ?, ?)" );
                ps2.setString(1, dispo.getId());
                    int lector = Boolean.TRUE.equals(con.getTieneLectorDisco()) ? 1 : 0;
                    ps2.setString(1, dispo.getId());
                    ps2.setString(2, con.getGeneracion());
                    ps2.setInt(3, lector);
                    ps2.setInt(4, con.getMandosIncluidos());
                    ps2.executeUpdate();
            } else if (dispo instanceof Notebook) {
                Notebook note = (Notebook) dispo;
                PreparedStatement ps2 = conn.prepareStatement(
                        "INSERT INTO NOTEBOOK (ID_NOTEBOOK, PULGADAS_PANTALLA, RAM_GB, TIPO_ALMACENAMIENTO)" 
                        + "VALUES ((SELECT ID FROM DISPOSITIVO WHERE CODIGO_DISPOSITIVO = ?), ?, ?, ?)");
                ps2.setString(1, dispo.getId());
                ps2.setDouble(2, note.getPulgadasPantalla());
                ps2.setInt(3, note.getRamGB());
                ps2.setString(4, note.getTipoDeAlmacencamiento());
                ps2.executeUpdate();
            } else if (dispo instanceof Smartphone) {
                Smartphone phone = (Smartphone) dispo;
                PreparedStatement ps2 = conn.prepareStatement(
                        "INSERT INTO SMARTPHONE (ID_SMARTPHONE, ALMACENAMIENTO, ESTADO_BATERIA_PORCENTAJE, SOPORTE_5G)" 
                        + "VALUES ((SELECT ID FROM DISPOSITIVO WHERE CODIGO_DISPOSITIVO = ?), ?, ?, ?)");
                ps2.setString(1, dispo.getId());
                int red = Boolean.TRUE.equals(phone.getSoporte5G()) ? 1 : 0;
                ps2.setString(1, dispo.getId());
                ps2.setInt(2, phone.getAlmacenamiento());
                ps2.setInt(3, phone.getEstadoBaeriaPorcentaje());
                ps2.setInt(4, red);
                ps2.executeUpdate();
            }
            return true;

        } catch (SQLException error) {
            System.out.println("Error al guardar el dispositivo: " + error.getMessage());
            return false;
        }
    }

    public ArrayList<Dispositivo> obtenerTodos() {
        ArrayList<Dispositivo> lista = new ArrayList<>();

        try (Connection conn = ConexionTechSur.obtenerConexion()) {

            PreparedStatement psConsola = conn.prepareStatement(
                    "SELECT * FROM DISPOSITIVO, CONSOLA WHERE ID = ID_CONSOLA");
            ResultSet rsConsola = psConsola.executeQuery();
            while (rsConsola.next()) {
                lista.add(new Consola(rsConsola.getString("CODIGO_DISPOSITIVO"), rsConsola.getString("MARCA"),
                        rsConsola.getString("MODELO"), rsConsola.getInt("ANIO_FABRICACION"),
                        rsConsola.getString("ESTADO"),
                        rsConsola.getDouble("COSTO_BASE_DIAGNOSTICO"), rsConsola.getString("GENERACION"),
                        rsConsola.getInt("TIENE_LECTOR_DISCO") == 1, rsConsola.getInt("MANDOS_INCLUIDOS")));
            }

            PreparedStatement psNotebook = conn.prepareStatement(
                    "SELECT * FROM DISPOSITIVO, NOTEBOOK WHERE ID = ID_NOTEBOOK");
            ResultSet rsNotebook = psNotebook.executeQuery();
            while (rsNotebook.next()) {
                lista.add(new Notebook(rsNotebook.getString("CODIGO_DISPOSITIVO"), rsNotebook.getString("MARCA"),
                        rsNotebook.getString("MODELO"), rsNotebook.getInt("ANIO_FABRICACION"),
                        rsNotebook.getString("ESTADO"),
                        rsNotebook.getDouble("COSTO_BASE_DIAGNOSTICO"), rsNotebook.getDouble("PULGADAS_PANTALLA"),
                        rsNotebook.getInt("RAM_GB"), rsNotebook.getString("TIPO_ALMACENAMIENTO")));
            }

            PreparedStatement psSmartphone = conn.prepareStatement(
                    "SELECT * FROM DISPOSITIVO, SMARTPHONE WHERE ID = ID_SMARTPHONE");
            ResultSet rsSmartphone = psSmartphone.executeQuery();
            while (rsSmartphone.next()) {
                lista.add(new Smartphone(rsSmartphone.getString("CODIGO_DISPOSITIVO"), rsSmartphone.getString("MARCA"),
                        rsSmartphone.getString("MODELO"), rsSmartphone.getInt("ANIO_FABRICACION"),
                        rsSmartphone.getString("ESTADO"),
                        rsSmartphone.getDouble("COSTO_BASE_DIAGNOSTICO"), rsSmartphone.getInt("ALMACENAMIENTO"),
                        rsSmartphone.getInt("ESTADO_BATERIA_PORCENTAJE"), rsSmartphone.getInt("SOPORTE_5G") == 1));
            }

        } catch (SQLException error) {
            System.out.println("Error al listar los dispositivos: " + error.getMessage());
        }
        return lista;
    }

    public boolean actualizar(Dispositivo dispo) {
        String sql = "UPDATE DISPOSITIVO SET MARCA = ?, MODELO = ?, ANIO_FABRICACION = ?, "
                + "COSTO_BASE_DIAGNOSTICO = ? WHERE CODIGO_DISPOSITIVO = ?";

        try (Connection conn = ConexionTechSur.obtenerConexion();
                PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, dispo.getMarca());
            ps.setString(2, dispo.getModelo());
            ps.setInt(3, dispo.getAñoDeFabricacion());
            ps.setDouble(4, dispo.getCostoBaseDiagnostico());
            ps.setString(5, dispo.getId());
            ps.executeUpdate();

            if (dispo instanceof Consola) {
                Consola con = (Consola) dispo;
                PreparedStatement ps2 = conn.prepareStatement(
                        "UPDATE CONSOLA SET GENERACION = ?, TIENE_LECTOR_DISCO = ?, MANDOS_INCLUIDOS = ? WHERE ID_CONSOLA = (SELECT ID FROM DISPOSITIVO WHERE CODIGO_DISPOSITIVO = ?)");
                ps2.setString(4, dispo.getId());
                int lector = Boolean.TRUE.equals(con.getTieneLectorDisco()) ? 1 : 0;
                if (con.getTieneLectorDisco()) {
                    lector = 1;
                }
                ps2.setString(1, con.getGeneracion());
                ps2.setInt(2, lector);
                ps2.setInt(3, con.getMandosIncluidos());
                ps2.executeUpdate();
            } else if (dispo instanceof Notebook) {
                Notebook note = (Notebook) dispo;
                PreparedStatement ps2 = conn.prepareStatement(
                        "UPDATE NOTEBOOK SET PULGADAS_PANTALLA = ?, RAM_GB = ?, TIPO_ALMACENAMINETO = ? WHERE ID_NOTEBOOK = (SELECT ID FROM DISPOSITIVO WHERE CODIGO_DISPOSITIVO = ?)");
                ps2.setString(4, dispo.getId());
                ps2.setDouble(1, note.getPulgadasPantalla());
                ps2.setInt(2, note.getRamGB());
                ps2.setString(3, note.getTipoDeAlmacencamiento());
                ps2.executeUpdate();
            } else if (dispo instanceof Smartphone) {
                Smartphone phone = (Smartphone) dispo;
                PreparedStatement ps2 = conn.prepareStatement(
                        "UPDATE SMARTPHONE SET ALMACENAMIENTO = ?, ESTADO_BATERIA_PORCENTAJE = ?, SOPORTE_5G = ? WHERE ID_SMARTPHONE = (SELECT ID FROM DISPOSITIVO WHERE CODIGO_DISPOSITIVO = ?)");
                ps2.setString(4, dispo.getId());
                int red = Boolean.TRUE.equals(phone.getSoporte5G()) ? 1 : 0;
                if (phone.getSoporte5G()) {
                    red = 1;
                }
                ps2.setInt(1, phone.getAlmacenamiento());
                ps2.setInt(2, phone.getEstadoBaeriaPorcentaje());
                ps2.setInt(3, red);
                ps2.executeUpdate();
            }
            return true;

        } catch (SQLException error) {
            System.out.println("Error al actualizar la lista: " + error.getMessage());
            return false;
        }
    }

    public boolean actualizarEstado(Dispositivo dispo) {
        String sql = "UPDATE DISPOSITIVO SET ESTADO = ? WHERE CODIGO_DISPOSITIVO = ?";

        try (Connection conn = ConexionTechSur.obtenerConexion();
                PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, dispo.getEstado());
            ps.setString(2, dispo.getId());
            return ps.executeUpdate() > 0;

        } catch (SQLException error) {
            System.out.println("Error al cambiar estado del dispositivo: " + error.getMessage());
            return false;
        }
    }

    public boolean eliminar(Dispositivo dispo) {
        String tabla = dispo.getTipoDispositivo().toUpperCase();
        String sqlTipo = "DELETE FROM " + tabla + " WHERE ID_" + tabla
                + " = (SELECT ID FROM DISPOSITIVO WHERE CODIGO_DISPOSITIVO = ?)";
        String sql = "DELETE FROM DISPOSITIVO WHERE CODIGO_DISPOSITIVO = ?";

        try (Connection conn = ConexionTechSur.obtenerConexion();
                PreparedStatement ps1 = conn.prepareStatement(sqlTipo);
                PreparedStatement ps2 = conn.prepareStatement(sql)) {

            ps1.setString(1, dispo.getId());
            ps1.executeUpdate();
            ps2.setString(1, dispo.getId());
            return ps2.executeUpdate() > 0;

        } catch (SQLException error) {
            System.out.println("Error al eliminar el dispositivo: " + error.getMessage());
            return false;
        }
    }
}
