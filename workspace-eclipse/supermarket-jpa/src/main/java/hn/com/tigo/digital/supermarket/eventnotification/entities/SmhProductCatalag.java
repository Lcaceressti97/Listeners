package hn.com.tigo.digital.supermarket.eventnotification.entities;

import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.Query;

import hn.com.tigo.digital.supermarket.connectionfactory.ConnectionFactoryJpa;
import hn.com.tigo.digital.supermarket.connectionfactory.ConnectionJpa;

public class SmhProductCatalag {

	private EntityManager em;

	public void connect(String persistenceUnitName) {
		ConnectionJpa jpa = new ConnectionJpa();
		this.em = jpa.connectJpa(persistenceUnitName);
	}

	public String CommercialServiceDto(String sql, String producName) {

		String comercialName = null;
		Query query = null;
		try {
			
			query = em.createNativeQuery(sql);
			query.setParameter(1, producName);
	
			Object result = query.getSingleResult();
	        comercialName = result.toString();
			

		} catch (Exception ex) {
			throw ex;
		} finally {
			ConnectionFactoryJpa.closeEntityManager(em);
		}
		return comercialName;

	}

}
