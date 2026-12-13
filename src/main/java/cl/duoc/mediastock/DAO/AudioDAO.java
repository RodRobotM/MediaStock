package cl.duoc.mediastock.DAO;

import cl.duoc.mediastock.Conexion.Conexion;
import cl.duoc.mediastock.model.EquipoAudio;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class AudioDAO {
//comentario
    public boolean agregar(EquipoAudio audio) {
        String sql = "INSERT INTO EQUIPO_AUDIO (CODIGO, MARCA, NOMBRE, MODELO, ESTADO, TIPO_CONEXION, CANT_CANALES) " +
                "VALUES (?, ?, ?, ?, ?, ?, ?)";
        try (Connection conn = Conexion.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, audio.getCodigo());
            ps.setString(2, audio.getMarca());
            ps.setString(3, audio.getNombre());
            ps.setString(4, audio.getModelo());
            ps.setString(5, audio.getEstado());
            ps.setString(6, audio.getTipoConexion());
            ps.setInt(7, audio.getCantCanales());

            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("Error al agregar EquipoAudio en Oracle: " + e.getMessage());
            return false;
        }
    }

    public List<EquipoAudio> listarTodos() {
        List<EquipoAudio> lista = new ArrayList<>();
        String sql = "SELECT CODIGO, MARCA, NOMBRE, MODELO, ESTADO, TIPO_CONEXION, CANT_CANALES FROM EQUIPO_AUDIO";

        try (Connection conn = Conexion.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                lista.add(mapearAudio(rs));
            }
        } catch (SQLException e) {
            System.err.println("Error al listar EquipoAudio en Oracle: " + e.getMessage());
        }
        return lista;
    }

    public EquipoAudio buscarPorCodigo(String codigo) {
        String sql = "SELECT CODIGO, MARCA, NOMBRE, MODELO, ESTADO, TIPO_CONEXION, CANT_CANALES " +
                "FROM EQUIPO_AUDIO WHERE UPPER(CODIGO) = UPPER(?)";

        try (Connection conn = Conexion.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, codigo.trim());
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return mapearAudio(rs);
                }
            }
        } catch (SQLException e) {
            System.err.println("Error al buscar EquipoAudio por código: " + e.getMessage());
        }
        return null;
    }

    public List<EquipoAudio> listarPorEstado(String estado) {
        List<EquipoAudio> lista = new ArrayList<>();
        String sql = "SELECT CODIGO, MARCA, NOMBRE, MODELO, ESTADO, TIPO_CONEXION, CANT_CANALES " +
                "FROM EQUIPO_AUDIO WHERE UPPER(ESTADO) = UPPER(?)";

        try (Connection conn = Conexion.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, estado.trim());
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    lista.add(mapearAudio(rs));
                }
            }
        } catch (SQLException e) {
            System.err.println("Error al filtrar EquipoAudio por estado: " + e.getMessage());
        }
        return lista;
    }

    public boolean actualizar(EquipoAudio audio) {
        String sql = "UPDATE EQUIPO_AUDIO SET MARCA = ?, NOMBRE = ?, MODELO = ?, ESTADO = ?, " +
                "TIPO_CONEXION = ?, CANT_CANALES = ? WHERE UPPER(CODIGO) = UPPER(?)";

        try (Connection conn = Conexion.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, audio.getMarca());
            ps.setString(2, audio.getNombre());
            ps.setString(3, audio.getModelo());
            ps.setString(4, audio.getEstado());
            ps.setString(5, audio.getTipoConexion());
            ps.setInt(6, audio.getCantCanales());
            ps.setString(7, audio.getCodigo());

            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("Error al actualizar EquipoAudio: " + e.getMessage());
            return false;
        }
    }

    public boolean eliminar(String codigo) {
        String sql = "DELETE FROM EQUIPO_AUDIO WHERE UPPER(CODIGO) = UPPER(?)";

        try (Connection conn = Conexion.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, codigo.trim());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("Error al eliminar EquipoAudio: " + e.getMessage());
            return false;
        }
    }

    private EquipoAudio mapearAudio(ResultSet rs) throws SQLException {
        return new EquipoAudio(
                rs.getString("CODIGO"),
                rs.getString("MARCA"),
                rs.getString("NOMBRE"),
                rs.getString("MODELO"),
                rs.getString("ESTADO"),
                rs.getString("TIPO_CONEXION"),
                rs.getInt("CANT_CANALES")
        );
    }
}