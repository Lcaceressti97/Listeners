package hn.tigo.money.tag.trigger.util;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.Persistence;

public class JPA {

    /**
     * @return The entityManager associated to the Persistence Unit TigoMoney
     */
    public static EntityManager getEntityManager() {
        try {
            EntityManagerFactory emf = Persistence
                    .createEntityManagerFactory(Constants.PERSISTENCE_UNIT);

            EntityManager em = emf.createEntityManager();
            return em;
        } catch (Exception ex) {
            return null;
        }
    }

    /**
     * @param name of the persistence unit who wants to retrieve a EntityManager
     * @return The entityManager associated to the Persistence Unit TigoMoney
     */
    public static EntityManager getEntityManager(final String name) {
        try {
            EntityManagerFactory emf = Persistence
                    .createEntityManagerFactory(name);
            EntityManager em = emf.createEntityManager();
            return em;
        } catch (Exception ex) {
            return null;
        }
    }

    /**
     * @param em the EM to close
     */
    public static void closeEntityManager(final EntityManager em) {
        try {
            if (em != null && em.isOpen()) {
                if (!em.getTransaction().isActive()
                        || em.getTransaction() == null) {
                    em.clear();
                    em.close();
                } else {
                    em.getTransaction().commit();
                    em.close();
                }
            }
        } catch (Exception ex) {

        }
    }
}
