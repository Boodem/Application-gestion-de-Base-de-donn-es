package app;

import bd.ConnexionBD;
import bd.InstallationBD;
import bd.GestionEtudiants;
import modele.Etudiant;
import modele.Situation;

import java.sql.*;
import java.util.List;
import java.util.Scanner;

import static bd.GestionEtudiants.recupererSituation;

public class TestApp {
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {

            try (Connection conn = ConnexionBD.connecter()) {
                InstallationBD.creerToutesTables(conn);
            }

            int choix;
            do {
                System.out.println("===== MENU =====");
                System.out.println("1. Ajouter un étudiant");
                System.out.println("2. Lister les étudiants");
                System.out.println("3. Modifier un étudiant");
                System.out.println("4. Ajouter / modifier une situation");
                System.out.println("5. Afficher la situation d’un étudiant");
                System.out.println("6. Ajouter / modifier un accord");
                System.out.println("7. Afficher les accords d’un étudiant");
                System.out.println("0. Quitter");
                System.out.print("Votre choix : ");
                choix = sc.nextInt();
                sc.nextLine();

                switch (choix) {

                    case 1 -> {
                        Etudiant e = new Etudiant();

                        System.out.print("Num étudiant : ");
                        String numEtudiant = sc.nextLine();
                        if (GestionEtudiants.recupererEtudiant(numEtudiant) != null) {
                            System.out.println("Ce numéro est déjà attribué à un étudiant");
                            break;
                        }
                        e.setNumEtudiant(numEtudiant);

                        System.out.print("INE : ");
                        String ine = sc.nextLine();
                        boolean ineExiste = false;
                        for (Etudiant etu : GestionEtudiants.listerTous()) {
                            if (ine.equals(etu.getNumINE())) {
                                ineExiste = true;
                                break;
                            }
                        }
                        if (ineExiste) {
                            System.out.println("Ine déjà attribué à un autre étudiant");
                            break;
                        }
                        e.setNumINE(ine);

                        System.out.print("Civilité : ");
                        e.setCivilite(sc.nextLine());

                        System.out.print("Nom : ");
                        e.setNom(sc.nextLine());

                        System.out.print("Prénom : ");
                        e.setPrenom(sc.nextLine());

                        System.out.print("Date naissance (YYYY-MM-DD) : ");
                        e.setDateNaissance(Date.valueOf(sc.nextLine()));

                        System.out.print("Département : ");
                        e.setDepartement(sc.nextLine());

                        System.out.print("Diplôme obtenu : ");
                        e.setDiplomeObtenu(sc.nextLine());

                        System.out.print("Année obtention : ");
                        String anneeStr = sc.nextLine();
                        e.setAnneeObtention(Integer.parseInt(anneeStr));

                        System.out.print("Email : ");
                        e.setEmailPerso(sc.nextLine());

                        System.out.print("Téléphone : ");
                        e.setTelPerso(sc.nextLine());

                        System.out.print("Adresse : ");
                        e.setAdressePostale(sc.nextLine());

                        GestionEtudiants.ajouterEtudiant(e);
                        System.out.println("Étudiant ajouté.");
                    }

                    case 2 -> {
                        List<Etudiant> liste = GestionEtudiants.listerTous();
                        for (Etudiant e : liste) {
                            System.out.println(e.getNumEtudiant() + " | " +
                                    e.getNom() + " " + e.getPrenom() +
                                    " | " + e.getDiplomeObtenu());
                        }
                    }

                    case 3 -> {
                        System.out.print("Num étudiant à modifier : ");
                        String id = sc.nextLine();

                        Etudiant e = GestionEtudiants.recupererEtudiant(id);

                        // On vérifie si l'étudiant existe ou non
                        if (e == null) {
                            System.out.println("L'étudiant n'existe pas.");
                            break;
                        }

                        System.out.println("Ne rien écrire si vous voulez laisser la valeur déjà présente");

                        System.out.print("INE (" + e.getNumINE() + ") : ");
                        String ine = sc.nextLine();
                        if (!ine.isEmpty()) e.setNumINE(ine);

                        System.out.print("Civilité (" + e.getCivilite() + ") : ");
                        String civ = sc.nextLine();
                        if (!civ.isEmpty()) e.setCivilite(civ);

                        System.out.print("Nom (" + e.getNom() + ") : ");
                        String nom = sc.nextLine();
                        if (!nom.isEmpty()) e.setNom(nom);

                        System.out.print("Prénom (" + e.getPrenom() + ") : ");
                        String prenom = sc.nextLine();
                        if (!prenom.isEmpty()) e.setPrenom(prenom);

                        System.out.print("Date naissance (" + e.getDateNaissance() + ") : ");
                        String date = sc.nextLine();
                        if (!date.isEmpty()) e.setDateNaissance(Date.valueOf(date));

                        System.out.print("Département (" + e.getDepartement() + ") : ");
                        String dep = sc.nextLine();
                        if (!dep.isEmpty()) e.setDepartement(dep);

                        System.out.print("Diplôme (" + e.getDiplomeObtenu() + ") : ");
                        String dip = sc.nextLine();
                        if (!dip.isEmpty()) e.setDiplomeObtenu(dip);

                        System.out.print("Année obtention (" + e.getAnneeObtention() + ") : ");
                        String annee = sc.nextLine();
                        if (!annee.isEmpty()) e.setAnneeObtention(Integer.parseInt(annee));

                        System.out.print("Email (" + e.getEmailPerso() + ") : ");
                        String email = sc.nextLine();
                        if (!email.isEmpty()) e.setEmailPerso(email);

                        System.out.print("Téléphone (" + e.getTelPerso() + ") : ");
                        String tel = sc.nextLine();
                        if (!tel.isEmpty()) e.setTelPerso(tel);

                        System.out.print("Adresse (" + e.getAdressePostale() + ") : ");
                        String adr = sc.nextLine();
                        if (!adr.isEmpty()) e.setAdressePostale(adr);

                        GestionEtudiants.modifierEtudiant(e);
                        System.out.println("Étudiant modifié.");
                    }

                    case 4 -> {
                        System.out.print("Num étudiant : ");
                        String refEtudiant = sc.nextLine();

                        // On vérifie si l'étudiant existe ou non
                        Etudiant e = GestionEtudiants.recupererEtudiant(refEtudiant);
                        if (e == null) {
                            System.out.println("Étudiant introuvable. Retour au menu.");
                            break;
                        }

                        Situation s = new Situation();
                        s.setRefEtudiant(refEtudiant);

                        System.out.print("Type d'activité : ");
                        s.setTypeActivite(sc.nextLine());

                        System.out.print("Entreprise (ou vide) : ");
                        String ent = sc.nextLine();
                        s.setEntreprise(ent.isEmpty() ? null : ent);

                        System.out.print("Poste (ou vide) : ");
                        String poste = sc.nextLine();
                        s.setPoste(poste.isEmpty() ? null : poste);

                        System.out.print("Diplôme préparé (ou vide) : ");
                        String dip = sc.nextLine();
                        s.setDiplomePrepare(dip.isEmpty() ? null : dip);

                        GestionEtudiants.sauvegarderSituation(s);
                        System.out.println("Situation enregistrée / modifiée.");
                    }

                    case 5 -> {
                        System.out.print("Num étudiant : ");
                        Situation s = recupererSituation(sc.nextLine());

                        if (s != null) {
                            System.out.println("Activité : " + s.getTypeActivite());
                            System.out.println("Entreprise : " + s.getEntreprise());
                            System.out.println("Poste : " + s.getPoste());
                            System.out.println("MAJ : " + s.getDateMaj());
                        } else {
                            System.out.println("Aucune situation trouvée.");
                        }
                    }

                    case 6 -> {
                        System.out.print("Num étudiant : ");
                        String refEtudiant = sc.nextLine();

                        // On vérifie si l'étudiant existe ou non
                        Etudiant e = GestionEtudiants.recupererEtudiant(refEtudiant);
                        if (e == null) {
                            System.out.println("Étudiant introuvable. Retour au menu.");
                            break;
                        }

                        System.out.print("Type d'accord (ex: PROPOSITION_STAGE) : ");
                        String type = sc.nextLine();

                        System.out.print("Accord accepté ? (true / false) : ");
                        boolean accepte = sc.nextBoolean();
                        sc.nextLine();

                        modele.Accord a = new modele.Accord(type, accepte);
                        a.setRefEtudiant(refEtudiant);

                        GestionEtudiants.sauvegarderAccord(a);
                        System.out.println("Accord enregistré / modifié.");
                    }


                    case 7 -> {
                        System.out.print("Num étudiant : ");
                        List<modele.Accord> accords =
                                GestionEtudiants.listerAccords(sc.nextLine());

                        for (modele.Accord a : accords) {
                            System.out.println(a.getTypeAccord() +
                                    " : " + (a.isEstAccepte() ? "ACCEPTÉ" : "REFUSÉ"));
                        }
                    }

                    case 0 -> System.out.println(" ");

                    default -> System.out.println("Choix invalide.");
                }

            } while (choix != 0);

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

}