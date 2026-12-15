package de.likeherotozero.dao;

import java.util.List;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import de.likeherotozero.entity.Wissenschaftler;
import jakarta.persistence.EntityTransaction;

import de.likeherotozero.entity.Emission;
import de.likeherotozero.entity.Land;
import de.likeherotozero.util.JpaUtil;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.persistence.EntityManager;

@ApplicationScoped
public class EmissionDAO {

    /** Alle Länder, alphabetisch sortiert (für die Auswahlliste). */
    public List<Land> findAlleLaender() {
        EntityManager em = JpaUtil.createEntityManager();
        try {
            return em.createQuery("SELECT l FROM Land l ORDER BY l.name", Land.class)
                     .getResultList();
        } finally {
            em.close();
        }
    }

    /** Der Wert mit dem jüngsten Jahr für ein Land, oder null, falls keine Daten vorliegen. */
    public Emission findAktuellsteEmission(String laendercode) {
        EntityManager em = JpaUtil.createEntityManager();
        try {
            List<Emission> treffer = em.createQuery(
                    "SELECT e FROM Emission e WHERE e.land.laendercode = :code ORDER BY e.jahr DESC",
                    Emission.class)
                .setParameter("code", laendercode)
                .setMaxResults(1)
                .getResultList();
            return treffer.isEmpty() ? null : treffer.get(0);
        } finally {
            em.close();
        }
    }
    /** Alle Werte eines Landes, das jüngste Jahr zuerst (für die Tabelle in der Datenpflege). */
    public List<Emission> findByLand(String laendercode) {
        EntityManager em = JpaUtil.createEntityManager();
        try {
            return em.createQuery(
                    "SELECT e FROM Emission e WHERE e.land.laendercode = :code ORDER BY e.jahr DESC",
                    Emission.class)
                .setParameter("code", laendercode)
                .getResultList();
        } finally {
            em.close();
        }
    }

    /**
     * Ergänzt einen neuen Wert oder korrigiert einen vorhandenen (gleiches Land und Jahr).
     * Gibt true zurück, wenn ein vorhandener Wert korrigiert wurde.
     */
    public boolean speichern(String laendercode, int jahr, BigDecimal wert, Wissenschaftler bearbeiter) {
        EntityManager em = JpaUtil.createEntityManager();
        EntityTransaction tx = em.getTransaction();
        try {
            tx.begin();
            List<Emission> vorhanden = em.createQuery(
                    "SELECT e FROM Emission e WHERE e.land.laendercode = :code AND e.jahr = :jahr",
                    Emission.class)
                .setParameter("code", laendercode)
                .setParameter("jahr", jahr)
                .getResultList();

            boolean korrektur = !vorhanden.isEmpty();
            Emission e;
            if (korrektur) {
                e = vorhanden.get(0);
            } else {
                e = new Emission();
                e.setLand(em.find(Land.class, laendercode));
                e.setJahr(jahr);
            }
            e.setWertMt(wert);
            e.setGeaendertVon(em.find(Wissenschaftler.class, bearbeiter.getId()));
            e.setGeaendertAm(LocalDateTime.now());

            if (!korrektur) {
                em.persist(e);
            }
            tx.commit();
            return korrektur;
        } catch (RuntimeException ex) {
            if (tx.isActive()) {
                tx.rollback();
            }
            throw ex;
        } finally {
            em.close();
        }
    }
}