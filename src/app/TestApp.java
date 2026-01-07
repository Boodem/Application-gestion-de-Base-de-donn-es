package app;

import bd.ConnexionBD;
import bd.InstallationBD;
import bd.GestionEtudiants;
import modele.Etudiant;

import java.sql.Connection;
import java.sql.Date;
import java.sql.SQLException;
import java.util.List;

public class TestApp {

    public static void main(String[] args) {
        System.out.println("==========================================");
        System.out.println("   POPULATION DE LA BASE   ");
        System.out.println("==========================================");

        try {
            // 1. ON VIDE TOUT ET ON RECRÉE (Pour partir propre)
            System.out.println("[1] Nettoyage de la base...");
            try (Connection conn = ConnexionBD.connecter()) {
                InstallationBD.creerToutesTables(conn);
            }

            // 2. INSERTION DES 5 PERSONNAGES
            System.out.println("[2] Ajout des étudiants...");

            // --- Team 7 (Naruto) ---
            creerRapide("2024001", "KONOHA001", "M.", "UZUMAKI", "Naruto",
                    "2002-10-10", "Informatique", "BUT Informatique", 2024,
                    "hokage.orange@konoha.fr", "06.10.10.10.10", "1 Place du Village Caché");

            creerRapide("2024002", "KONOHA002", "M.", "UCHIHA", "Sasuke",
                    "2002-07-23", "Réseaux & Télécoms", "BUT R&T", 2024,
                    "vengeur.sombre@konoha.fr", "06.23.07.00.00", "Quartier Uchiha, Konoha");

            creerRapide("2024003", "KONOHA003", "Mme", "HARUNO", "Sakura",
                    "2002-03-28", "Génie Biologique", "BUT GB", 2024,
                    "sakura.medic@konoha.fr", "06.28.03.00.00", "Hôpital de Konoha");

            // --- Team Raimon (Inazuma Eleven) ---
            creerRapide("2024004", "RAIMON001", "M.", "EVANS", "Mark",
                    "2004-08-22", "GEA", "BUT GEA", 2025,
                    "mamoru.endou@raimon.jp", "07.01.01.01.01", "Tour d'Acier, Inazuma Town");

            creerRapide("2024005", "RAIMON002", "M.", "BLAZE", "Axel",
                    "2004-05-30", "Informatique", "BUT Informatique", 2025,
                    "gouenji.striker@raimon.jp", "07.10.09.08.07", "Hôpital Inazuma, Chambre Julia");

            System.out.println("5 Étudiants ajoutés avec succès !");

            // 3. VÉRIFICATION (Affichage)
            System.out.println("\n[3] Liste actuelle en base :");
            List<Etudiant> liste = GestionEtudiants.listerTous();

            // Affichage format tableau simple dans la console
            System.out.printf("%-10s %-15s %-15s %-20s %-25s%n", "ID", "NOM", "PRENOM", "DIPLOME", "EMAIL");
            System.out.println("---------------------------------------------------------------------------------");
            for (Etudiant e : liste) {
                System.out.printf("%-10s %-15s %-15s %-20s %-25s%n",
                        e.getNumEtudiant(), e.getNom(), e.getPrenom(), e.getDiplomeObtenu(), e.getEmailPerso());
            }

        } catch (SQLException ex) {
            ex.printStackTrace();
        }
    }

    // --- PETITE MÉTHODE POUR ALLER PLUS VITE ---
    // (Évite de faire 12 "setters" à chaque fois dans le main)
    private static void creerRapide(String id, String ine, String civ, String nom, String prenom,
                                    String dateNaiss, String dept, String diplome, int annee,
                                    String email, String tel, String adresse) throws SQLException {

        Etudiant e = new Etudiant();
        e.setNumEtudiant(id);
        e.setNumINE(ine);
        e.setCivilite(civ);
        e.setNom(nom);
        e.setPrenom(prenom);
        e.setDateNaissance(Date.valueOf(dateNaiss)); // Format YYYY-MM-DD
        e.setDepartement(dept);
        e.setDiplomeObtenu(diplome);
        e.setAnneeObtention(annee);
        e.setEmailPerso(email);
        e.setTelPerso(tel);
        e.setAdressePostale(adresse);

        GestionEtudiants.ajouterEtudiant(e);
    }
}