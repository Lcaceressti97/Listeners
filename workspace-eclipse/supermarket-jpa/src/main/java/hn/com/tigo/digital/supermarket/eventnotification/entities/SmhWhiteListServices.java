package hn.com.tigo.digital.supermarket.eventnotification.entities;


import java.util.ArrayList;
import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.Query;

import hn.com.tigo.digital.supermarket.connectionfactory.ConnectionFactoryJpa;
import hn.com.tigo.digital.supermarket.connectionfactory.ConnectionJpa;
import hn.com.tigo.digital.supermarket.eventnotification.dto.WhiteListDto;

public class SmhWhiteListServices {
	
	private EntityManager em;

	/**
	 * Conexion a base de datos
	 * 
	 * @param persistenceUnitName
	 */
	public void connect(String persistenceUnitName) {
		ConnectionJpa jpa = new ConnectionJpa();
		this.em = jpa.connectJpa(persistenceUnitName);
	}
	
	public List<WhiteListDto> selectWhiteList(String sql, String servicename) throws Exception{
		List<WhiteListDto> list = new ArrayList<>();
		Query query = null;
		try {
			query = em.createNativeQuery(sql);
			query.setParameter(1, servicename);
			@SuppressWarnings("unchecked")
			
			List<Object[]> results = (List<Object[]>) query.getResultList();
			if(!results.isEmpty()){
				for (Object[] objects : results) {
					WhiteListDto mapObject = new WhiteListDto();	
					mapObject.setCount((Long) objects[0]);
					list.add(mapObject);
					
				}
				
			}
		
		} catch(Exception ex){			
			throw ex;
		}finally {
			ConnectionFactoryJpa.closeEntityManager(em);
		}
		return list;
	}	
	
	public int selectWhiteListCount(String sql, String servicename) throws Exception{
		

		int count = 0;
		Query query = null;
		try {
			
			query = em.createNativeQuery(sql);
			query.setParameter(1, servicename);
	
			Object result = query.getSingleResult();
	        count = Integer.parseInt(result.toString());
		
		} catch(Exception ex){			
			throw ex;
		}finally {
			ConnectionFactoryJpa.closeEntityManager(em);
		}
		return count;
	}	
	
	

}
