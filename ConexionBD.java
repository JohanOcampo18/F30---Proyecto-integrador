import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

/** Persistencia: conexión simple a SQLite local con try-with-resources. */
public class ConexionBD {
    private static final String URL = "jdbc:sqlite:cafeteria.db";

    /** Devuelve un mensaje con el resultado de la conexión (éxito o error). */
    public String probarConexion() {
        try (Connection con = DriverManager.getConnection(URL);
             Statement st = con.createStatement()) {

            st.execute("CREATE TABLE IF NOT EXISTS pedidos (id INTEGER PRIMARY KEY AUTOINCREMENT, total REAL)");
            try (ResultSet rs = st.executeQuery("SELECT COUNT(*) FROM pedidos")) {
                int n = rs.next() ? rs.getInt(1) : 0;
                return "Conexión a la base de datos exitosa. Pedidos guardados: " + n;
            }
        } catch (SQLException e) {
            return "ERROR de conexión a la base de datos: " + e.getMessage();
        }
    }

    /** Guarda el total final de un pedido. */
    public String guardarPedido(double totalFinal) {
        String sql = "INSERT INTO pedidos(total) VALUES (" + totalFinal + ")";
        try (Connection con = DriverManager.getConnection(URL);
             Statement st = con.createStatement()) {
            st.executeUpdate(sql);
            return "Pedido guardado en la base de datos.";
        } catch (SQLException e) {
            return "ERROR al guardar el pedido: " + e.getMessage();
        }
    }
}
