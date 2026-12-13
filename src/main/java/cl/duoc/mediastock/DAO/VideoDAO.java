package cl.duoc.mediastock.DAO;

import cl.duoc.mediastock.Conexion.Conexion; // Ajusta este import según donde esté tu clase de conexión
import cl.duoc.mediastock.model.EquipoVideo;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class VideoDAO {

    public boolean agregar(EquipoVideo video) {
        String sql = "INSERT INTO EQUIPO_VIDEO (CODIGO, MARCA, NOMBRE, MODELO, ESTADO, RESOLUCION, ZOOM, BATERIA) " +
                "VALUES (?, ?, ?, ?, ?, ?, ?, ?)";
        try (Connection conn = Conexion.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, video.getCodigo());
            ps.setString(2, video.getMarca());
            ps.setString(3, video.getNombre());
            ps.setString(4, video.getModelo());
            ps.setString(5, video.getEstado());
            ps.setString(6, video.getResolucion());
            ps.setInt(7, video.getZoom());
            ps.setInt(8, video.getBateria());

            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("Error al agregar EquipoVideo en Oracle: " + e.getMessage());
            return false;
        }
    }

    public List<EquipoVideo> listarTodos() {
        List<EquipoVideo> lista = new ArrayList<>();
        String sql = "SELECT CODIGO, MARCA, NOMBRE, MODELO, ESTADO, RESOLUCION, ZOOM, BATERIA FROM EQUIPO_VIDEO";

        try (Connection conn = Conexion.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                lista.add(mapearVideo(rs));
            }
        } catch (SQLException e) {
            System.err.println("Error al listar EquipoVideo en Oracle: " + e.getMessage());
        }
        return lista;
    }

    public EquipoVideo buscarPorCodigo(String codigo) {
        String sql = "SELECT CODIGO, MARCA, NOMBRE, MODELO, ESTADO, RESOLUCION, ZOOM, BATERIA " +
                "FROM EQUIPO_VIDEO WHERE UPPER(CODIGO) = UPPER(?)";

        try (Connection conn = Conexion.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, codigo.trim());
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return mapearVideo(rs);
                }
            }
        } catch (SQLException e) {
            System.err.println("Error al buscar EquipoVideo por código: " + e.getMessage());
        }
        return null;
    }

    public List<EquipoVideo> listarPorEstado(String estado) {
        List<EquipoVideo> lista = new ArrayList<>();
        String sql = "SELECT CODIGO, MARCA, NOMBRE, MODELO, ESTADO, RESOLUCION, ZOOM, BATERIA " +
                "FROM EQUIPO_VIDEO WHERE UPPER(ESTADO) = UPPER(?)";

        try (Connection conn = Conexion.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, estado.trim());
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    lista.add(mapearVideo(rs));
                }
            }
        } catch (SQLException e) {
            System.err.println("Error al filtrar EquipoVideo por estado: " + e.getMessage());
        }
        return lista;
    }

    public boolean actualizar(EquipoVideo video) {
        String sql = "UPDATE EQUIPO_VIDEO SET MARCA = ?, NOMBRE = ?, MODELO = ?, ESTADO = ?, " +
                "RESOLUCION = ?, ZOOM = ?, BATERIA = ? WHERE UPPER(CODIGO) = UPPER(?)";

        try (Connection conn = Conexion.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, video.getMarca());
            ps.setString(2, video.getNombre());
            ps.setString(3, video.getModelo());
            ps.setString(4, video.getEstado());
            ps.setString(5, video.getResolucion());
            ps.setInt(6, video.getZoom());
            ps.setInt(7, video.getBateria());
            ps.setString(8, video.getCodigo());

            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("Error al actualizar EquipoVideo: " + e.getMessage());
            return false;
        }
    }

    public boolean eliminar(String codigo) {
        String sql = "DELETE FROM EQUIPO_VIDEO WHERE UPPER(CODIGO) = UPPER(?)";

        try (Connection conn = Conexion.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, codigo.trim());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("Error al eliminar EquipoVideo: " + e.getMessage());
            return false;
        }
    }

    private EquipoVideo mapearVideo(ResultSet rs) throws SQLException {
        return new EquipoVideo(
                rs.getString("CODIGO"),
                rs.getString("MARCA"),
                rs.getString("NOMBRE"),
                rs.getString("MODELO"),
                rs.getString("ESTADO"),
                rs.getString("RESOLUCION"),
                rs.getInt("ZOOM"),
                rs.getInt("BATERIA")
        );
    }
}