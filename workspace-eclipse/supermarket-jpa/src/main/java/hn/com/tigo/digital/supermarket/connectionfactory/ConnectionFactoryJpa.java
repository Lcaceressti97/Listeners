package hn.com.tigo.digital.supermarket.connectionfactory;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.Persistence;

public class ConnectionFactoryJpa {

	public ConnectionFactoryJpa() {

	}

	public static EntityManager getEntityManager(String persistenceUnitName) {

		EntityManagerFactory emf = Persistence.createEntityManagerFactory(persistenceUnitName);
		return emf.createEntityManager();
	}

	public static void closeEntityManager(EntityManager em) {
		if (em != null && em.isOpen()) {
			em.close();
		}
	}
}