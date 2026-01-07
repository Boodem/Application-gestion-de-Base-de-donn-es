package modele;

public class Situation {
    private int id;
    private String refEtudiant;
    private String typeActivite; // "Emploi", "Etudes", "Sans activité"
    private String entreprise;
    private String poste;

    public Situation(String typeActivite, String entreprise) {
        this.typeActivite = typeActivite;
        this.entreprise = entreprise;
    }

    // Getters / Setters
    public String getTypeActivite() { return typeActivite; }
    public String getEntreprise() { return entreprise; }
    public String getPoste() { return poste; }
    public void setPoste(String poste) { this.poste = poste; }
    public void setRefEtudiant(String refEtudiant) { this.refEtudiant = refEtudiant; }
}