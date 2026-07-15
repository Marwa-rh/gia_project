package com.gia.dao;

import jakarta.persistence.*;
import java.util.function.Function;

public class OutilJPA {
    private static final EntityManagerFactory emf =
            Persistence.createEntityManagerFactory("giaPU");

    public static <T> T enTransaction(Function<EntityManager, T> action) {
        EntityManager em = emf.createEntityManager();
        EntityTransaction tx = em.getTransaction();
        try {
            tx.begin();
            T r = action.apply(em);
            tx.commit();
            return r;
        } catch (RuntimeException e) {
            if (tx.isActive()) tx.rollback();
            throw e;
        } finally {
            em.close();
        }
    }

    public static <T> T lectureSeule(Function<EntityManager, T> action) {
        EntityManager em = emf.createEntityManager();
        try { return action.apply(em); }
        finally { em.close(); }
    }

    public static void close() { if (emf.isOpen()) emf.close(); }
}
