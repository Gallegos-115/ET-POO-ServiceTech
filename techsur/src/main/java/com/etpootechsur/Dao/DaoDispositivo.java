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
        String sql = "INSERT INTO DISPOSITIVO (marca, modelo, añodefrabricacion, costobasediagnostico, "
                + "codigo_id, estado, TipoDispostivo) VALUES (?, ?, ?, ?, ?, ?, ?)";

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
                        "INSERT INTO CONSOLA VALUES ((SELECT ID FROM DISPOSITIVO WHERE codigo_id = ?), ?, ?, ?)");
                ps2.setString(1, dispo.getId());
                int lector = 0;
                if (con.getTieneLectorDisco()) {
                    lector = 1;
                }
                ps2.setString(2, con.getGeneracion());
                ps2.setInt(3, lector);
                ps2.setInt(4, con.getMandosIncluidos());
                ps2.executeUpdate();
            } else if (dispo instanceof Notebook) {
                Notebook note = (Notebook) dispo;
                PreparedStatement ps2 = conn.prepareStatement(
                        "INSERT INTO NOTEBOOK VALUES ((SELECT ID FROM DISPOSITIVO WHERE codigo_id = ?), ?, ?, ?)");
                ps2.setString(1, dispo.getId());
                ps2.setDouble(2, note.getPulgadasPantalla());
                ps2.setInt(3, note.getRamGB());
                ps2.setString(4, note.getTipoDeAlmacencamiento());
                ps2.executeUpdate();
            } else if (dispo instanceof Smartphone) {
                Smartphone phone = (Smartphone) dispo;
                PreparedStatement ps2 = conn.prepareStatement(
                        "INSERT INTO SMARTPHONE VALUES ((SELECT ID FROM DISPOSITIVO WHERE codigo_id = ?), ?, ?, ?)");
                ps2.setString(1, dispo.getId());
                int red = 0;
                if (phone.getSoporte5G()) {
                    red = 1;
                }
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
                    "SELECT * FROM DISPOSITIVO, CONSOLA WHERE ID = consola_id");
            ResultSet rsConsola = psConsola.executeQuery();
            while (rsConsola.next()) {
                lista.add(new Consola(rsConsola.getString("codigo_id"), rsConsola.getString("marca"),
                        rsConsola.getString("modelo"), rsConsola.getInt("añodefrabricacion"),
                        rsConsola.getString("estado"),
                        rsConsola.getDouble("costobasediagnostico"), rsConsola.getString("Generacion"),
                        rsConsola.getInt("TieneLectorDisco") == 1, rsConsola.getInt("MandosIncluidos")));
            }

            PreparedStatement psNotebook = conn.prepareStatement(
                    "SELECT * FROM DISPOSITIVO, NOTEBOOK WHERE ID = notebook_id");
            ResultSet rsNotebook = psNotebook.executeQuery();
            while (rsNotebook.next()) {
                lista.add(new Notebook(rsNotebook.getString("codigo_id"), rsNotebook.getString("marca"),
                        rsNotebook.getString("modelo"), rsNotebook.getInt("añodefrabricacion"),
                        rsNotebook.getString("estado"),
                        rsNotebook.getDouble("costobasediagnostico"), rsNotebook.getDouble("PULGADAS_PANTALLA"),
                        rsNotebook.getInt("RamGB"), rsNotebook.getString("TipoDeAlmacenamiento")));
            }

            PreparedStatement psSmartphone = conn.prepareStatement(
                    "SELECT * FROM DISPOSITIVO, SMARTPHONE WHERE ID = smartphone_id");
            ResultSet rsSmartphone = psSmartphone.executeQuery();
            while (rsSmartphone.next()) {
                lista.add(new Smartphone(rsSmartphone.getString("codigo_id"), rsSmartphone.getString("marca"),
                        rsSmartphone.getString("modelo"), rsSmartphone.getInt("añodefrabricacion"),
                        rsSmartphone.getString("estado"),
                        rsSmartphone.getDouble("costobasediagnostico"), rsSmartphone.getInt("ALMACENAMIENTO"),
                        rsSmartphone.getInt("EstadoBateria"), rsSmartphone.getInt("Soporte5G") == 1));
            }

        } catch (SQLException error) {
            System.out.println("Error al listar los dispositivos: " + error.getMessage());
        }
        return lista;
    }

    public boolean actualizar(Dispositivo dispo) {
        String sql = "UPDATE DISPOSITIVO SET marca = ?, modelo = ?, añodefrabricacion = ?, "
                + "costobasediagnostico = ? WHERE codigo_id = ?";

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
                        "UPDATE CONSOLA SET Generacion = ?, TieneLectorDisco = ?, MandosIncluidos = ? WHERE consola_id = (SELECT ID FROM DISPOSITIVO WHERE codigo_id = ?)");
                ps2.setString(4, dispo.getId());
                int lector = 0;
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
                        "UPDATE NOTEBOOK SET PULGADAS_PANTALLA = ?, RamGB = ?, TipoDeAlmacenamiento = ? WHERE notebook_id = (SELECT ID FROM DISPOSITIVO WHERE codigo_id = ?)");
                ps2.setString(4, dispo.getId());
                ps2.setDouble(1, note.getPulgadasPantalla());
                ps2.setInt(2, note.getRamGB());
                ps2.setString(3, note.getTipoDeAlmacencamiento());
                ps2.executeUpdate();
            } else if (dispo instanceof Smartphone) {
                Smartphone phone = (Smartphone) dispo;
                PreparedStatement ps2 = conn.prepareStatement(
                        "UPDATE SMARTPHONE SET ALMACENAMIENTO = ?, EstadoBateria = ?, Soporte5G = ? WHERE smartphone_id = (SELECT ID FROM DISPOSITIVO WHERE codigo_id = ?)");
                ps2.setString(4, dispo.getId());
                int red = 0;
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
        String sql = "UPDATE DISPOSITIVO SET estado = ? WHERE codigo_id = ?";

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
                + " = (SELECT ID FROM DISPOSITIVO WHERE codigo_id = ?)";
        String sql = "DELETE FROM DISPOSITIVO WHERE codigo_id = ?";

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
