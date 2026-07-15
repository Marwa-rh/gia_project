package com.gia.service;

import com.gia.dao.DaoIncident;
import com.gia.modele.Incident;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.stream.Collectors;

public class ServiceRapport {
    private final DaoIncident incidentDao = new DaoIncident();

    public String genererTexte() {
        List<Incident> tous = incidentDao.listerTous();
        Map<String, Long> parStatut = tous.stream()
                .collect(Collectors.groupingBy(i -> i.getStatut().libelle(), TreeMap::new, Collectors.counting()));
        Map<String, Long> parGravite = tous.stream()
                .collect(Collectors.groupingBy(i -> i.getGravite().toString(), TreeMap::new, Collectors.counting()));
        Map<String, Long> parCategorie = tous.stream()
                .collect(Collectors.groupingBy(i -> i.getCategorie().toString(), TreeMap::new, Collectors.counting()));

        StringBuilder sb = new StringBuilder();
        sb.append("RAPPORT DES INCIDENTS\n=====================\n\n");
        sb.append("Nombre total d'incidents : ").append(tous.size()).append("\n\n");
        sb.append("Par statut :\n");
        parStatut.forEach((k, v) -> sb.append("  - ").append(k).append(" : ").append(v).append("\n"));
        sb.append("\nPar gravité :\n");
        parGravite.forEach((k, v) -> sb.append("  - ").append(k).append(" : ").append(v).append("\n"));
        sb.append("\nPar catégorie :\n");
        parCategorie.forEach((k, v) -> sb.append("  - ").append(k).append(" : ").append(v).append("\n"));
        return sb.toString();
    }
}
