package cl.duoc.mediastock.Conexion;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Conexion {

    // Ruta relativa: apunta directo a la carpeta dentro de MediaStock
    private static final String RUTA_WALLET = "Wallet_POODATABASE";

    // Alias de conexión (revisa el nombre exacto en tu archivo tnsnames.ora, ej: poodatabase_high)
    private static final String TNS_ALIAS = "poodatabase_high";

    private static final String URL = "jdbc:oracle:thin:@" + TNS_ALIAS + "?TNS_ADMIN=" + RUTA_WALLET;

    // Credenciales de tu base de datos Oracle
    private static final String USER = "ADMIN";
    private static final String PASS = "MediaStock26";

    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASS);
    }
}