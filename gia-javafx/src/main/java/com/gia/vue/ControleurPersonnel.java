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
import java.time.format.DateTimeFormatter;

public class ControleurPersonnel {
    @FXML private Label userLabel;
    @FXML private Label notifBadge;

    @FXML private TextField titreField;
    @FXML private ComboBox<Specialite> categorieCombo;
    @FXML private ComboBox<Gravite> graviteCombo;
    @FXML private TextField localisationField;
    @FXML private TextArea descriptionArea;

    @FXML private TableView<Incident> table;
    @FXML private TableColumn<Incident, Long> colId;
    @FXML private TableColumn<Incident, String> colTitre;
    @FXML private TableColumn<Incident, Specialite> colCategorie;
    @FXML private TableColumn<Incident, Gravite> colGravite;
    @FXML private TableColumn<Incident, String> colStatut;
    @FXML private TableColumn<Incident, String> colAvancement;
    @FXML private TableColumn<Incident, String> colDate;

    @FXML private TextField questionField;
    @FXML private TextArea reponseArea;

    private final ServiceIncident incidentService = new ServiceIncident();
    private final ServiceChatbot chatbot = new ServiceChatbot();
    private final DateTimeFormatter F = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");

    @FXML
    private void initialize() {
        Utilisateur u = Session.getUtilisateur();
        userLabel.setText("Connecté : " + u.nomComplet() + " (" + u.getRole() + ")");
        categorieCombo.setItems(FXCollections.observableArrayList(Specialite.values()));
        graviteCombo.setItems(FXCollections.observableArrayList(Gravite.values()));

        colId.setCellValueFactory(new PropertyValueFactory<>("id"));
        colTitre.setCellValueFactory(new PropertyValueFactory<>("titre"));
        colCategorie.setCellValueFactory(new PropertyValueFactory<>("categorie"));
        colGravite.setCellValueFactory(new PropertyValueFactory<>("gravite"));
        colStatut.setCellValueFactory(d -> new SimpleStringProperty(d.getValue().getStatut().libelle()));
        colAvancement.setCellValueFactory(d -> new SimpleStringProperty(d.getValue().getStatut().avancement()));
        colDate.setCellValueFactory(d -> new SimpleStringProperty(
                d.getValue().getDateDeclaration() == null ? "" : d.getValue().getDateDeclaration().format(F)));
        rafraichir();
    }

    @FXML
    private void gererDeclarer() {
        try {
            incidentService.declarer(titreField.getText(), categorieCombo.getValue(), graviteCombo.getValue(),
                    localisationField.getText(), descriptionArea.getText(), Session.getUtilisateur());
            titreField.clear(); categorieCombo.setValue(null); graviteCombo.setValue(null);
            localisationField.clear(); descriptionArea.clear();
            Boites.info("Déclaration", "Votre incident a été déclaré.");
            rafraichir();
        } catch (ExceptionValidation e) {
            Boites.erreur("Déclaration", e.getMessage());
        } catch (Exception e) {
            Boites.erreur("Erreur technique", e.getMessage());
        }
    }

    @FXML private void gererNotifications() { VueNotifications.ouvrir(Session.getUtilisateur(), notifBadge); }
    @FXML private void gererActualiser() { rafraichir(); }
    @FXML private void gererChatbot() { reponseArea.setText(chatbot.repondre(questionField.getText())); }
    @FXML private void gererDeconnexion() { Session.deconnecter(); GestionnaireEcrans.aller("login", "GIA — Connexion"); }

    private void rafraichir() {
        table.setItems(FXCollections.observableArrayList(
                incidentService.mesDeclarations(Session.getUtilisateur().getId())));
        VueNotifications.rafraichirBadge(notifBadge, Session.getUtilisateur());
    }
}
