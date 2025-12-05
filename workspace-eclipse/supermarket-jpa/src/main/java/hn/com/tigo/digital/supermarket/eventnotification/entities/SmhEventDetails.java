package hn.com.tigo.digital.supermarket.eventnotification.entities;

import java.util.ArrayList;

import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.Query;

import hn.com.tigo.digital.supermarket.connectionfactory.ConnectionFactoryJpa;
import hn.com.tigo.digital.supermarket.connectionfactory.ConnectionJpa;
import hn.com.tigo.digital.supermarket.eventnotification.dto.NatureOfServiceDto;
import hn.com.tigo.digital.supermarket.eventnotification.dto.PurchasedServicesDto;
import hn.com.tigo.digital.supermarket.eventnotification.dto.TransactionTypeDto;
import hn.com.tigo.digital.supermarket.utils.UtilJpa;

public class SmhEventDetails {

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

	public List<TransactionTypeDto> selectTransactionType(String sql, Long trxid) throws Exception {
		List<TransactionTypeDto> list = new ArrayList<>();
		Query query = null;
		try {
			query = em.createNativeQuery(sql);
			query.setParameter(1, trxid);
			@SuppressWarnings("unchecked")

			List<Object[]> results = (List<Object[]>) query.getResultList();
			if (!results.isEmpty()) {
				for (Object[] objects : results) {
					TransactionTypeDto mapObject = new TransactionTypeDto();
					mapObject.setTemplateId(UtilJpa.isNull(objects[0], "").toString());
					mapObject.setFieldName(UtilJpa.isNull(objects[1], "").toString());
					mapObject.setFieldValue(UtilJpa.isNull(objects[2], "").toString());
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

	public List<NatureOfServiceDto> selectNatureOfService(String sql, Long trxid) {

		List<NatureOfServiceDto> list = new ArrayList<>();
		Query query = null;
		try {
			query = em.createNativeQuery(sql);
			query.setParameter(1, trxid);
			@SuppressWarnings("unchecked")

			List<Object[]> results = (List<Object[]>) query.getResultList();
			if (!results.isEmpty()) {
				for (Object[] objects : results) {
					NatureOfServiceDto mapObject = new NatureOfServiceDto();
					mapObject.setFieldValue(UtilJpa.isNull(objects[0], "").toString());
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

	public List<PurchasedServicesDto> selectPurchasedServices(String sql, Long trxid) throws Exception {
		List<PurchasedServicesDto> list = new ArrayList<>();
		Query query = null;
		try {
			query = em.createNativeQuery(sql);
			query.setParameter(1, trxid);
			@SuppressWarnings("unchecked")

			List<Object[]> results = (List<Object[]>) query.getResultList();
			if (!results.isEmpty()) {
				for (Object[] objects : results) {
					PurchasedServicesDto mapObject = new PurchasedServicesDto();
					mapObject.setFieldValue(UtilJpa.isNull(objects[0], "").toString());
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
	
	public String selectNaturalServiceName(String sql,Long trxid) throws Exception{
		
		String name;
		Query query = null;
		try {
			
			query = em.createNativeQuery(sql);
			query.setParameter(1, trxid);
			@SuppressWarnings("unchecked")
			Object result = query.getSingleResult();
			name = result.toString();
		
		} catch(Exception ex){			
			throw ex;
		}finally {
			ConnectionFactoryJpa.closeEntityManager(em);
		}
		return name;
	}	
	
	
	

}
