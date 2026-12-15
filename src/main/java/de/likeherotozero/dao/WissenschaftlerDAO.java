package de.likeherotozero.dao;

import java.util.List;

import de.likeherotozero.entity.Wissenschaftler;
import de.likeherotozero.util.JpaUtil;
import de.likeherotozero.util.PasswortHasher;
import jakarta.annotation.PostConstruct;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityTransaction;

@ApplicationScoped
public class WissenschaftlerDAO {

    /** Legt beim ersten Zugriff das Demo-Konto an, falls es noch fehlt. */
    @PostConstruct
    void demoKontoAnlegen() {
        if (findByBenutzername("sam") == null) {
            Wissenschaftler sam = new Wissenschaftler();
            sam.setBenutzername("sam");
            sam.setName("Dr. Sam Porter Bridges");
            sam.setPasswortHash(PasswortHasher.hash("Porter2026"));
            speichern(sam);
        }
    }

    /** Sucht ein Konto über den Benutzernamen, oder null, falls es keins gibt. */
    public Wissenschaftler findByBenutzername(String benutzername) {
        EntityManager em = JpaUtil.createEntityManager();
        try {
            List<Wissenschaftler> treffer = em.createQuery(
                    "SELECT w FROM Wissenschaftler w WHERE w.benutzername = :name",
                    Wissenschaftler.class)
                .setParameter("name", benutzername)
                .getResultList();
            return treffer.isEmpty() ? null : treffer.get(0);
        } finally {
            em.close();
        }
    }

    private void speichern(Wissenschaftler w) {
        EntityManager em = JpaUtil.createEntityManager();
        EntityTransaction tx = em.getTransaction();
        try {
            tx.begin();
            em.persist(w);
            tx.commit();
        } catch (RuntimeException e) {
            if (tx.isActive()) {
                tx.rollback();
            }
            throw e;
        } finally {
            em.close();
        }
    }
}