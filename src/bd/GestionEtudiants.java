package bd;

import modele.Etudiant;
import modele.Situation;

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

    public static Etudiant recupererEtudiant(String numEtudiant) throws SQLException {
        String sql = "SELECT * FROM ETUDIANT WHERE num_etudiant = ?";

        try (Connection conn = ConnexionBD.connecter();
             PreparedStatement pst = conn.prepareStatement(sql)) {

            pst.setString(1, numEtudiant);
            ResultSet res = pst.executeQuery();

            if (res.next()) {
                Etudiant e = new Etudiant();
                e.setNumEtudiant(res.getString("num_etudiant"));
                e.setNumINE(res.getString("num_ine"));
                e.setCivilite(res.getString("civilite"));
                e.setNom(res.getString("nom"));
                e.setPrenom(res.getString("prenom"));
                e.setDateNaissance(res.getDate("date_naissance"));
                e.setDepartement(res.getString("departement"));
                e.setDiplomeObtenu(res.getString("diplome_obtenu"));
                e.setAnneeObtention(res.getInt("annee_obtention"));
                e.setEmailPerso(res.getString("email_perso"));
                e.setTelPerso(res.getString("tel_perso"));
                e.setAdressePostale(res.getString("adresse_postale"));
                return e;
            }
        }
        return null;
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

    // ... (à la suite des autres méthodes)

    // --- GESTION DES SITUATIONS (Partie 2 du sujet) ---

    // 1. Récupérer la situation d'un étudiant
    public static Situation recupererSituation(String numEtudiant) throws SQLException {
        String sql = "SELECT * FROM SITUATION WHERE ref_etudiant = ?";
        try (Connection conn = ConnexionBD.connecter();
             PreparedStatement pst = conn.prepareStatement(sql)) {
            pst.setString(1, numEtudiant);
            ResultSet res = pst.executeQuery();
            if (res.next()) {
                Situation s = new Situation();
                s.setIdSituation(res.getInt("id_situation"));
                s.setRefEtudiant(res.getString("ref_etudiant"));
                s.setTypeActivite(res.getString("type_activite"));
                s.setEntreprise(res.getString("entreprise"));
                s.setPoste(res.getString("poste"));
                s.setDiplomePrepare(res.getString("diplome_prepare"));
                s.setDateMaj(res.getDate("date_maj"));
                return s;
            }
        }
        return null; // Pas de situation trouvée
    }

    // 2. Sauvegarder (Ajout ou Modification intelligente)
    public static void sauvegarderSituation(Situation s) throws SQLException {
        // On vérifie d'abord si une situation existe déjà pour cet étudiant
        Situation existante = recupererSituation(s.getRefEtudiant());

        if (existante == null) {
            // INSERTION (Nouvelle situation)
            String sql = "INSERT INTO SITUATION (ref_etudiant, type_activite, entreprise, poste, diplome_prepare, date_maj) VALUES (?, ?, ?, ?, ?, CURRENT_DATE)";
            try (Connection conn = ConnexionBD.connecter();
                 PreparedStatement pst = conn.prepareStatement(sql)) {
                pst.setString(1, s.getRefEtudiant());
                pst.setString(2, s.getTypeActivite());
                pst.setString(3, s.getEntreprise());
                pst.setString(4, s.getPoste());
                pst.setString(5, s.getDiplomePrepare());
                pst.executeUpdate();
            }
        } else {
            // MODIFICATION (Mise à jour)
            String sql = "UPDATE SITUATION SET type_activite=?, entreprise=?, poste=?, diplome_prepare=?, date_maj=CURRENT_DATE WHERE ref_etudiant=?";
            try (Connection conn = ConnexionBD.connecter();
                 PreparedStatement pst = conn.prepareStatement(sql)) {
                pst.setString(1, s.getTypeActivite());
                pst.setString(2, s.getEntreprise());
                pst.setString(3, s.getPoste());
                pst.setString(4, s.getDiplomePrepare());
                pst.setString(5, s.getRefEtudiant());
                pst.executeUpdate();
            }
        }
    }


    // --- GESTION DES ACCORDS (Partie 3 du sujet) ---

    // 1. Ajouter ou modifier un accord
    public static void sauvegarderAccord(modele.Accord a) throws SQLException {

        String sqlCheck = "SELECT COUNT(*) FROM ACCORD WHERE ref_etudiant = ? AND type_accord = ?";
        String sqlInsert = "INSERT INTO ACCORD (ref_etudiant, type_accord, est_accepte) VALUES (?, ?, ?)";
        String sqlUpdate = "UPDATE ACCORD SET est_accepte = ? WHERE ref_etudiant = ? AND type_accord = ?";

        try (Connection conn = ConnexionBD.connecter();
             PreparedStatement check = conn.prepareStatement(sqlCheck)) {

            check.setString(1, a.getRefEtudiant());
            check.setString(2, a.getTypeAccord());
            ResultSet rs = check.executeQuery();
            rs.next();

            if (rs.getInt(1) == 0) {
                // INSERT
                try (PreparedStatement pst = conn.prepareStatement(sqlInsert)) {
                    pst.setString(1, a.getRefEtudiant());
                    pst.setString(2, a.getTypeAccord());
                    pst.setBoolean(3, a.isEstAccepte());
                    pst.executeUpdate();
                }
            } else {
                // UPDATE
                try (PreparedStatement pst = conn.prepareStatement(sqlUpdate)) {
                    pst.setBoolean(1, a.isEstAccepte());
                    pst.setString(2, a.getRefEtudiant());
                    pst.setString(3, a.getTypeAccord());
                    pst.executeUpdate();
                }
            }
        }
    }

    // 2. Lister les accords d’un étudiant
    public static List<modele.Accord> listerAccords(String numEtudiant) throws SQLException {

        List<modele.Accord> accords = new ArrayList<>();
        String sql = "SELECT * FROM ACCORD WHERE ref_etudiant = ?";

        try (Connection conn = ConnexionBD.connecter();
             PreparedStatement pst = conn.prepareStatement(sql)) {

            pst.setString(1, numEtudiant);
            ResultSet rs = pst.executeQuery();

            while (rs.next()) {
                modele.Accord a = new modele.Accord(
                        rs.getString("type_accord"),
                        rs.getBoolean("est_accepte")
                );
                a.setRefEtudiant(numEtudiant);
                accords.add(a);
            }
        }
        return accords;
    }


}
