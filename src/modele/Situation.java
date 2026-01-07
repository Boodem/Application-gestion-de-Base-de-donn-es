package modele;

import java.sql.Date;

public class Situation {
    private int idSituation;
    private String refEtudiant;
    private String typeActivite; // "Emploi", "Etudes", "Sans activité"
    private String entreprise;
    private String poste;
    private String diplomePrepare; // Ajouté pour respecter le sujet
    private Date dateMaj;

    public Situation() {}

    public Situation(String refEtudiant, String type, String ent, String poste, String diplome) {
        this.refEtudiant = refEtudiant;
        this.typeActivite = type;
        this.entreprise = ent;
        this.poste = poste;
        this.diplomePrepare = diplome;
    }

    // Getters / Setters
    public int getIdSituation() { return idSituation; }
    public void setIdSituation(int id) { this.idSituation = id; }

    public String getRefEtudiant() { return refEtudiant; }
    public void setRefEtudiant(String ref) { this.refEtudiant = ref; }

    public String getTypeActivite() { return typeActivite; }
    public void setTypeActivite(String t) { this.typeActivite = t; }

    public String getEntreprise() { return entreprise; }
    public void setEntreprise(String e) { this.entreprise = e; }

    public String getPoste() { return poste; }
    public void setPoste(String p) { this.poste = p; }

    public String getDiplomePrepare() { return diplomePrepare; }
    public void setDiplomePrepare(String d) { this.diplomePrepare = d; }

    public Date getDateMaj() { return dateMaj; }
    public void setDateMaj(Date d) { this.dateMaj = d; }
}

