package com.gia.dao;

import com.gia.modele.Notification;
import com.gia.modele.Role;
import com.gia.modele.Utilisateur;
import jakarta.persistence.TypedQuery;
import java.util.List;

public class DaoNotification {
    public Notification enregistrer(Notification n) {
        return OutilJPA.enTransaction(em -> { em.persist(n); return n; });
    }

    private String conditionPour(Utilisateur u) {
        StringBuilder c = new StringBuilder("(n.destinataireUserId = :uid");
        if (u.getRole() == Role.SUPERVISEUR) c.append(" OR n.destinataireRole = :role");
        if (u.getRole() == Role.EQUIPE && u.getSpecialite() != null) c.append(" OR n.destinataireSpecialite = :spec");
        c.append(")");
        return c.toString();
    }
    private void lierParams(TypedQuery<?> q, Utilisateur u) {
        q.setParameter("uid", u.getId());
        if (u.getRole() == Role.SUPERVISEUR) q.setParameter("role", Role.SUPERVISEUR);
        if (u.getRole() == Role.EQUIPE && u.getSpecialite() != null) q.setParameter("spec", u.getSpecialite());
    }

    public List<Notification> listerPour(Utilisateur u) {
        return OutilJPA.lectureSeule(em -> {
            TypedQuery<Notification> q = em.createQuery(
                    "SELECT n FROM Notification n WHERE " + conditionPour(u) + " ORDER BY n.dateCreation DESC",
                    Notification.class);
            lierParams(q, u);
            return q.getResultList();
        });
    }
    public long compterNonLues(Utilisateur u) {
        return OutilJPA.lectureSeule(em -> {
            TypedQuery<Long> q = em.createQuery(
                    "SELECT COUNT(n) FROM Notification n WHERE " + conditionPour(u) + " AND n.lu = false",
                    Long.class);
            lierParams(q, u);
            return q.getSingleResult();
        });
    }
    public void marquerLues(Utilisateur u) {
        OutilJPA.enTransaction(em -> {
            jakarta.persistence.Query q = em.createQuery(
                    "UPDATE Notification n SET n.lu = true WHERE " + conditionPour(u) + " AND n.lu = false");
            q.setParameter("uid", u.getId());
            if (u.getRole() == Role.SUPERVISEUR) q.setParameter("role", Role.SUPERVISEUR);
            if (u.getRole() == Role.EQUIPE && u.getSpecialite() != null) q.setParameter("spec", u.getSpecialite());
            q.executeUpdate();
            return null;
        });
    }
}
