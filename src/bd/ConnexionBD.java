package bd;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 * Classe permettant d'établir une connexion à la base de données PostgreSQL.
 */
public class ConnexionBD {
    /**
     * l'URL de connexion à la base de données PostgreSQL.
     */
    private static final String URL = "jdbc:postgresql://localhost:5432/sae_s3_a_01";
    /**
     * le nom d'utilisateur de la base de données.
     */
    private static final String USER = "postgres";
    /**
     * le mot de passe de l'utilisateur de la base de données.
     */
    private static final String PASS = "azerty";


    /**
     * méthode pour établir une connexion à la base de données PostgreSQL.
     *
     * Cette méthode charge le driver JDBC PostgreSQL puis crée une connexion
     * en utilisant les paramètres définis dans la classe.
     *
     *
     * @return une instance de Connection représentant la connexion à la base de données
     * @throws SQLException si une erreur survient lors de l'établissement de la connexion
     */
    public static Connection connecter() throws SQLException {
        try {
            Class.forName("org.postgresql.Driver");
        } catch (ClassNotFoundException e) {
            System.err.println("Driver JDBC non trouvé !");
        }
        return DriverManager.getConnection(URL, USER, PASS);
    }
}