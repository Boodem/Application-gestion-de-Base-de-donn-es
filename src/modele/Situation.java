package modele;

import java.sql.Date;

public class Situation {
    private int idSituation; //la situation de l'élève
    private String refEtudiant; // le numéro étudiant
    private String typeActivite; // le type d'activité de l'activité (emploi, sans activité, etc)
    private String entreprise; // le nom de l'entreprise où l'ancien étudiant travaille
    private String poste; // le nom du poste occupé par l'ancien élève
    private String diplomePrepare; // le diplôme qui a été préparé par l'étudiant
    private Date dateMaj; // la date de la dernière modification

    public Situation() {}

    /*
    Le constructeur
    params : les différents attributs de classe
     */
    public Situation(String refEtudiant, String type, String ent, String poste, String diplome) {
        this.refEtudiant = refEtudiant;
        this.typeActivite = type;
        this.entreprise = ent;
        this.poste = poste;
        this.diplomePrepare = diplome;
    }

    // getter
    public int getIdSituation() { return idSituation; }
    public String getRefEtudiant() { return refEtudiant; }
    public String getTypeActivite() { return typeActivite; }
    public String getEntreprise() { return entreprise; }
    public String getPoste() { return poste; }
    public String getDiplomePrepare() { return diplomePrepare; }
    public Date getDateMaj() { return dateMaj; }

    // setter
    public void setIdSituation(int id) { this.idSituation = id; }
    public void setRefEtudiant(String ref) { this.refEtudiant = ref; }
    public void setTypeActivite(String t) { this.typeActivite = t; }
    public void setEntreprise(String e) { this.entreprise = e; }
    public void setPoste(String p) { this.poste = p; }
    public void setDiplomePrepare(String d) { this.diplomePrepare = d; }
    public void setDateMaj(Date d) { this.dateMaj = d; }
}

