import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;
// import java.util.Scanner; // Ya no necesitamos Scanner para la GUI

public class AgendaManager {
    // Si la aplicación es puramente GUI, puedes eliminar el Scanner
    // private final Scanner scanner = new Scanner(System.in);

    // MODIFICACIÓN: Ahora recibe un objeto Contacto directamente de la GUI
    public void agregar(Contacto contacto) throws SQLException { // Lanzamos SQLException para que la GUI la capture
        try (Connection conn = Conexion.conectar()) {
            String sql = "INSERT INTO contactos (nombre, apellidos, empresa, telefono, correo) VALUES (?, ?, ?, ?, ?)";
            try (PreparedStatement stmt = conn.prepareStatement(sql)) {
                stmt.setString(1, contacto.getNombre());
                stmt.setString(2, contacto.getApellidos());
                stmt.setString(3, contacto.getEmpresa());
                stmt.setString(4, contacto.getTelefono());
                stmt.setString(5, contacto.getCorreo());
                stmt.executeUpdate();
                // Ya no se imprime en consola
            }
        } catch (SQLException e) {
            System.err.println("Error de base de datos al agregar: " + e.getMessage());
            throw e; // Relanzar la excepción para que la GUI la maneje
        }
    }

    // MODIFICACIÓN: Adaptar para recibir ID y Contacto de la GUI
    public void modificar(int id, Contacto contacto) throws SQLException {
        try (Connection conn = Conexion.conectar()) {
            String sql = "UPDATE contactos SET nombre=?, apellidos=?, empresa=?, telefono=?, correo=? WHERE id=?";
            try (PreparedStatement stmt = conn.prepareStatement(sql)) {
                stmt.setString(1, contacto.getNombre());
                stmt.setString(2, contacto.getApellidos());
                stmt.setString(3, contacto.getEmpresa());
                stmt.setString(4, contacto.getTelefono());
                stmt.setString(5, contacto.getCorreo());
                stmt.setInt(6, id);
                int filas = stmt.executeUpdate();
                if (filas == 0) {
                    throw new SQLException("No se encontró el contacto con ID " + id + " para modificar.");
                }
            }
        } catch (SQLException e) {
            System.err.println("Error de base de datos al modificar: " + e.getMessage());
            throw e;
        }
    }

    // MODIFICACIÓN: Adaptar para recibir ID de la GUI
    public void eliminar(int id) throws SQLException {
        try (Connection conn = Conexion.conectar()) {
            String sql = "DELETE FROM contactos WHERE id=?";
            try (PreparedStatement stmt = conn.prepareStatement(sql)) {
                stmt.setInt(1, id);
                int filas = stmt.executeUpdate();
                if (filas == 0) {
                    throw new SQLException("No se encontró el contacto con ID " + id + " para eliminar.");
                }
            }
        } catch (SQLException e) {
            System.err.println("Error de base de datos al eliminar: " + e.getMessage());
            throw e;
        }
    }

    // El método listar() puede mantenerse similar, pero la GUI lo usará para poblar una tabla
    public List<Contacto> listar() throws SQLException {
        List<Contacto> lista = new ArrayList<>();
        String sql = "SELECT * FROM contactos";

        try (Connection conn = Conexion.conectar();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                Contacto contacto = new Contacto(
                    rs.getInt("id"),
                    rs.getString("nombre"),
                    rs.getString("apellidos"),
                    rs.getString("empresa"),
                    rs.getString("telefono"),
                    rs.getString("correo")
                );
                lista.add(contacto);
            }
        } catch (SQLException e) {
            System.err.println("Error al listar contactos: " + e.getMessage());
            throw e; // Relanzar para que la GUI lo maneje
        }
        return lista;
    }

    // El método leerContacto() ya no es necesario si la aplicación es puramente GUI
    /*
    private Contacto leerContacto() {
        System.out.print("Nombre: ");
        String nombre = scanner.nextLine();
        // ... (resto de la lectura) ...
        return new Contacto(nombre, apellidos, empresa, telefono, correo);
    }
    */
}