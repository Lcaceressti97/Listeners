package hn.com.tigo.digital.supermarket.eventnotification.entities;

import javax.persistence.EntityManager;
import javax.persistence.Query;

import hn.com.tigo.digital.supermarket.connectionfactory.ConnectionFactoryJpa;
import hn.com.tigo.digital.supermarket.connectionfactory.ConnectionJpa;

public class SmhParameters {
	
	private EntityManager em;
	
	
	public void connect(String persistenceUnitName) {
		ConnectionJpa jpa = new ConnectionJpa();
		this.em = jpa.connectJpa(persistenceUnitName);
	}
	
	
	public String selectMessageValid(String sql) throws Exception{
		

		String messages;
		Query query = null;
		try {
			
			query = em.createNativeQuery(sql);
			Object result = query.getSingleResult();
			messages = result.toString();
		
		} catch(Exception ex){			
			throw ex;
		}finally {
			ConnectionFactoryJpa.closeEntityManager(em);
		}
		return messages;
	}	
	

}
