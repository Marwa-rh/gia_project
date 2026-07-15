package com.gia.service;

import com.gia.dao.DaoNotification;
import com.gia.modele.*;
import java.time.LocalDateTime;
import java.util.List;

public class ServiceNotification {
    private final DaoNotification dao = new DaoNotification();

    private void creer(String message, Long userId, Role role, Specialite spec) {
        Notification n = new Notification();
        n.setMessage(message);
        n.setDateCreation(LocalDateTime.now());
        n.setLu(false);
        n.setDestinataireUserId(userId);
        n.setDestinataireRole(role);
        n.setDestinataireSpecialite(spec);
        dao.enregistrer(n);
    }
    public void notifierUtilisateur(Long userId, String message) { creer(message, userId, null, null); }
    public void notifierRole(Role role, String message) { creer(message, null, role, null); }
    public void notifierSpecialite(Specialite spec, String message) { creer(message, null, null, spec); }

    public List<Notification> pour(Utilisateur u) { return dao.listerPour(u); }
    public long nonLues(Utilisateur u) { return dao.compterNonLues(u); }
    public void marquerLues(Utilisateur u) { dao.marquerLues(u); }
}
