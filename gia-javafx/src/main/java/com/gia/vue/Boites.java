package com.gia.vue;

import javafx.scene.control.Alert;
import javafx.scene.control.ButtonType;

public class Boites {
    public static void erreur(String titre, String message) {
        Alert a = new Alert(Alert.AlertType.ERROR);
        a.setTitle(titre); a.setHeaderText(null); a.setContentText(message); a.showAndWait();
    }
    public static void info(String titre, String message) {
        Alert a = new Alert(Alert.AlertType.INFORMATION);
        a.setTitle(titre); a.setHeaderText(null); a.setContentText(message); a.showAndWait();
    }
    public static boolean confirmer(String titre, String message) {
        Alert a = new Alert(Alert.AlertType.CONFIRMATION);
        a.setTitle(titre); a.setHeaderText(null); a.setContentText(message);
        return a.showAndWait().filter(b -> b == ButtonType.OK).isPresent();
    }
}
