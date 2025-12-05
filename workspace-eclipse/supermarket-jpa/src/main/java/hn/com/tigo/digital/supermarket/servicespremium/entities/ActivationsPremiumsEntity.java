package hn.com.tigo.digital.supermarket.servicespremium.entities;

import java.util.ArrayList;
import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.Query;

import hn.com.tigo.digital.supermarket.connectionfactory.ConnectionFactoryJpa;
import hn.com.tigo.digital.supermarket.connectionfactory.ConnectionJpa;
import hn.com.tigo.digital.supermarket.servicespremium.dto.ActivationsPremiumsDto;
import hn.com.tigo.digital.supermarket.utils.UtilJpa;

public class ActivationsPremiumsEntity {

	
	private EntityManager em;

	public void connect(String persistenceUnitName) {
		ConnectionJpa jpa = new ConnectionJpa();
		this.em = jpa.connectJpa(persistenceUnitName);
	}
	
	
	
	public List<ActivationsPremiumsDto> selectActivations(String sql)  {
		
		
		List<ActivationsPremiumsDto> list = new ArrayList<>();
		Query query = null;
		try {
			
			query = em.createNativeQuery(sql);
			@SuppressWarnings("unchecked")

			List<Object[]> results = (List<Object[]>) query.getResultList();
			if (!results.isEmpty()) {
				for (Object[] objects : results) {
					
					ActivationsPremiumsDto mapObject = new ActivationsPremiumsDto();
					
					mapObject.setId(UtilJpa.isNull(objects[0], "").toString());
					mapObject.setCliente(UtilJpa.isNull(objects[1], "").toString());
					mapObject.setServicio(UtilJpa.isNull(objects[2], "").toString());
					mapObject.setPromotion(UtilJpa.isNull(objects[3], "").toString());
					mapObject.setHilo(Integer.parseInt(objects[4].toString()));
					mapObject.setEstado(UtilJpa.isNull(objects[5], "").toString());
					mapObject.setOfferId(Long.parseLong(objects[6].toString()));
					mapObject.setName(UtilJpa.isNull(objects[7], "").toString());
					mapObject.setSku(UtilJpa.isNull(objects[8], "").toString());
					
					list.add(mapObject);

				}

			}
			 
		} catch (Exception ex) {
			throw ex;
		} finally {
			ConnectionFactoryJpa.closeEntityManager(em);
		}
		
		return list;
	} 
	
	public int updateServicesActivos(String sql) {
		int rows = 0;
		Query query = null;
		try {
			query = em.createNativeQuery(sql);
			if (!em.getTransaction().isActive())
				em.getTransaction().begin();
			rows = query.executeUpdate();
			em.getTransaction().commit();

		} catch (Exception ex) {
			throw ex;
		} finally {
			ConnectionFactoryJpa.closeEntityManager(em);
		}

		return rows;
	}
}
