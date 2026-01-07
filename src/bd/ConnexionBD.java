package bd;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConnexionBD {
    // Paramètres pour PostgreSQL
    private static final String URL = "jdbc:postgresql://localhost:5432/sae_s3_a_01";
    private static final String USER = "postgres";
    private static final String PASS = "azerty";

    public static Connection connecter() throws SQLException {
        try {
            Class.forName("org.postgresql.Driver");
        } catch (ClassNotFoundException e) {
            System.err.println("Driver JDBC non trouvé !");
        }
        return DriverManager.getConnection(URL, USER, PASS);
    }
}