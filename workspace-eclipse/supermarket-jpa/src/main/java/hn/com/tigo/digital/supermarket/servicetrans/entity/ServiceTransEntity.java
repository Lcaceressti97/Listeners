package hn.com.tigo.digital.supermarket.servicetrans.entity;

import java.util.ArrayList;
import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.Query;

import hn.com.tigo.digital.supermarket.connectionfactory.ConnectionFactoryJpa;
import hn.com.tigo.digital.supermarket.connectionfactory.ConnectionJpa;
import hn.com.tigo.digital.supermarket.postsaleevents.dto.PostsaleEventsDto;
import hn.com.tigo.digital.supermarket.servicetrans.dto.ServiceTansSuspendDto;
import hn.com.tigo.digital.supermarket.servicetrans.dto.ServiceTransDto;
import hn.com.tigo.digital.supermarket.utils.UtilJpa;

public class ServiceTransEntity {
	
	
	private EntityManager em;

	public void connect(String persistenceUnitName) {
		ConnectionJpa jpa = new ConnectionJpa();
		this.em = jpa.connectJpa(persistenceUnitName);
	}

	public String selectSkus(String sql)  {
		String rows = "";
		Query query = null;
		try {
			query = em.createNativeQuery(sql);
			Object result = query.getSingleResult();
			rows = UtilJpa.isNull(result, "").toString();
			 
		} catch (Exception ex) {
			throw ex;
		} finally {
			ConnectionFactoryJpa.closeEntityManager(em);
		}
		
		return rows;
	} 
	
	public List<ServiceTansSuspendDto> selectServiceSuspend(String sql)  {
		
		
		List<ServiceTansSuspendDto> list = new ArrayList<>();
		Query query = null;
		try {
			
			query = em.createNativeQuery(sql);
			@SuppressWarnings("unchecked")

			List<Object[]> results = (List<Object[]>) query.getResultList();
			if (!results.isEmpty()) {
				for (Object[] objects : results) {
					
					ServiceTansSuspendDto mapObject = new ServiceTansSuspendDto();
					
					mapObject.setOfferId(Long.parseLong(objects[0].toString()));
					mapObject.setSubscriber(UtilJpa.isNull(objects[1], "").toString());
					mapObject.setOfferName(UtilJpa.isNull(objects[2], "").toString());
					mapObject.setSku(UtilJpa.isNull(objects[3], "").toString());
					mapObject.setRegistrationDate(UtilJpa.isNull(objects[4], "").toString());
		
					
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
	
	
	
	
	public int updateServiceTrans(String sql) {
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
	
	public int insertTrasaction(String sql) {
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
	

	public List<ServiceTransDto> selectProductPostSale(String sql) throws Exception {
		List<ServiceTransDto> list = new ArrayList<>();
		Query query = null;
		try {
			
			query = em.createNativeQuery(sql);
			@SuppressWarnings("unchecked")

			List<Object[]> results = (List<Object[]>) query.getResultList();
			if (!results.isEmpty()) {
				for (Object[] objects : results) {
					
					ServiceTransDto mapObject = new ServiceTransDto();
					
					mapObject.setOfferId(Long.parseLong(objects[0].toString()));
					mapObject.setRegistrationDate(UtilJpa.isNull(objects[1], "").toString());
					mapObject.setSku(UtilJpa.isNull(objects[2], "").toString());
					mapObject.setName(UtilJpa.isNull(objects[3], "").toString());
					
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
	
}
