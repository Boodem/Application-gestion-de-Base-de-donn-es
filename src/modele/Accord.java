package modele;

public class Accord {
    private int id;
    private String refEtudiant; // le numéro de l'étudiant
    private String typeAccord; // le type d'accord (stage, vacataire)
    private boolean estAccepte; // si il accepte de d'être contacter par l'iut

    // constructeur
    public Accord(String typeAccord, boolean estAccepte) {
        this.typeAccord = typeAccord;
        this.estAccepte = estAccepte;
    }

    //getter
    public String getTypeAccord() { return typeAccord; }
    public String getRefEtudiant() {return refEtudiant;}
    public boolean isEstAccepte() { return estAccepte; }

    //setter
    public void setRefEtudiant(String refEtudiant) { this.refEtudiant = refEtudiant; }
}