package hn.com.tigo.digital.supermarket.eventnotification.entities;

import java.util.ArrayList;
import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.Query;

import hn.com.tigo.digital.supermarket.connectionfactory.ConnectionFactoryJpa;
import hn.com.tigo.digital.supermarket.connectionfactory.ConnectionJpa;
import hn.com.tigo.digital.supermarket.eventnotification.dto.NatureCommercialDto;
import hn.com.tigo.digital.supermarket.utils.UtilJpa;

public class SmhNattcatalog {
	
	private EntityManager em;

	public void connect(String persistenceUnitName) {
		ConnectionJpa jpa = new ConnectionJpa();
		this.em = jpa.connectJpa(persistenceUnitName);
	}
	
	public String selectNarureCommercial(String sql, String natName) throws Exception{
		String natureComercial = null;
		Query query = null;
		try {
			
			query = em.createNativeQuery(sql);

			query.setParameter(1, natName);
			Object result = query.getSingleResult();
			natureComercial = result.toString();
			
			
		
		} catch(Exception ex){			
			throw ex;
		}finally {
			ConnectionFactoryJpa.closeEntityManager(em);
		}
		return natureComercial;
	}	
}
