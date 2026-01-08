package bd;

import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Statement;

/**
 * Classe utilitaire permettant l'installation et l'initialisation
 * de la base de données.
 */
public class InstallationBD {


    /**
     * Crée l'ensemble des tables de la base de données.
     * La méthode commence par supprimer les tables existantes puis recrée les tables :
     * @param conn la connexion active à la base de données
     * @throws SQLException si une erreur SQL survient lors de la création des tables
     */
    public static void creerToutesTables(Connection conn) throws SQLException {
        Statement stmt = conn.createStatement();

        System.out.println("Réinitialisation de la structure BD");

        try { stmt.executeUpdate("DROP TABLE ACCORD"); } catch (SQLException ignored) {}
        try { stmt.executeUpdate("DROP TABLE SITUATION"); } catch (SQLException ignored) {}
        try { stmt.executeUpdate("DROP TABLE ETUDIANT"); } catch (SQLException ignored) {}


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

        String sqlSit = "CREATE TABLE SITUATION (" +
                "id_situation INT GENERATED ALWAYS AS IDENTITY PRIMARY KEY, " +
                "ref_etudiant VARCHAR(20) REFERENCES ETUDIANT(num_etudiant), " +
                "type_activite VARCHAR(50), " +
                "entreprise VARCHAR(100), " +
                "poste VARCHAR(100), " +
                "diplome_prepare VARCHAR(100), " +
                "date_maj DATE DEFAULT CURRENT_DATE)";
        stmt.executeUpdate(sqlSit);
        System.out.println("Table SITUATION créée.");

        String sqlAcc = "CREATE TABLE ACCORD (" +
                "id_accord INT GENERATED ALWAYS AS IDENTITY PRIMARY KEY, " +
                "ref_etudiant VARCHAR(20) REFERENCES ETUDIANT(num_etudiant), " +
                "type_accord VARCHAR(50), " +
                "est_accepte BOOLEAN)";
        stmt.executeUpdate(sqlAcc);
        System.out.println("Table ACCORD créée.");

        stmt.close();
    }

    /**
     * Insère des données de test dans les tables de la base de données.
     *
     * @param conn la connexion active à la base de données
     * @throws SQLException si une erreur SQL survient lors de l'insertion des données
     */
    public static void insererDonneesTest(Connection conn) throws SQLException {
        Statement stmt = conn.createStatement();

        System.out.println("Insertion de données de test...");

        // Étudiants
        stmt.executeUpdate(
                "INSERT INTO ETUDIANT (num_etudiant, num_ine, civilite, nom, prenom, date_naissance, departement, " +
                        "diplome_obtenu, annee_obtention, email_perso, tel_perso, adresse_postale) " +
                        "VALUES ('E001', 'INE001', 'M', 'Dupont', 'Lucas', DATE('2002-05-12'), 'Informatique', " +
                        "'Bac Général', 2020, 'lucas.dupont@mail.fr', '0600000001', 'Lens')"
        );

        stmt.executeUpdate(
                "INSERT INTO ETUDIANT (num_etudiant, num_ine, civilite, nom, prenom, date_naissance, departement, " +
                        "diplome_obtenu, annee_obtention, email_perso, tel_perso, adresse_postale) " +
                        "VALUES ('E002', 'INE002', 'F', 'Martin', 'Emma', DATE('2003-03-20'), 'Informatique', " +
                        "'Bac STI2D', 2021, 'emma.martin@mail.fr', '0600000002', 'Arras')"
        );

        // Situations
        stmt.executeUpdate(
                "INSERT INTO SITUATION (ref_etudiant, type_activite, entreprise, poste, diplome_prepare, date_maj) " +
                        "VALUES ('E001', 'Stage', 'Capgemini', 'Développeur Java', NULL, CURRENT_DATE)"
        );

        stmt.executeUpdate(
                "INSERT INTO SITUATION (ref_etudiant, type_activite, entreprise, poste, diplome_prepare, date_maj) " +
                        "VALUES ('E002', 'Études', NULL, NULL, 'BUT Informatique', CURRENT_DATE)"
        );

        // Accords
        stmt.executeUpdate(
                "INSERT INTO ACCORD (ref_etudiant, type_accord, est_accepte) " +
                        "VALUES ('E001', 'PROPOSITION_STAGE', true)"
        );

        stmt.executeUpdate(
                "INSERT INTO ACCORD (ref_etudiant, type_accord, est_accepte) " +
                        "VALUES ('E002', 'PROPOSITION_ALTERNANCE', false)"
        );

        stmt.close();
        System.out.println("Données de test insérées.");
    }

}