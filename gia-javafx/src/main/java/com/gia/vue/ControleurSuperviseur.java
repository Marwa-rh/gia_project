package com.gia.vue;

import com.gia.modele.*;
import com.gia.service.*;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.control.TableView;   // <-- À AJOUTER
import javafx.scene.control.Label;       // <-- À AJOUTER

public class ControleurSuperviseur {
    @FXML
    private Label userLabel;
    @FXML
    private Label notifBadge;

    @FXML
    private TextField rechercheField;
    @FXML
    private TableView<Incident> table;
    @FXML
    private TableColumn<Incident, Long> colId;
    @FXML
    private TableColumn<Incident, String> colTitre;
    @FXML
    private TableColumn<Incident, Specialite> colCategorie;
    @FXML
    private TableColumn<Incident, Gravite> colGravite;
    @FXML
    private TableColumn<Incident, String> colLocalisation;
    @FXML
    private TableColumn<Incident, String> colStatut;
    @FXML
    private TableColumn<Incident, String> colEquipe;
    @FXML
    private TableColumn<Incident, String> colDeclarant;
    @FXML
    private ComboBox<EquipeTechnique> equipeCombo;

    @FXML
    private TextField titreField;
    @FXML
    private ComboBox<Specialite> categorieCombo;
    @FXML
    private ComboBox<Gravite> graviteCombo;
    @FXML
    private TextField localisationField;
    @FXML
    private TextArea descriptionArea;

    @FXML
    private TextArea rapportArea;
    @FXML
    private TextField questionField;
    @FXML
    private TextArea reponseArea;

    private final ServiceIncident incidentService = new ServiceIncident();
    private final ServiceEquipe equipeService = new ServiceEquipe();
    private final ServiceRapport rapportService = new ServiceRapport();
    private final ServiceChatbot chatbot = new ServiceChatbot();

    @FXML
    private void initialize() {
        Utilisateur u = Session.getUtilisateur();
        userLabel.setText("Connecté : " + u.nomComplet() + " (" + u.getRole() + ")");
        equipeCombo.setItems(FXCollections.observableArrayList(equipeService.listerEquipes()));
        categorieCombo.setItems(FXCollections.observableArrayList(Specialite.values()));
        graviteCombo.setItems(FXCollections.observableArrayList(Gravite.values()));

        colId.setCellValueFactory(new PropertyValueFactory<>("id"));
        colTitre.setCellValueFactory(new PropertyValueFactory<>("titre"));
        colCategorie.setCellValueFactory(new PropertyValueFactory<>("categorie"));
        colGravite.setCellValueFactory(new PropertyValueFactory<>("gravite"));
        colLocalisation.setCellValueFactory(new PropertyValueFactory<>("localisation"));
        colStatut.setCellValueFactory(d -> new SimpleStringProperty(d.getValue().getStatut().libelle()));
        colEquipe.setCellValueFactory(d -> new SimpleStringProperty(
                d.getValue().getEquipe() == null ? "—" : d.getValue().getEquipe().getNom()));
        colDeclarant.setCellValueFactory(d -> new SimpleStringProperty(
                d.getValue().getDeclarant() == null ? "—" : d.getValue().getDeclarant().nomComplet()));

        table.getSelectionModel().selectedItemProperty().addListener((obs, ancien, inc) -> {
            if (inc != null)
                equipeCombo.setValue(equipeService.equipePour(inc.getCategorie()));
        });
        rafraichir();
    }

    private Incident selection() {
        Incident i = table.getSelectionModel().getSelectedItem();
        if (i == null)
            throw new ExceptionValidation("Veuillez sélectionner un incident dans le tableau.");
        return i;
    }

    @FXML
    private void gererRecherche() {
        table.setItems(FXCollections.observableArrayList(incidentService.rechercher(rechercheField.getText())));
    }

    @FXML
    private void gererAffecter() {
        try {
            Incident i = selection();
            EquipeTechnique eq = equipeCombo.getValue();
            if (eq == null || eq.getId() == null || eq.getId() == 0) {
                throw new ExceptionValidation(
                        "Affectation refusée : Aucune équipe technique n'est sélectionnée ou disponible.");
            }
            incidentService.affecter(i.getId(), eq.getId());
            Boites.info("Affectation", "Incident affecté à « " + eq.getNom() + " ».");
            rafraichir();

        } catch (ExceptionValidation e) {
            Boites.erreur("Affectation", e.getMessage());
        } catch (Exception e) {
            Boites.erreur("Erreur technique", e.getMessage());
        }
    }

    @FXML
    private void gererCloturer() {
        try {
            Incident i = selection();
            if (!Boites.confirmer("Clôture", "Confirmer la clôture de l'incident #" + i.getId() + " ?"))
                return;
            incidentService.confirmerCloture(i.getId());
            Boites.info("Clôture", "Incident clôturé.");
            rafraichir();
        } catch (ExceptionValidation e) {
            Boites.erreur("Clôture", e.getMessage());
        } catch (Exception e) {
            Boites.erreur("Erreur technique", e.getMessage());
        }
    }

    @FXML
    private void gererDeclarer() {
        try {
            incidentService.declarer(titreField.getText(), categorieCombo.getValue(), graviteCombo.getValue(),
                    localisationField.getText(), descriptionArea.getText(), Session.getUtilisateur());
            titreField.clear();
            categorieCombo.setValue(null);
            graviteCombo.setValue(null);
            localisationField.clear();
            descriptionArea.clear();
            Boites.info("Déclaration", "Incident déclaré.");
            rafraichir();
        } catch (ExceptionValidation e) {
            Boites.erreur("Déclaration", e.getMessage());
        } catch (Exception e) {
            Boites.erreur("Erreur technique", e.getMessage());
        }
    }

    @FXML
    private void gererRapport() {
        rapportArea.setText(rapportService.genererTexte());
    }

    @FXML
    private void gererNotifications() {
        VueNotifications.ouvrir(Session.getUtilisateur(), notifBadge);
    }

    @FXML
    private void gererActualiser() {
        rafraichir();
    }

    @FXML
    private void gererChatbot() {
        reponseArea.setText(chatbot.repondre(questionField.getText()));
    }

    @FXML
    private void gererDeconnexion() {
        Session.deconnecter();
        GestionnaireEcrans.aller("login", "GIA — Connexion");
    }

    private void rafraichir() {
        table.setItems(FXCollections.observableArrayList(incidentService.rechercher(rechercheField.getText())));
        VueNotifications.rafraichirBadge(notifBadge, Session.getUtilisateur());
    }
}
