package com.gia.vue;

import com.gia.modele.Utilisateur;
import com.gia.service.ServiceAuthentification;
import com.gia.service.ExceptionValidation;
import javafx.fxml.FXML;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;

public class ControleurConnexion {
    @FXML private TextField emailField;
    @FXML private PasswordField passwordField;
    private final ServiceAuthentification auth = new ServiceAuthentification();

    @FXML
    private void gererConnexion() {
        try {
            Utilisateur u = auth.connexion(emailField.getText(), passwordField.getText());
            Session.setUtilisateur(u);
            GestionnaireEcrans.allerVersTableauDeBord();
        } catch (ExceptionValidation e) {
            Boites.erreur("Connexion", e.getMessage());
        } catch (Exception e) {
            Boites.erreur("Erreur technique", "Connexion impossible : " + e.getMessage());
        }
    }

    @FXML
    private void gererInscription() {
        GestionnaireEcrans.aller("register", "GIA — Créer un compte");
    }
}
