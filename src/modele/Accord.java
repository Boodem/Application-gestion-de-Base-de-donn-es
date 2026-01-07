package modele;

public class Accord {
    private int id;
    private String refEtudiant;
    private String typeAccord; // Ex: "PROPOSITION_STAGE"
    private boolean estAccepte;

    public Accord(String typeAccord, boolean estAccepte) {
        this.typeAccord = typeAccord;
        this.estAccepte = estAccepte;
    }

    public String getTypeAccord() { return typeAccord; }

    public String getRefEtudiant() {
        return refEtudiant;
    }

    public boolean isEstAccepte() { return estAccepte; }
    public void setRefEtudiant(String refEtudiant) { this.refEtudiant = refEtudiant; }
}