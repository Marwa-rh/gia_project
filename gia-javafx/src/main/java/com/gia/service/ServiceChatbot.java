package com.gia.service;

import com.gia.dao.DaoIncident;
import com.gia.modele.Incident;
import com.gia.modele.Statut;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class ServiceChatbot {
    private final DaoIncident incidentDao = new DaoIncident();
    private final Map<List<String>, String> faq = new LinkedHashMap<>();

    public ServiceChatbot() {
        faq.put(List.of("piste", "atterrissage", "decollage"),
                "Un incident sur la piste est souvent critique : choisissez la catégorie « Piste ». L'équipe Piste sera notifiée après affectation.");
        faq.put(List.of("bagage", "valise", "tapis"),
                "Pour un problème de bagages, choisissez la catégorie « Bagages ». L'équipe Bagages prendra le relais.");
        faq.put(List.of("surete", "securite", "controle"),
                "Pour un incident de sûreté, choisissez la catégorie « Sûreté ». Précisez bien la localisation.");
        faq.put(List.of("declarer", "signaler", "creer", "nouveau", "ajouter", "titre"),
                "Pour déclarer : saisissez un titre, choisissez la catégorie et la gravité, indiquez la localisation et une description, puis cliquez « Déclarer ».");
        faq.put(List.of("affecter", "affectation", "assigner"),
                "L'affectation est faite par le superviseur : l'équipe correspondant à la catégorie est pré-sélectionnée, il confirme.");
        faq.put(List.of("resolu", "resoudre", "solution", "reparer"),
                "L'équipe propose une résolution (statut « Résolu à confirmer »), puis le superviseur confirme la clôture.");
        faq.put(List.of("statut", "avancement", "etat", "suivi", "progression"),
                "Le cycle est : Signalé, Affecté, En cours, Résolu (à confirmer), Clôturé. Le personnel suit l'avancement en toutes lettres dans son tableau.");
        faq.put(List.of("notification", "alerte", "message"),
                "Les notifications apparaissent en haut de l'écran. Cliquez « Notifications » pour les consulter ; le compteur se remet à zéro.");
        faq.put(List.of("role", "compte", "inscription", "superviseur"),
                "Vous pouvez créer un compte Personnel ou Équipe. Le superviseur est un compte unique fourni par l'administration.");
        faq.put(List.of("bonjour", "salut", "aide", "help"),
                "Bonjour. Je peux vous renseigner sur la déclaration, l'affectation, les statuts et les notifications. Posez votre question.");
    }

    public String repondre(String question) {
        if (question == null || question.isBlank())
            return "Posez une question, par exemple : « comment déclarer un incident ? »";
        String q = enleverAccents(question.toLowerCase());

        for (Map.Entry<List<String>, String> regle : faq.entrySet()) {
            for (String motCle : regle.getKey()) {
                if (q.contains(enleverAccents(motCle))) return regle.getValue();
            }
        }
        for (Incident i : incidentDao.listerTous()) {
            if (i.getStatut() == Statut.CLOTURE && i.getCategorie() != null
                    && q.contains(enleverAccents(i.getCategorie().toString().toLowerCase()))
                    && i.getSolution() != null) {
                return "Un incident « " + i.getCategorie() + " » a déjà été résolu. Solution appliquée : " + i.getSolution();
            }
        }
        return "Je n'ai pas de réponse précise. Reformulez, ou consultez l'onglet correspondant à votre besoin.";
    }

    private String enleverAccents(String s) {
        return java.text.Normalizer.normalize(s, java.text.Normalizer.Form.NFD)
                .replaceAll("\\p{InCombiningDiacriticalMarks}+", "");
    }
}
