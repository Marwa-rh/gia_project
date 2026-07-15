package com.gia;

import com.gia.dao.OutilJPA;
import com.gia.vue.DonneesInitiales;
import com.gia.vue.GestionnaireEcrans;
import javafx.application.Application;
import javafx.stage.Stage;

public class App extends Application {
    @Override public void start(Stage stage) {
        DonneesInitiales.initialiser();
        GestionnaireEcrans.setStage(stage);
        GestionnaireEcrans.aller("login", "GIA — Connexion");
    }
    @Override public void stop() { OutilJPA.close(); }
    public static void main(String[] args) { launch(args); }
}
