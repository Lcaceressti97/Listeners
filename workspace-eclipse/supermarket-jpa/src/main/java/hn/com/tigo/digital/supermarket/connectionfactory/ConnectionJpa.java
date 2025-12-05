package hn.com.tigo.digital.supermarket.connectionfactory;

import javax.persistence.EntityManager;

public class ConnectionJpa {
	
	public ConnectionJpa() {

	}
	
	public EntityManager connectJpa(String persistenceUnitName){
		EntityManager em = ConnectionFactoryJpa.getEntityManager(persistenceUnitName);
		return em;
	}

}