package com.gia.vue;

import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class GestionnaireEcrans {
    private static Stage stage;
    public static void setStage(Stage s) { stage = s; }

    public static void aller(String fxml, String titre) {
        try {
            Parent root = FXMLLoader.load(GestionnaireEcrans.class.getResource("/fxml/" + fxml + ".fxml"));
            Scene scene = new Scene(root, 1040, 660);
            scene.getStylesheets().add(GestionnaireEcrans.class.getResource("/css/style.css").toExternalForm());
            stage.setScene(scene);
            stage.setTitle(titre);
            stage.show();
        } catch (Exception e) {
            e.printStackTrace();
            Boites.erreur("Navigation", "Impossible d'ouvrir l'écran « " + fxml + " » : " + e.getMessage());
        }
    }

    public static void allerVersTableauDeBord() {
        switch (Session.getUtilisateur().getRole()) {
            case PERSONNEL -> aller("personnel", "GIA — Espace Personnel");
            case EQUIPE -> aller("equipe", "GIA — Espace Équipe");
            case SUPERVISEUR -> aller("superviseur", "GIA — Espace Superviseur");
        }
    }
}
