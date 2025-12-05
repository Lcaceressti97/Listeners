package hn.com.tigo.digital.supermarket.eventnotification.entities;


import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.Query;

import hn.com.tigo.digital.supermarket.connectionfactory.ConnectionFactoryJpa;
import hn.com.tigo.digital.supermarket.connectionfactory.ConnectionJpa;
import hn.com.tigo.digital.supermarket.eventnotification.dto.UnannouncedEventDto;
import hn.com.tigo.digital.supermarket.utils.UtilJpa;

public class SmhEvents {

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

	public List<UnannouncedEventDto> selectUnannouncedEvent(String sql, int idServer) throws Exception{
		List<UnannouncedEventDto> listUnannouncedEvent = new ArrayList<>();
		Query query = null;
		try {
			query = em.createNativeQuery(sql);
			query.setParameter(1, idServer);
			@SuppressWarnings("unchecked")
			List<Object[]> results = (List<Object[]>) query.getResultList();
			if(!results.isEmpty()){
				for (Object[] objects : results) {
					UnannouncedEventDto unannouncedEventPending  = new UnannouncedEventDto();	
					unannouncedEventPending.setTrxid(Long.parseLong(objects[0].toString()));
					unannouncedEventPending.setClientId(UtilJpa.isNull(objects[1], "").toString());
					unannouncedEventPending.setEmailList(UtilJpa.isNull(objects[2], "").toString());
					unannouncedEventPending.setPhoneList(UtilJpa.isNull(objects[3], "").toString());
					unannouncedEventPending.setEventNumber(UtilJpa.isNull(objects[4], "").toString());
					unannouncedEventPending.setEventDate((Date) objects[5]);
					unannouncedEventPending.setThread(Integer.parseInt(objects[6].toString()));
					unannouncedEventPending.setRetryNum(Integer.parseInt(objects[7].toString()));
					listUnannouncedEvent.add(unannouncedEventPending);
					
					
					
				}
				
			}
		
		} catch(Exception ex){			
			throw ex;
		}finally {
			ConnectionFactoryJpa.closeEntityManager(em);
		}
		return listUnannouncedEvent;
	}	


}
