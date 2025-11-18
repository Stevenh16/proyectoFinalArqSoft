
package dao.connection;
import dao.connection.DataBaseConnection;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.logging.Level;
import java.util.logging.Logger;
/**
 *
 * @author Usuario
 */
// dao/PostgreConnection.java
public class PostgreConnection implements DataBaseConnection {
    private Connection connection;
    private static final String URL="jdbc:postgresql://localhost:5432/usuario";
    private static final String USER="postgres";
    private static final String PASSWORD="1605";

    public static Connection conexion() throws SQLException, ClassNotFoundException{
        Class.forName("org.postgresql.Driver");
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }

    @Override
    public Connection getConection() {
        try {
            return conexion();
        } catch (SQLException | ClassNotFoundException ex) {
            Logger.getLogger(PostgreConnection.class.getName()).log(Level.SEVERE, null, ex);
        }
        return null;
    }
}

