package app;

import bd.GestionEtudiants;
import modele.Etudiant;
import javafx.application.Application;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

import java.sql.Date; // Attention : java.sql.Date pour la BD
import java.sql.SQLException;
import java.time.LocalDate;

public class InterfaceApp extends Application {

    private TableView<Etudiant> table = new TableView<>();
    private ObservableList<Etudiant> donneesTable = FXCollections.observableArrayList();

    // TOUS les champs du formulaire
    private TextField txtId = new TextField();
    private TextField txtINE = new TextField();
    private ComboBox<String> cmbCivilite = new ComboBox<>();
    private TextField txtNom = new TextField();
    private TextField txtPrenom = new TextField();
    private DatePicker dateNaissance = new DatePicker();

    private TextField txtDepartement = new TextField();
    private TextField txtDiplome = new TextField();
    private TextField txtAnnee = new TextField();

    private TextField txtEmail = new TextField();
    private TextField txtTel = new TextField();
    private TextArea txtAdresse = new TextArea(); // TextArea pour l'adresse (plus grand)

    public static void main(String[] args) {
        launch(args);
    }

    @Override
    public void start(Stage primaryStage) {
        primaryStage.setTitle("Gestion Complète des Étudiants - IUT Lens");

        // --- 1. CONFIGURATION DU TABLEAU (Affichage de toutes les infos) ---
        ajouterColonne("N° Etud", "numEtudiant", 80);
        ajouterColonne("INE", "numINE", 90);
        ajouterColonne("Civ.", "civilite", 50);
        ajouterColonne("Nom", "nom", 100);
        ajouterColonne("Prénom", "prenom", 100);
        ajouterColonne("Diplôme", "diplomeObtenu", 80);
        ajouterColonne("Année", "anneeObtention", 60);
        ajouterColonne("Dépt", "departement", 80);
        ajouterColonne("Email", "emailPerso", 150);
        ajouterColonne("Tél", "telPerso", 100);
        // L'adresse et la date de naissance sont visibles dans le formulaire

        table.setItems(donneesTable);

        // --- LISTENER : Remplir le formulaire au clic ---
        table.getSelectionModel().selectedItemProperty().addListener((obs, oldSel, newSel) -> {
            if (newSel != null) {
                remplirFormulaire(newSel);
                txtId.setDisable(true); // ID non modifiable en édition
            }
        });

        // --- 2. FORMULAIRE COMPLET (GridPane) ---
        GridPane form = new GridPane();
        form.setHgap(10); form.setVgap(10); form.setPadding(new Insets(15));

        // Configuration des composants
        cmbCivilite.getItems().addAll("M.", "Mme", "Autre");
        txtAdresse.setPrefRowCount(2); // Hauteur de 2 lignes
        txtAdresse.setWrapText(true);

        // Ligne 1 : Identité
        form.add(new Label("Numéro :"), 0, 0); form.add(txtId, 1, 0);
        form.add(new Label("INE :"), 2, 0);    form.add(txtINE, 3, 0);
        form.add(new Label("Civilité :"), 4, 0); form.add(cmbCivilite, 5, 0);

        // Ligne 2 : État Civil
        form.add(new Label("Nom :"), 0, 1);    form.add(txtNom, 1, 1);
        form.add(new Label("Prénom :"), 2, 1); form.add(txtPrenom, 3, 1);
        form.add(new Label("Né(e) le :"), 4, 1); form.add(dateNaissance, 5, 1);

        // Ligne 3 : Cursus
        form.add(new Label("Dépt :"), 0, 2);   form.add(txtDepartement, 1, 2);
        form.add(new Label("Diplôme :"), 2, 2); form.add(txtDiplome, 3, 2);
        form.add(new Label("Année :"), 4, 2);   form.add(txtAnnee, 5, 2);

        // Ligne 4 : Contact
        form.add(new Label("Email :"), 0, 3);   form.add(txtEmail, 1, 3);
        form.add(new Label("Tél :"), 2, 3);     form.add(txtTel, 3, 3);
        form.add(new Label("Adresse :"), 0, 4); form.add(txtAdresse, 1, 4, 3, 1); // Prend 3 colonnes

        // --- 3. BOUTONS ---
        Button btnNouveau = new Button("Nouveau / Vider");
        Button btnAjouter = new Button("Enregistrer (Ajout)");
        Button btnModifier = new Button("Enregistrer (Modif)");
        Button btnSupprimer = new Button("Supprimer");

        // Styles couleurs
        btnAjouter.setStyle("-fx-background-color: #ccffcc;"); // Vert
        btnModifier.setStyle("-fx-background-color: #ccccff;"); // Bleu
        btnSupprimer.setStyle("-fx-background-color: #ffcccc;"); // Rouge

        // Actions
        btnNouveau.setOnAction(e -> { viderFormulaire(); txtId.setDisable(false); table.getSelectionModel().clearSelection(); });

        btnAjouter.setOnAction(e -> {
            try {
                Etudiant etu = lireFormulaire();
                GestionEtudiants.ajouterEtudiant(etu);
                chargerDonnees();
                viderFormulaire();
            } catch (Exception ex) { erreur("Erreur Ajout", ex.getMessage()); }
        });

        btnModifier.setOnAction(e -> {
            try {
                Etudiant etu = lireFormulaire();
                GestionEtudiants.modifierEtudiant(etu);
                chargerDonnees();
                info("Succès", "Informations mises à jour.");
            } catch (Exception ex) { erreur("Erreur Modif", ex.getMessage()); }
        });

        btnSupprimer.setOnAction(e -> {
            Etudiant sel = table.getSelectionModel().getSelectedItem();
            if (sel != null) {
                try {
                    GestionEtudiants.supprimerEtudiant(sel.getNumEtudiant());
                    chargerDonnees();
                    viderFormulaire();
                    txtId.setDisable(false);
                } catch (Exception ex) { erreur("Erreur Suppression", ex.getMessage()); }
            }
        });

        HBox barreBoutons = new HBox(10, btnNouveau, btnAjouter, btnModifier, btnSupprimer);
        barreBoutons.setPadding(new Insets(10));

        // --- SCENE ---
        VBox bas = new VBox(form, barreBoutons);
        BorderPane root = new BorderPane();
        root.setCenter(table);
        root.setBottom(bas);

        Scene scene = new Scene(root, 1000, 700); // Fenêtre plus grande
        primaryStage.setScene(scene);
        primaryStage.show();

        chargerDonnees(); // Chargement initial
    }

    // --- UTILITAIRES ---

    private void ajouterColonne(String titre, String champ, int largeur) {
        TableColumn<Etudiant, String> col = new TableColumn<>(titre);
        col.setCellValueFactory(new PropertyValueFactory<>(champ));
        col.setPrefWidth(largeur);
        table.getColumns().add(col);
    }

    private void chargerDonnees() {
        donneesTable.clear();
        try { donneesTable.addAll(GestionEtudiants.listerTous()); }
        catch (SQLException e) { e.printStackTrace(); }
    }

    private Etudiant lireFormulaire() {
        Etudiant e = new Etudiant();
        e.setNumEtudiant(txtId.getText());
        e.setNumINE(txtINE.getText());
        e.setCivilite(cmbCivilite.getValue());
        e.setNom(txtNom.getText());
        e.setPrenom(txtPrenom.getText());
        // Conversion LocalDate -> java.sql.Date
        if(dateNaissance.getValue() != null) e.setDateNaissance(Date.valueOf(dateNaissance.getValue()));
        e.setDepartement(txtDepartement.getText());
        e.setDiplomeObtenu(txtDiplome.getText());
        try { e.setAnneeObtention(Integer.parseInt(txtAnnee.getText())); } catch(Exception ex) { e.setAnneeObtention(0); }
        e.setEmailPerso(txtEmail.getText());
        e.setTelPerso(txtTel.getText());
        e.setAdressePostale(txtAdresse.getText());
        return e;
    }

    private void remplirFormulaire(Etudiant e) {
        txtId.setText(e.getNumEtudiant());
        txtINE.setText(e.getNumINE());
        cmbCivilite.setValue(e.getCivilite());
        txtNom.setText(e.getNom());
        txtPrenom.setText(e.getPrenom());
        if(e.getDateNaissance() != null) dateNaissance.setValue(e.getDateNaissance().toLocalDate());
        else dateNaissance.setValue(null);
        txtDepartement.setText(e.getDepartement());
        txtDiplome.setText(e.getDiplomeObtenu());
        txtAnnee.setText(String.valueOf(e.getAnneeObtention()));
        txtEmail.setText(e.getEmailPerso());
        txtTel.setText(e.getTelPerso());
        txtAdresse.setText(e.getAdressePostale());
    }

    private void viderFormulaire() {
        txtId.clear(); txtINE.clear(); cmbCivilite.setValue(null);
        txtNom.clear(); txtPrenom.clear(); dateNaissance.setValue(null);
        txtDepartement.clear(); txtDiplome.clear(); txtAnnee.clear();
        txtEmail.clear(); txtTel.clear(); txtAdresse.clear();
    }

    private void erreur(String t, String m) { new Alert(Alert.AlertType.ERROR, m).showAndWait(); }
    private void info(String t, String m) { new Alert(Alert.AlertType.INFORMATION, m).showAndWait(); }
}