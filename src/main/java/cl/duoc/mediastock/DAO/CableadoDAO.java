package cl.duoc.mediastock.DAO;

import cl.duoc.mediastock.Conexion.Conexion;
import cl.duoc.mediastock.model.Cableado;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class CableadoDAO {

    public boolean agregar(Cableado cableado) {
        String sql = "INSERT INTO CABLEADO (CODIGO, MARCA, NOMBRE, MODELO, ESTADO, TIPO_CABLE, LARGO_CABLE) " +
                "VALUES (?, ?, ?, ?, ?, ?, ?)";
        try (Connection conn = Conexion.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, cableado.getCodigo());
            ps.setString(2, cableado.getMarca());
            ps.setString(3, cableado.getNombre());
            ps.setString(4, cableado.getModelo());
            ps.setString(5, cableado.getEstado());
            ps.setString(6, cableado.getTipoCable());
            ps.setDouble(7, cableado.getLargoCable());

            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("Error al agregar Cableado en Oracle: " + e.getMessage());
            return false;
        }
    }

    public List<Cableado> listarTodos() {
        List<Cableado> lista = new ArrayList<>();
        String sql = "SELECT CODIGO, MARCA, NOMBRE, MODELO, ESTADO, TIPO_CABLE, LARGO_CABLE FROM CABLEADO";

        try (Connection conn = Conexion.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                lista.add(mapearCableado(rs));
            }
        } catch (SQLException e) {
            System.err.println("Error al listar Cableado en Oracle: " + e.getMessage());
        }
        return lista;
    }

    public Cableado buscarPorCodigo(String codigo) {
        String sql = "SELECT CODIGO, MARCA, NOMBRE, MODELO, ESTADO, TIPO_CABLE, LARGO_CABLE " +
                "FROM CABLEADO WHERE UPPER(CODIGO) = UPPER(?)";

        try (Connection conn = Conexion.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, codigo.trim());
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return mapearCableado(rs);
                }
            }
        } catch (SQLException e) {
            System.err.println("Error al buscar Cableado por código: " + e.getMessage());
        }
        return null;
    }

    public List<Cableado> listarPorEstado(String estado) {
        List<Cableado> lista = new ArrayList<>();
        String sql = "SELECT CODIGO, MARCA, NOMBRE, MODELO, ESTADO, TIPO_CABLE, LARGO_CABLE " +
                "FROM CABLEADO WHERE UPPER(ESTADO) = UPPER(?)";

        try (Connection conn = Conexion.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, estado.trim());
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    lista.add(mapearCableado(rs));
                }
            }
        } catch (SQLException e) {
            System.err.println("Error al filtrar Cableado por estado: " + e.getMessage());
        }
        return lista;
    }

    public boolean actualizar(Cableado cableado) {
        String sql = "UPDATE CABLEADO SET MARCA = ?, NOMBRE = ?, MODELO = ?, ESTADO = ?, " +
                "TIPO_CABLE = ?, LARGO_CABLE = ? WHERE UPPER(CODIGO) = UPPER(?)";

        try (Connection conn = Conexion.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, cableado.getMarca());
            ps.setString(2, cableado.getNombre());
            ps.setString(3, cableado.getModelo());
            ps.setString(4, cableado.getEstado());
            ps.setString(5, cableado.getTipoCable());
            ps.setDouble(6, cableado.getLargoCable());
            ps.setString(7, cableado.getCodigo());

            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("Error al actualizar Cableado: " + e.getMessage());
            return false;
        }
    }

    public boolean eliminar(String codigo) {
        String sql = "DELETE FROM CABLEADO WHERE UPPER(CODIGO) = UPPER(?)";

        try (Connection conn = Conexion.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, codigo.trim());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("Error al eliminar Cableado: " + e.getMessage());
            return false;
        }
    }

    private Cableado mapearCableado(ResultSet rs) throws SQLException {
        return new Cableado(
                rs.getString("CODIGO"),
                rs.getString("MARCA"),
                rs.getString("NOMBRE"),
                rs.getString("MODELO"),
                rs.getString("ESTADO"),
                rs.getString("TIPO_CABLE"),
                rs.getDouble("LARGO_CABLE")
        );
    }
}