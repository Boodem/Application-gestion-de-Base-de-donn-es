package bd;

import modele.Etudiant;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class GestionEtudiants {

    // --- 1. LISTER TOUS (SELECT *) ---
    public static List<Etudiant> listerTous() throws SQLException {
        List<Etudiant> liste = new ArrayList<>();
        String sql = "SELECT * FROM ETUDIANT ORDER BY annee_obtention DESC, nom ASC"; // Tri par année [cite: 13]

        try (Connection conn = ConnexionBD.connecter();
             Statement stmt = conn.createStatement();
             ResultSet res = stmt.executeQuery(sql)) {

            while (res.next()) {
                Etudiant e = new Etudiant();
                e.setNumEtudiant(res.getString("num_etudiant"));
                e.setNumINE(res.getString("num_ine"));
                e.setNom(res.getString("nom"));
                e.setPrenom(res.getString("prenom"));
                e.setCivilite(res.getString("civilite"));
                e.setDateNaissance(res.getDate("date_naissance"));
                e.setDepartement(res.getString("departement"));
                e.setDiplomeObtenu(res.getString("diplome_obtenu"));
                e.setAnneeObtention(res.getInt("annee_obtention"));
                e.setEmailPerso(res.getString("email_perso"));
                e.setTelPerso(res.getString("tel_perso"));
                e.setAdressePostale(res.getString("adresse_postale"));
                liste.add(e);
            }
        }
        return liste;
    }

    // --- 2. AJOUTER (INSERT) ---
    public static void ajouterEtudiant(Etudiant e) throws SQLException {
        String sql = "INSERT INTO ETUDIANT (num_etudiant, num_ine, civilite, nom, prenom, date_naissance, " +
                "departement, diplome_obtenu, annee_obtention, email_perso, tel_perso, adresse_postale) " +
                "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";

        try (Connection conn = ConnexionBD.connecter();
             PreparedStatement pst = conn.prepareStatement(sql)) {

            pst.setString(1, e.getNumEtudiant());
            pst.setString(2, e.getNumINE());
            pst.setString(3, e.getCivilite());
            pst.setString(4, e.getNom());
            pst.setString(5, e.getPrenom());
            pst.setDate(6, e.getDateNaissance());
            pst.setString(7, e.getDepartement());
            pst.setString(8, e.getDiplomeObtenu());
            pst.setInt(9, e.getAnneeObtention());
            pst.setString(10, e.getEmailPerso());
            pst.setString(11, e.getTelPerso());
            pst.setString(12, e.getAdressePostale());

            pst.executeUpdate();
        }
    }

    // --- 3. MODIFIER (UPDATE) ---
    public static void modifierEtudiant(Etudiant e) throws SQLException {
        String sql = "UPDATE ETUDIANT SET num_ine=?, civilite=?, nom=?, prenom=?, date_naissance=?, " +
                "departement=?, diplome_obtenu=?, annee_obtention=?, email_perso=?, tel_perso=?, adresse_postale=? " +
                "WHERE num_etudiant=?"; // On utilise le Num Etudiant comme clé pour savoir qui modifier

        try (Connection conn = ConnexionBD.connecter();
             PreparedStatement pst = conn.prepareStatement(sql)) {

            pst.setString(1, e.getNumINE());
            pst.setString(2, e.getCivilite());
            pst.setString(3, e.getNom());
            pst.setString(4, e.getPrenom());
            pst.setDate(5, e.getDateNaissance());
            pst.setString(6, e.getDepartement());
            pst.setString(7, e.getDiplomeObtenu());
            pst.setInt(8, e.getAnneeObtention());
            pst.setString(9, e.getEmailPerso());
            pst.setString(10, e.getTelPerso());
            pst.setString(11, e.getAdressePostale());

            // Clause WHERE
            pst.setString(12, e.getNumEtudiant());

            pst.executeUpdate();
        }
    }

    // --- 4. SUPPRIMER (DELETE) ---
    public static void supprimerEtudiant(String numEtudiant) throws SQLException {
        // Suppression en cascade manuelle (si pas gérée par la BD)
        String sqlAcc = "DELETE FROM ACCORD WHERE ref_etudiant = ?";
        String sqlSit = "DELETE FROM SITUATION WHERE ref_etudiant = ?";
        String sqlEtu = "DELETE FROM ETUDIANT WHERE num_etudiant = ?";

        try (Connection conn = ConnexionBD.connecter()) {
            conn.setAutoCommit(false);
            try {
                try (PreparedStatement pst = conn.prepareStatement(sqlAcc)) { pst.setString(1, numEtudiant); pst.executeUpdate(); }
                try (PreparedStatement pst = conn.prepareStatement(sqlSit)) { pst.setString(1, numEtudiant); pst.executeUpdate(); }
                try (PreparedStatement pst = conn.prepareStatement(sqlEtu)) { pst.setString(1, numEtudiant); pst.executeUpdate(); }
                conn.commit();
            } catch (SQLException e) {
                conn.rollback();
                throw e;
            }
        }
    }
}