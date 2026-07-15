package com.gia.dao;

import com.gia.modele.Incident;
import com.gia.modele.Specialite;
import java.util.List;

public class DaoIncident {
    public Incident enregistrer(Incident i) {
        return OutilJPA.enTransaction(em -> { em.persist(i); return i; });
    }
    public Incident modifier(Incident i) {
        return OutilJPA.enTransaction(em -> em.merge(i));
    }
    public Incident trouverParId(Long id) {
        return OutilJPA.lectureSeule(em -> em.find(Incident.class, id));
    }
    public List<Incident> listerTous() {
        return OutilJPA.lectureSeule(em ->
                em.createQuery("SELECT i FROM Incident i ORDER BY i.id DESC", Incident.class).getResultList());
    }
    public List<Incident> listerParDeclarant(Long userId) {
        return OutilJPA.lectureSeule(em ->
                em.createQuery("SELECT i FROM Incident i WHERE i.declarant.id = :u ORDER BY i.id DESC", Incident.class)
                        .setParameter("u", userId).getResultList());
    }
    public List<Incident> listerParSpecialite(Specialite s) {
        return OutilJPA.lectureSeule(em ->
                em.createQuery("SELECT i FROM Incident i WHERE i.categorie = :s ORDER BY i.id DESC", Incident.class)
                        .setParameter("s", s).getResultList());
    }
    public List<Incident> chercher(String terme) {
        String like = "%" + terme.toLowerCase() + "%";
        return OutilJPA.lectureSeule(em ->
                em.createQuery(
                        "SELECT i FROM Incident i WHERE LOWER(i.titre) LIKE :t " +
                        "OR LOWER(i.localisation) LIKE :t OR LOWER(i.description) LIKE :t ORDER BY i.id DESC",
                        Incident.class)
                        .setParameter("t", like).getResultList());
    }
}
