package com.gia.dao;

import com.gia.modele.EquipeTechnique;
import com.gia.modele.Specialite;
import java.util.List;

public class DaoEquipe {
    public EquipeTechnique enregistrer(EquipeTechnique e) {
        return OutilJPA.enTransaction(em -> { em.persist(e); return e; });
    }
    public List<EquipeTechnique> listerTous() {
        return OutilJPA.lectureSeule(em ->
                em.createQuery("SELECT e FROM EquipeTechnique e ORDER BY e.id", EquipeTechnique.class).getResultList());
    }
    public EquipeTechnique trouverParId(Long id) {
        return OutilJPA.lectureSeule(em -> em.find(EquipeTechnique.class, id));
    }
    public EquipeTechnique listerParSpecialite(Specialite s) {
        return OutilJPA.lectureSeule(em -> {
            List<EquipeTechnique> r = em.createQuery(
                    "SELECT e FROM EquipeTechnique e WHERE e.specialite = :s", EquipeTechnique.class)
                    .setParameter("s", s).getResultList();
            return r.isEmpty() ? null : r.get(0);
        });
    }
    public long compter() {
        return OutilJPA.lectureSeule(em ->
                em.createQuery("SELECT COUNT(e) FROM EquipeTechnique e", Long.class).getSingleResult());
    }
}
