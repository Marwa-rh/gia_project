package com.gia.dao;

import com.gia.modele.Utilisateur;
import java.util.List;

public class DaoUtilisateur {
    public Utilisateur enregistrer(Utilisateur u) {
        return OutilJPA.enTransaction(em -> { em.persist(u); return u; });
    }
    public Utilisateur trouverParEmail(String email) {
        return OutilJPA.lectureSeule(em -> {
            List<Utilisateur> r = em.createQuery(
                    "SELECT u FROM Utilisateur u WHERE u.email = :e", Utilisateur.class)
                    .setParameter("e", email).getResultList();
            return r.isEmpty() ? null : r.get(0);
        });
    }
    public boolean existeParEmail(String email) {
        return OutilJPA.lectureSeule(em -> {
            Long n = em.createQuery(
                    "SELECT COUNT(u) FROM Utilisateur u WHERE u.email = :e", Long.class)
                    .setParameter("e", email).getSingleResult();
            return n > 0;
        });
    }
    public long compter() {
        return OutilJPA.lectureSeule(em ->
                em.createQuery("SELECT COUNT(u) FROM Utilisateur u", Long.class).getSingleResult());
    }
}
