package modele;

import java.sql.Date; // Pour gérer la date de naissance

public class Etudiant {
    private String numEtudiant; // le numéro de l'étudiant
    private String numINE; // le numéro INE de l'étudiant
    private String civilite; // "M.", "Mme", "Autre"
    private String nom; // le nom de l'étudiant
    private String prenom; // le prénom de l'étudiant
    private Date dateNaissance; // la date de naissance de l'étudiant
    private String departement; // le domaine d'étude(Informatique, etc)
    private String diplomeObtenu; // le nom du diplôme obtenue
    private int anneeObtention; // l'année d'obtention du diplôme
    private String emailPerso; // l'email de l'étudiant
    private String telPerso; // le numéro de téléphone de l'étudiant
    private String adressePostale; // l'adresse de l'étudiant

    public Etudiant() {}

    // getter
    public String getNumEtudiant() { return numEtudiant; }
    public String getNumINE() { return numINE; }
    public String getCivilite() { return civilite; }
    public String getNom() { return nom; }
    public String getPrenom() { return prenom; }
    public Date getDateNaissance() { return dateNaissance; }
    public String getDepartement() { return departement; }
    public String getDiplomeObtenu() { return diplomeObtenu; }
    public int getAnneeObtention() { return anneeObtention; }
    public String getEmailPerso() { return emailPerso; }
    public String getTelPerso() { return telPerso; }
    public String getAdressePostale() { return adressePostale; }

    //setter
    public void setNumEtudiant(String n) { this.numEtudiant = n; }
    public void setNumINE(String n) { this.numINE = n; }
    public void setCivilite(String c) { this.civilite = c; }
    public void setNom(String n) { this.nom = n; }
    public void setPrenom(String p) { this.prenom = p; }
    public void setDateNaissance(Date d) { this.dateNaissance = d; }
    public void setDepartement(String d) { this.departement = d; }
    public void setDiplomeObtenu(String d) { this.diplomeObtenu = d; }
    public void setAnneeObtention(int a) { this.anneeObtention = a; }
    public void setEmailPerso(String e) { this.emailPerso = e; }
    public void setTelPerso(String t) { this.telPerso = t; }
    public void setAdressePostale(String a) { this.adressePostale = a; }
}

