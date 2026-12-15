package de.likeherotozero.dao;

import java.util.List;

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
}