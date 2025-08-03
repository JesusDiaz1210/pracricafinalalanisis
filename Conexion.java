import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Conexion {
    // URL de conexión para SQL Server con Autenticación de Windows
    // ServerName: JESUS\SQLEXPRESS
    // databaseName: agenda_contactos
    // integratedSecurity=true: Habilita la autenticación de Windows
    // encrypt=false;trustServerCertificate=true;: Usado comúnmente en desarrollo para evitar problemas con SSL/TLS
    private static final String URL = "jdbc:sqlserver://JESUS\\SQLEXPRESS;databaseName=agenda_contactos;integratedSecurity=true;encrypt=false;trustServerCertificate=true;";

    // Cuando se usa integratedSecurity=true, no se necesitan USER ni PASSWORD.
    // Se utilizarán las credenciales del usuario de Windows que ejecuta la aplicación.
    private static final String USER = "";    // Dejar vacío
    private static final String PASSWORD = ""; // Dejar vacío

    public static Connection conectar() throws SQLException {
        try {
            // Carga explícita del driver JDBC de SQL Server.
            // Para Java 9+ y drivers modernos, Class.forName() no siempre es estrictamente necesario,
            // pero es una buena práctica incluirlo.
            Class.forName("com.microsoft.sqlserver.jdbc.SQLServerDriver");
        } catch (ClassNotFoundException e) {
            System.err.println("Error: Driver de SQL Server JDBC no encontrado. Asegúrate de tenerlo en tu classpath.");
            throw new SQLException("Driver JDBC de SQL Server no encontrado", e);
        }
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }
}