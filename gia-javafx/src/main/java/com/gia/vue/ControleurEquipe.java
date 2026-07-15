package com.gia.vue;

import com.gia.modele.*;
import com.gia.service.ServiceChatbot;
import com.gia.service.ServiceIncident;
import com.gia.service.ExceptionValidation;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;

public class ControleurEquipe {
    @FXML private Label userLabel;
    @FXML private Label notifBadge;

    @FXML private TableView<Incident> table;
    @FXML private TableColumn<Incident, Long> colId;
    @FXML private TableColumn<Incident, String> colTitre;
    @FXML private TableColumn<Incident, Specialite> colCategorie;
    @FXML private TableColumn<Incident, Gravite> colGravite;
    @FXML private TableColumn<Incident, String> colLocalisation;
    @FXML private TableColumn<Incident, String> colStatut;
    @FXML private TableColumn<Incident, String> colDeclarant;
    @FXML private TextField solutionField;

    @FXML private TextField titreField;
    @FXML private ComboBox<Specialite> categorieCombo;
    @FXML private ComboBox<Gravite> graviteCombo;
    @FXML private TextField localisationField;
    @FXML private TextArea descriptionArea;

    @FXML private TextField questionField;
    @FXML private TextArea reponseArea;

    private final ServiceIncident incidentService = new ServiceIncident();
    private final ServiceChatbot chatbot = new ServiceChatbot();

    @FXML
    private void initialize() {
        Utilisateur u = Session.getUtilisateur();
        userLabel.setText("Connecté : " + u.nomComplet() + " — Équipe " + u.getSpecialite());
        categorieCombo.setItems(FXCollections.observableArrayList(Specialite.values()));
        graviteCombo.setItems(FXCollections.observableArrayList(Gravite.values()));

        colId.setCellValueFactory(new PropertyValueFactory<>("id"));
        colTitre.setCellValueFactory(new PropertyValueFactory<>("titre"));
        colCategorie.setCellValueFactory(new PropertyValueFactory<>("categorie"));
        colGravite.setCellValueFactory(new PropertyValueFactory<>("gravite"));
        colLocalisation.setCellValueFactory(new PropertyValueFactory<>("localisation"));
        colStatut.setCellValueFactory(d -> new SimpleStringProperty(d.getValue().getStatut().libelle()));
        colDeclarant.setCellValueFactory(d -> new SimpleStringProperty(
                d.getValue().getDeclarant() == null ? "—" : d.getValue().getDeclarant().nomComplet()));
        rafraichir();
    }

    private Incident selection() {
        Incident i = table.getSelectionModel().getSelectedItem();
        if (i == null) throw new ExceptionValidation("Veuillez sélectionner un incident dans le tableau.");
        return i;
    }

    @FXML
    private void gererDemarrer() {
        try { incidentService.demarrer(selection().getId()); rafraichir(); }
        catch (ExceptionValidation e) { Boites.erreur("Intervention", e.getMessage()); }
        catch (Exception e) { Boites.erreur("Erreur technique", e.getMessage()); }
    }

    @FXML
    private void gererProposer() {
        try {
            incidentService.proposerResolution(selection().getId(), solutionField.getText());
            solutionField.clear();
            Boites.info("Résolution", "Résolution proposée. En attente de confirmation du superviseur.");
            rafraichir();
        } catch (ExceptionValidation e) { Boites.erreur("Résolution", e.getMessage()); }
          catch (Exception e) { Boites.erreur("Erreur technique", e.getMessage()); }
    }

    @FXML
    private void gererDeclarer() {
        try {
            incidentService.declarer(titreField.getText(), categorieCombo.getValue(), graviteCombo.getValue(),
                    localisationField.getText(), descriptionArea.getText(), Session.getUtilisateur());
            titreField.clear(); categorieCombo.setValue(null); graviteCombo.setValue(null);
            localisationField.clear(); descriptionArea.clear();
            Boites.info("Déclaration", "Incident déclaré.");
            rafraichir();
        } catch (ExceptionValidation e) { Boites.erreur("Déclaration", e.getMessage()); }
          catch (Exception e) { Boites.erreur("Erreur technique", e.getMessage()); }
    }

    @FXML private void gererNotifications() { VueNotifications.ouvrir(Session.getUtilisateur(), notifBadge); }
    @FXML private void gererActualiser() { rafraichir(); }
    @FXML private void gererChatbot() { reponseArea.setText(chatbot.repondre(questionField.getText())); }
    @FXML private void gererDeconnexion() { Session.deconnecter(); GestionnaireEcrans.aller("login", "GIA — Connexion"); }

    private void rafraichir() {
        table.setItems(FXCollections.observableArrayList(
                incidentService.pourSpecialite(Session.getUtilisateur().getSpecialite())));
        VueNotifications.rafraichirBadge(notifBadge, Session.getUtilisateur());
    }
}
