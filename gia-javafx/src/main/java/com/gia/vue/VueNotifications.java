package com.gia.vue;

import com.gia.modele.Notification;
import com.gia.modele.Utilisateur;
import com.gia.service.ServiceNotification;
import javafx.scene.control.Alert;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;
import java.time.format.DateTimeFormatter;
import java.util.List;

public class VueNotifications {
    private static final ServiceNotification service = new ServiceNotification();
    private static final DateTimeFormatter F = DateTimeFormatter.ofPattern("dd/MM HH:mm");

    public static void rafraichirBadge(Label badge, Utilisateur u) {
        long n = service.nonLues(u);
        badge.setText(String.valueOf(n));
        badge.setVisible(n > 0);
        badge.setManaged(n > 0);
    }

    public static void ouvrir(Utilisateur u, Label badge) {
        List<Notification> liste = service.pour(u);
        StringBuilder sb = new StringBuilder();
        if (liste.isEmpty()) {
            sb.append("Aucune notification.");
        } else {
            for (Notification n : liste) {
                sb.append(n.isLu() ? "    " : "(nouveau) ")
                  .append("[").append(n.getDateCreation().format(F)).append("]  ")
                  .append(n.getMessage()).append("\n");
            }
        }
        TextArea area = new TextArea(sb.toString());
        area.setEditable(false);
        area.setWrapText(true);
        area.setPrefSize(560, 360);

        Alert a = new Alert(Alert.AlertType.INFORMATION);
        a.setTitle("Notifications");
        a.setHeaderText(null);
        a.getDialogPane().setContent(area);
        a.showAndWait();

        service.marquerLues(u);
        rafraichirBadge(badge, u);
    }
}
