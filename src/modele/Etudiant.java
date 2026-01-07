package modele;

import java.sql.Date; // Pour gérer la date de naissance

public class Etudiant {
    // Identifiants et État Civil
    private String numEtudiant;
    private String numINE;
    private String civilite; // "M.", "Mme", "Autre"
    private String nom;
    private String prenom;
    private Date dateNaissance;

    // Cursus
    private String departement; // Ex: "Informatique"
    private String diplomeObtenu; // Ex: "BUT"
    private int anneeObtention;

    // Contact
    private String emailPerso;
    private String telPerso;
    private String adressePostale;

    public Etudiant() {}

    // --- GETTERS ET SETTERS ---
    public String getNumEtudiant() { return numEtudiant; }
    public void setNumEtudiant(String n) { this.numEtudiant = n; }

    public String getNumINE() { return numINE; }
    public void setNumINE(String n) { this.numINE = n; }

    public String getCivilite() { return civilite; }
    public void setCivilite(String c) { this.civilite = c; }

    public String getNom() { return nom; }
    public void setNom(String n) { this.nom = n; }

    public String getPrenom() { return prenom; }
    public void setPrenom(String p) { this.prenom = p; }

    public Date getDateNaissance() { return dateNaissance; }
    public void setDateNaissance(Date d) { this.dateNaissance = d; }

    public String getDepartement() { return departement; }
    public void setDepartement(String d) { this.departement = d; }

    public String getDiplomeObtenu() { return diplomeObtenu; }
    public void setDiplomeObtenu(String d) { this.diplomeObtenu = d; }

    public int getAnneeObtention() { return anneeObtention; }
    public void setAnneeObtention(int a) { this.anneeObtention = a; }

    public String getEmailPerso() { return emailPerso; }
    public void setEmailPerso(String e) { this.emailPerso = e; }

    public String getTelPerso() { return telPerso; }
    public void setTelPerso(String t) { this.telPerso = t; }

    public String getAdressePostale() { return adressePostale; }
    public void setAdressePostale(String a) { this.adressePostale = a; }
}

