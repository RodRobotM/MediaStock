package cl.duoc.mediastock.DAO;

import cl.duoc.mediastock.Conexion.Conexion;
import cl.duoc.mediastock.model.Arrendador;
import cl.duoc.mediastock.model.Arriendo;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.List;

public class ArriendoDAO {

    public int contarArriendosActivosPorRut(String rut) {
        String sql = "SELECT COUNT(*) FROM ARRIENDOS WHERE RUT_ARRENDADOR = ? AND ESTADO_ARRIENDO = 'ACTIVO'";
        try (Connection conn = Conexion.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, rut.toUpperCase());
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) return rs.getInt(1);
            }
        } catch (SQLException e) {
            System.err.println("Error al contar arriendos activos: " + e.getMessage());
        }
        return 0;
    }

    public boolean registrarArriendo(Arrendador arrendador, String codigoImplemento, String categoria,
                                     LocalDate fechaInicio, LocalDate fechaTermino) {
        if (contarArriendosActivosPorRut(arrendador.getRut()) >= 5) {
            throw new IllegalArgumentException("El arrendador ya tiene el máximo de 5 implementos activos.");
        }

        int dias = (int) ChronoUnit.DAYS.between(fechaInicio, fechaTermino);
        if (dias <= 0) dias = 1;

        double total = dias * Arriendo.obtenerTarifaDiaria(categoria);
        String tablaEquipo = obtenerTablaPorCategoria(categoria);

        String sqlInsert = "INSERT INTO ARRIENDOS (RUT_ARRENDADOR, NOMBRE_ARRENDADOR, DIRECCION, TELEFONO, CODIGO_IMPLEMENTO, CATEGORIA, FECHA_INICIO, FECHA_TERMINO, DIAS, TOTAL_PAGAR, ESTADO_ARRIENDO) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, 'ACTIVO')";
        String sqlUpdateEquipo = "UPDATE " + tablaEquipo + " SET ESTADO = 'ARRENDADO' WHERE CODIGO = ? AND ESTADO IN ('EN BODEGA', 'DEVUELTO')";

        try (Connection conn = Conexion.getConnection()) {
            conn.setAutoCommit(false);
            try (PreparedStatement psUpdate = conn.prepareStatement(sqlUpdateEquipo);
                 PreparedStatement psInsert = conn.prepareStatement(sqlInsert)) {

                psUpdate.setString(1, codigoImplemento);
                int filasAfectadas = psUpdate.executeUpdate();
                if (filasAfectadas == 0) {
                    conn.rollback();
                    throw new IllegalArgumentException("El equipo " + codigoImplemento + " no existe o ya está arrendado/en revisión.");
                }

                psInsert.setString(1, arrendador.getRut());
                psInsert.setString(2, arrendador.getNombre());
                psInsert.setString(3, arrendador.getDirecion());
                psInsert.setInt(4, arrendador.getNumero());
                psInsert.setString(5, codigoImplemento);
                psInsert.setString(6, categoria.toUpperCase());
                psInsert.setDate(7, Date.valueOf(fechaInicio));
                psInsert.setDate(8, Date.valueOf(fechaTermino));
                psInsert.setInt(9, dias);
                psInsert.setDouble(10, total);
                psInsert.executeUpdate();

                conn.commit();
                return true;
            } catch (Exception e) {
                conn.rollback();
                if (e instanceof IllegalArgumentException iae) throw iae;
                System.err.println("Error SQL al registrar arriendo: " + e.getMessage());
                return false;
            }
        } catch (SQLException e) {
            System.err.println("Error de conexión en ArriendoDAO: " + e.getMessage());
            return false;
        }
    }

    public boolean devolverArriendo(int idArriendo, String codigoImplemento, String categoria) {
        String sqlDevolver = "UPDATE ARRIENDOS SET ESTADO_ARRIENDO = 'FINALIZADO' WHERE ID_ARRIENDO = ?";
        String tablaEquipo = obtenerTablaPorCategoria(categoria);
        String sqlUpdateEquipo = "UPDATE " + tablaEquipo + " SET ESTADO = 'DEVUELTO' WHERE CODIGO = ?";

        try (Connection conn = Conexion.getConnection()) {
            conn.setAutoCommit(false);
            try (PreparedStatement psDev = conn.prepareStatement(sqlDevolver);
                 PreparedStatement psEq = conn.prepareStatement(sqlUpdateEquipo)) {

                psDev.setInt(1, idArriendo);
                psDev.executeUpdate();

                psEq.setString(1, codigoImplemento);
                psEq.executeUpdate();

                conn.commit();
                return true;
            } catch (SQLException e) {
                conn.rollback();
                System.err.println("Error al devolver arriendo: " + e.getMessage());
                return false;
            }
        } catch (SQLException e) {
            System.err.println("Error de conexión al devolver: " + e.getMessage());
            return false;
        }
    }

    public List<Arriendo> listarTodos() {
        List<Arriendo> lista = new ArrayList<>();
        String sql = "SELECT * FROM ARRIENDOS ORDER BY ID_ARRIENDO DESC";

        try (Connection conn = Conexion.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                lista.add(new Arriendo(
                        rs.getInt("ID_ARRIENDO"),
                        rs.getString("RUT_ARRENDADOR"),
                        rs.getString("NOMBRE_ARRENDADOR"),
                        rs.getString("DIRECCION"),
                        rs.getInt("TELEFONO"),
                        rs.getString("CODIGO_IMPLEMENTO"),
                        rs.getString("CATEGORIA"),
                        rs.getDate("FECHA_INICIO").toLocalDate(),
                        rs.getDate("FECHA_TERMINO").toLocalDate(),
                        rs.getInt("DIAS"),
                        rs.getDouble("TOTAL_PAGAR"),
                        rs.getString("ESTADO_ARRIENDO")
                ));
            }
        } catch (SQLException e) {
            System.err.println("Error al listar arriendos: " + e.getMessage());
        }
        return lista;
    }

    private String obtenerTablaPorCategoria(String categoria) {
        return switch (categoria.toUpperCase()) {
            case "AUDIO" -> "EQUIPO_AUDIO";
            case "VIDEO" -> "EQUIPO_VIDEO";
            case "CABLEADO" -> "CABLEADO";
            default -> throw new IllegalArgumentException("Categoría inválida: " + categoria);
        };
    }
}