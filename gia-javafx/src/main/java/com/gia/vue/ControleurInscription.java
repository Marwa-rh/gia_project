package com.gia.vue;

import com.gia.modele.Role;
import com.gia.modele.Specialite;
import com.gia.service.ServiceAuthentification;
import com.gia.service.ExceptionValidation;
import javafx.fxml.FXML;
import javafx.scene.control.ComboBox;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;

public class ControleurInscription {
    @FXML private TextField nomField;
    @FXML private TextField prenomField;
    @FXML private TextField emailField;
    @FXML private PasswordField passwordField;
    @FXML private PasswordField confirmField;
    @FXML private ComboBox<Role> roleCombo;
    @FXML private ComboBox<Specialite> specialiteCombo;
    private final ServiceAuthentification auth = new ServiceAuthentification();

    @FXML
    private void initialize() {
        roleCombo.getItems().addAll(Role.PERSONNEL, Role.EQUIPE);
        specialiteCombo.getItems().addAll(Specialite.values());
        specialiteCombo.setDisable(true);
        roleCombo.valueProperty().addListener((obs, ancien, nouveau) -> {
            boolean estEquipe = nouveau == Role.EQUIPE;
            specialiteCombo.setDisable(!estEquipe);
            if (!estEquipe) specialiteCombo.setValue(null);
        });
    }

    @FXML
    private void gererInscrire() {
        try {
            auth.inscrire(nomField.getText(), prenomField.getText(), emailField.getText(),
                    passwordField.getText(), confirmField.getText(),
                    roleCombo.getValue(), specialiteCombo.getValue());
            Boites.info("Compte créé", "Votre compte a été créé. Vous pouvez maintenant vous connecter.");
            GestionnaireEcrans.aller("login", "GIA — Connexion");
        } catch (ExceptionValidation e) {
            Boites.erreur("Inscription", e.getMessage());
        } catch (Exception e) {
            Boites.erreur("Erreur technique", "Inscription impossible : " + e.getMessage());
        }
    }

    @FXML
    private void gererRetour() {
        GestionnaireEcrans.aller("login", "GIA — Connexion");
    }
}
