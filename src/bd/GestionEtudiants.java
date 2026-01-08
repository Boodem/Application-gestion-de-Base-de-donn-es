package bd;

import modele.Etudiant;
import modele.Situation;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;


/**
 * Classe de gestion des étudiants et des données associées en base de données.
 */
public class GestionEtudiants {

    /**
     * Récupère la liste de tous les étudiants enregistrés en base de données.
     * @return une liste d'objets Etudiant
     * @throws SQLException si une erreur SQL survient lors de la récupération
     */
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

    /**
     * Ajoute un nouvel étudiant dans la base de données.
     * @param e l'étudiant à ajouter
     * @throws SQLException si une erreur SQL survient lors de l'insertion
     */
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

    /**
     * Met à jour les informations d'un étudiant existant.
     * @param e l'étudiant contenant les nouvelles informations
     * @throws SQLException si une erreur SQL survient lors de la mise à jour
     */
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

            pst.setString(12, e.getNumEtudiant());

            pst.executeUpdate();
        }
    }

    /**
     * Récupère un étudiant à partir de son numéro étudiant.
     * @param numEtudiant le numéro étudiant
     * @return l'étudiant correspondant ou null s'il n'existe pas
     * @throws SQLException si une erreur SQL survient
     */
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


    /**
     * Supprime un étudiant et toutes les données associées.
     * @param numEtudiant le numéro étudiant
     * @throws SQLException si une erreur SQL survient
     */
    public static void supprimerEtudiant(String numEtudiant) throws SQLException {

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

    /**
     * Récupère la situation actuelle d'un étudiant.
     * @param numEtudiant le numéro étudiant
     * @return la situation de l'étudiant ou code null si inexistante
     * @throws SQLException si une erreur SQL survient
     */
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
        return null;
    }

    /**
     * Sauvegarde la situation d'un étudiant.
     * @param s la situation à sauvegarder
     * @throws SQLException si une erreur SQL survient
     */
    public static void sauvegarderSituation(Situation s) throws SQLException {
        Situation existante = recupererSituation(s.getRefEtudiant());

        if (existante == null) {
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

    /**
     * Supprime la situation associée à un étudiant.
     * @param numEtudiant le numéro étudiant
     * @throws SQLException si une erreur SQL survient
     */
    public static void supprimerSituation(String numEtudiant) throws SQLException {
        String sql = "DELETE FROM SITUATION WHERE ref_etudiant = ?";

        try (Connection conn = ConnexionBD.connecter();
             PreparedStatement pst = conn.prepareStatement(sql)) {

            pst.setString(1, numEtudiant);
            pst.executeUpdate();
        }
    }

    /**
     * Ajoute ou met à jour un accord pour un étudiant.
     * @param a l'accord à sauvegarder
     * @throws SQLException si une erreur SQL survient
     */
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
                try (PreparedStatement pst = conn.prepareStatement(sqlInsert)) {
                    pst.setString(1, a.getRefEtudiant());
                    pst.setString(2, a.getTypeAccord());
                    pst.setBoolean(3, a.isEstAccepte());
                    pst.executeUpdate();
                }
            } else {
                try (PreparedStatement pst = conn.prepareStatement(sqlUpdate)) {
                    pst.setBoolean(1, a.isEstAccepte());
                    pst.setString(2, a.getRefEtudiant());
                    pst.setString(3, a.getTypeAccord());
                    pst.executeUpdate();
                }
            }
        }
    }

    /**
     * Récupère la liste des accords associés à un étudiant.
     * @param numEtudiant le numéro étudiant
     * @return la liste des accords
     * @throws SQLException si une erreur SQL survient
     */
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

    /**
     * Supprime tous les accords associés à un étudiant.
     * @param numEtudiant le numéro étudiant
     * @throws SQLException si une erreur SQL survient
     */
    public static void supprimerTousAccords(String numEtudiant) throws SQLException {
        String sql = "DELETE FROM ACCORD WHERE ref_etudiant = ?";

        try (Connection conn = ConnexionBD.connecter();
             PreparedStatement pst = conn.prepareStatement(sql)) {

            pst.setString(1, numEtudiant);
            pst.executeUpdate();
        }
    }

}
