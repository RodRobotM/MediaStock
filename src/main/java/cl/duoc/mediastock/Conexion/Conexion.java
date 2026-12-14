package cl.duoc.mediastock.Conexion;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 * Clase encargada de establecer la conexión JDBC segura (mTLS) con Oracle Cloud Autonomous Database.
 * Utiliza una Wallet local para autenticar el cliente sin necesidad de configurar variables de entorno externas.
 */
public class Conexion {

    // Ruta relativa hacia la carpeta descomprimida de la Wallet dentro de la raíz del proyecto
    private static final String RUTA_WALLET = "Wallet_POODATABASE";

    // Alias definido dentro del archivo tnsnames.ora que indica la instancia y nivel de servicio
    private static final String TNS_ALIAS = "poodatabase_high";

    // Cadena de conexión JDBC Thin apuntando al directorio TNS_ADMIN de la Wallet
    private static final String URL = "jdbc:oracle:thin:@" + TNS_ALIAS + "?TNS_ADMIN=" + RUTA_WALLET;

    // Credenciales del esquema en Oracle Cloud donde residen las tablas del sistema
    private static final String USER = "ADMIN";
    private static final String PASS = "MediaStock26";

    /**
     * Crea y retorna una nueva sesión activa contra la base de datos Oracle.
     *
     * @return Objeto Connection listo para ejecutar sentencias SQL o transacciones.
     * @throws SQLException Si fallan las credenciales, la red o la ruta de la Wallet.
     */
    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASS);
    }
}