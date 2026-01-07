package bd;

import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Statement;

public class InstallationBD {

    public static void creerToutesTables(Connection conn) throws SQLException {
        Statement stmt = conn.createStatement();

        System.out.println("--- Réinitialisation de la structure BD ---");

        // 1. Suppression préalable
        // On supprime d'abord les tables qui ont des clés étrangères (Accord, Situation)
        stmt.executeUpdate("DROP TABLE IF EXISTS ACCORD");
        stmt.executeUpdate("DROP TABLE IF EXISTS SITUATION");
        stmt.executeUpdate("DROP TABLE IF EXISTS ETUDIANT");

        // 2. Création Table ETUDIANT
        String sqlEtu = "CREATE TABLE ETUDIANT (" +
                "num_etudiant VARCHAR(20) PRIMARY KEY, " +
                "num_ine VARCHAR(20) UNIQUE ," +
                "civilite VARCHAR(10), " +
                "nom VARCHAR(50), " +
                "prenom VARCHAR(50), " +
                "date_naissance DATE, " +
                "departement VARCHAR(50), " +
                "diplome_obtenu VARCHAR(50), " +
                "annee_obtention INT, " +
                "email_perso VARCHAR(100), " +
                "tel_perso VARCHAR(20), " +
                "adresse_postale VARCHAR(200))";
        stmt.executeUpdate(sqlEtu);
        System.out.println("Table ETUDIANT créée.");

        // 3. Création Table SITUATION
        String sqlSit = "CREATE TABLE SITUATION (" +
                "id_situation SERIAL PRIMARY KEY, " +
                "ref_etudiant VARCHAR(20) REFERENCES ETUDIANT(num_etudiant), " +
                "type_activite VARCHAR(50), " +
                "entreprise VARCHAR(100), " +
                "poste VARCHAR(100), " +
                "diplome_prepare VARCHAR(100), " +
                "date_maj DATE DEFAULT CURRENT_DATE)";
        stmt.executeUpdate(sqlSit);
        System.out.println("Table SITUATION créée.");

        // 4. Création Table ACCORD
        String sqlAcc = "CREATE TABLE ACCORD (" +
                "id_accord SERIAL PRIMARY KEY, " +
                "ref_etudiant VARCHAR(20) REFERENCES ETUDIANT(num_etudiant), " +
                "type_accord VARCHAR(50), " +
                "est_accepte BOOLEAN)";
        stmt.executeUpdate(sqlAcc);
        System.out.println("Table ACCORD créée.");

        stmt.close();
    }
}