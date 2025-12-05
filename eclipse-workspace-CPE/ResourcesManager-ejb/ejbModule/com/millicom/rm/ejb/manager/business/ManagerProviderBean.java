/**
 * 
 */
package com.millicom.rm.ejb.manager.business;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.ejb.Stateless;
import javax.ejb.TransactionAttribute;
import javax.ejb.TransactionAttributeType;
import javax.persistence.EntityManager;
import javax.persistence.NoResultException;
import javax.persistence.NonUniqueResultException;
import javax.persistence.PersistenceContext;
import javax.persistence.Query;

import com.millicom.rm.api.enums.EnumQueryType;
import com.millicom.rm.api.enums.EnumStatus;
import com.millicom.rm.api.exceptions.BasePersistenceException;
import com.millicom.rm.api.exceptions.EntityWithRelationshipException;
import com.millicom.rm.api.logger.RMLogger;
import com.millicom.rm.api.logger.RMLoggerFactory;
import com.millicom.rm.api.web.DataQueryPage;
import com.millicom.rm.api.web.DataSortField;
import com.millicom.rm.ejb.manager.ManagerPersistence;
import com.millicom.rm.entity.business.LaborType;
import com.millicom.rm.entity.business.Provider;
import com.millicom.rm.entity.business.SupervisorProvider;
import com.millicom.rm.interfaces.lookup.HandlerLookupEjb;
import com.millicom.rm.interfaces.manager.business.IManagerProviderRemote;
import com.millicom.rm.interfaces.manager.business.IManagerSupervisorProviderRemote;

/**
 * @author stefanini
 * 
 */
@Stateless(mappedName = "managerProviderBean")
public class ManagerProviderBean extends ManagerPersistence<Provider> implements
		IManagerProviderRemote {
	/**
	 * The serialVersionUID attribute
	 */
	private static final long serialVersionUID = 1L;

	/**
	 * The logger.
	 */
	private static RMLogger logger = RMLoggerFactory
			.getLogger(ManagerProviderBean.class);

	/**
	 * The em attribute
	 */
	@PersistenceContext(unitName = "RESOURCES_MANAGER")
	private EntityManager em;

	/*
	 * (non-Javadoc)
	 * 
	 * @see
	 * com.millicom.rm.api.persistence.ManagerPersistence#getEntityManager()
	 */
	@Override
	protected EntityManager getEntityManager() {
		return em;
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see com.millicom.rm.interfaces.business.managers.IManagerProviderRemote#
	 * existProviderItem(com.millicom.rm.entity.business.Provider,
	 * java.lang.String, java.lang.Object)
	 */
	@Override
	public Boolean existProviderItem(Provider provider, String item,
			Serializable itemValue) throws BasePersistenceException {

		StringBuilder query = new StringBuilder();

		query.append("SELECT provider ");
		query.append("FROM Provider provider ");
		query.append("WHERE provider.");
		query.append(item);
		query.append("= :PROVIDER_ITEM ");
		query.append("AND provider.status = :STATUS ");

		if (provider.getId() != null) {
			query.append("AND provider.id <> :PROVIDER_ID ");
		}

		HashMap<String, Object> params = new HashMap<String, Object>();
		params.put("PROVIDER_ITEM", itemValue);
		params.put("STATUS", EnumStatus.ACTIVE);

		if (provider.getId() != null) {
			params.put("PROVIDER_ID", provider.getId());
		}

		try {
			return getElement(EnumQueryType.QUERY_JPQL, query.toString(),
					params) != null;
		} catch (BasePersistenceException ex) {
			logger.error("Error getting the provider existProviderItem("
					+ provider + ")", ex);
			throw ex;
		}
	}
	
	
	
	/* (non-Javadoc)
	 * @see com.millicom.rm.interfaces.manager.business.IManagerProviderRemote#existProviderEmail(com.millicom.rm.entity.business.Provider, java.io.Serializable)
	 */
	public Boolean existProviderEmail(Provider provider, Serializable email) throws BasePersistenceException {

		StringBuilder query = new StringBuilder();

		query.append("SELECT provider ");
		query.append("FROM Provider provider ");
		query.append("WHERE provider.email ");
		query.append("LIKE");
		query.append(" :EMAIL1 ");
		query.append("AND provider.status = :STATUS ");

		if (provider.getId() != null) {
			query.append("AND provider.id <> :PROVIDER_ID ");
		}

		HashMap<String, Object> params = new HashMap<String, Object>();
		params.put("EMAIL1", email);
		params.put("STATUS", EnumStatus.ACTIVE);

		if (provider.getId() != null) {
			params.put("PROVIDER_ID", provider.getId());
		}

		try {
			return getElement(EnumQueryType.QUERY_JPQL, query.toString(), params) != null;
		} catch (BasePersistenceException ex) {
			logger.error("Error getting the provider existProviderItem(" + provider + ")", ex);
			throw ex;
		}
	}

	/*
	 * (non-Javadoc)
	 * @see com.millicom.rm.interfaces.manager.business.IManagerProviderRemote#getProviderByName(java.lang.String)
	 */
	@Override
	public Provider getProviderByName(String providerName) throws BasePersistenceException {
		StringBuilder query = new StringBuilder();

		query.append("SELECT provider ");
		query.append("FROM Provider provider ");
		query.append("WHERE provider.name= :PROVIDER_NAME");	
		query.append(" AND provider.status = :STATUS ");		

		HashMap<String, Object> params = new HashMap<String, Object>();
		params.put("PROVIDER_NAME", providerName);
		params.put("STATUS", EnumStatus.ACTIVE);

		

		try {
			return getElement(EnumQueryType.QUERY_JPQL, query.toString(),
					params) ;
		} catch (BasePersistenceException ex) {
			logger.error("Error getting the provider with name"
					+ providerName + ")", ex);
			throw ex;
		}
	}
	
	/* (non-Javadoc)
	 * @see com.millicom.rm.interfaces.manager.business.IManagerProviderRemote#getProvidersByLaborType(com.millicom.rm.entity.business.LaborType)
	 */
	@Override
	public List<Provider> getProvidersByLaborType(LaborType laborType)
			throws BasePersistenceException {
		
		if(laborType == null){
			return new ArrayList<Provider>();
		}
		
		StringBuilder query = new StringBuilder();
		query.append("SELECT ltp.provider ");
		query.append("FROM  LaborTypeProvider ltp ");
		query.append("WHERE ltp.status = :STATUS ");
		query.append("AND ltp.laborType.id = :LABOR_TYPE_ID ");
		
		Map<String, Object> params = new HashMap<String, Object>();
		params.put("STATUS", EnumStatus.ACTIVE);
		params.put("LABOR_TYPE_ID", laborType.getId());

		try {
			return getList(EnumQueryType.QUERY_JPQL, query.toString(), params);
		} catch (BasePersistenceException e) {
			logger.error("Error getting the skills by taskType " + laborType.getName(), e);
			throw e;
		}
	}
	
	/*
	 * (non-Javadoc)
	 * 
	 * @see
	 * com.millicom.rm.ejb.manager.ManagerPersistence#getDataPage(java.util.Map,
	 * java.util.List, java.util.List, java.lang.Integer, java.lang.Integer)
	 */
	@Override
	public DataQueryPage<Provider> getDataPage(Map<String, Object> queryParams, List<String> restrictions,
			List<DataSortField> sortFields, Integer firstResult, Integer pageSize,Boolean fullRecords) {		
		sortFields = new ArrayList<DataSortField>();
		DataSortField dsf = new DataSortField();
		dsf.setName("name");
		dsf.setSortAsc(Boolean.TRUE);
		sortFields.add(dsf);
		DataQueryPage<Provider> registers = super.loadDataPage(queryParams, restrictions, sortFields, firstResult, pageSize,fullRecords); 
		
		
		return registers;
	}
	
	public Provider getProviderByUserName(String userName){
		try {
			return (Provider) em.createQuery("SELECT u.provider FROM User u WHERE u.username = :USER_NAME ").setParameter("USER_NAME", userName).getSingleResult();
		} catch (Exception e) {
			logger.warn("Error getting the provider by username " + userName, e);
			return null;
		}
	}
	
	public List<Provider> getProvidersNoWerehouseMaterial(){
		return (List<Provider>)em.createQuery("SELECT p FROM Provider p WHERE p.status = :STATUS AND p.id NOT IN (SELECT pr.id FROM Provider pr WHERE pr.supervisor = :SUPERVISOR ) ")
				.setParameter("STATUS", EnumStatus.ACTIVE)
				.setParameter("SUPERVISOR", Boolean.TRUE)
				.getResultList();
	}

	
	/* (non-Javadoc)
	 * @see com.millicom.rm.interfaces.manager.business.IManagerProviderRemote#getWarehouseMaterialSupervisor()
	 */
	public Provider getWarehouseMaterialSupervisor() throws BasePersistenceException {
		Provider provider = null;
		
		try {
			provider = (Provider) em
					.createQuery(
							"SELECT p FROM Provider p WHERE p.status = :STATUS AND p.supervisor = :SUPERVISOR")
					.setParameter("STATUS", EnumStatus.ACTIVE).setParameter("SUPERVISOR", Boolean.TRUE)
					.getSingleResult();
		} catch (NoResultException e) {
			logger.error("Error getting the warehouse supervisor its provider", e);
			throw new BasePersistenceException(e.getMessage(), e);
		}
		
		return provider;
	}

	/* (non-Javadoc)
	 * @see com.millicom.rm.interfaces.manager.business.IManagerProviderRemote#getSupervisor()
	 */
	@Override
	public Provider getSupervisor() throws BasePersistenceException {
		String query = " SELECT p FROM Provider p "
				+ " WHERE p.supervisor = :SUPERVISOR AND p.status = :STATUS "
				+ " AND p.id NOT IN ( "
				+ "  SELECT sp.supervisor.id FROM SupervisorProvider sp "
				+ "  WHERE sp.supervisor = p AND sp.status = :STATUS "
				+ " ) ";
		
		Map<String, Object> params = new HashMap<String, Object>();
		params.put("STATUS", EnumStatus.ACTIVE);
		params.put("SUPERVISOR", Boolean.TRUE);
		
		return getElement(EnumQueryType.QUERY_JPQL, query.toString(), params);
	}

	/* (non-Javadoc)
	 * @see com.millicom.rm.interfaces.manager.business.IManagerProviderRemote#getSupervisor(com.millicom.rm.entity.business.Provider)
	 */
	@Override
	public Provider getSupervisor(Provider provider) throws BasePersistenceException {
		String query = "SELECT sp.supervisor FROM SupervisorProvider sp WHERE sp.provider = :PROVIDER AND sp.status = :STATUS";
		
		Map<String, Object> params = new HashMap<String, Object>();
		params.put("STATUS", EnumStatus.ACTIVE);
		params.put("PROVIDER", provider);
		
		return getElement(EnumQueryType.QUERY_JPQL, query.toString(), params);
	}
	
	/* (non-Javadoc)
	 * @see com.millicom.rm.ejb.manager.ManagerPersistence#persist(com.millicom.rm.api.entity.EntityBase)
	 */
	@Override
	@TransactionAttribute(TransactionAttributeType.REQUIRED)
	public Provider persist(Provider entity) throws BasePersistenceException {
		IManagerSupervisorProviderRemote supervisorProviderBean = HandlerLookupEjb.getSupervisorProviderManager();
		List<SupervisorProvider> supervisorProviderList = new ArrayList<SupervisorProvider>();
		
		entity = super.persist(entity);
		
		if(entity.getProviders() != null)
			for(Provider provider : entity.getProviders())
				supervisorProviderList.add(new SupervisorProvider(entity, provider));
		
		supervisorProviderBean.persist(supervisorProviderList);
		
		return entity;
	}
	
	/* (non-Javadoc)
	 * @see com.millicom.rm.ejb.manager.ManagerPersistence#update(com.millicom.rm.api.entity.EntityBase)
	 */
	@Override
	public Provider update(Provider entity) throws BasePersistenceException {
		String query = "SELECT sp.provider FROM SupervisorProvider sp WHERE sp.supervisor = :SUPERVISOR AND sp.status = :STATUS";
		Map<String, Object> params = new HashMap<String, Object>();
		params.put("SUPERVISOR", entity);
		params.put("STATUS", EnumStatus.ACTIVE);
		
		List<Provider> providerList = getList(EnumQueryType.QUERY_JPQL, query, params);
		List<Provider> entityProvidersList = new ArrayList<Provider>(entity.getProviders());
		
		StringBuilder queryUpdate = new StringBuilder();
		Map<Integer, Object> nativeParams = new HashMap<Integer, Object>();
		Integer countParam = 0;
		nativeParams.put(++countParam, "INACTIVE"); // ?1 = "INACTIVE"
		nativeParams.put(++countParam, "ACTIVE"); // ?2 = "ACTIVE"
		nativeParams.put(++countParam, entity.getId()); // ?3 = "ACTIVE"
		
		// Add the new elements
		entityProvidersList.removeAll(providerList);
		for(Provider newProvider : entityProvidersList){
			// set new inserts to query
			queryUpdate.append(" INSERT INTO rm_relation_sup_pro rsp (rsp.id, rsp.supervisor_id, rsp.provider_id, rsp.status) ");
			queryUpdate.append(" VALUES(SEQ_RELATION_SUP_PRO.NEXTVAL ");
			queryUpdate.append(", ?3 ");
			queryUpdate.append(", ?" + ++countParam);
			nativeParams.put(countParam, newProvider.getId());
			queryUpdate.append(", ?2); ");
		}
		
		// Remove the elements that is not in the list
		providerList.removeAll(entity.getProviders());
		for(Provider newProvider : providerList){
			// set updates inactives to query
			queryUpdate.append(" UPDATE rm_relation_sup_pro rsp SET rsp.status = ?1 ");
			queryUpdate.append(" WHERE ");
			queryUpdate.append(" rsp.supervisor_id = ?3");
			queryUpdate.append(" AND ");
			queryUpdate.append(" rsp.provider_id = ?" + ++countParam);
			nativeParams.put(countParam, newProvider.getId());
			queryUpdate.append(" AND ");
			queryUpdate.append(" rsp.status = ?2; ");
		}
		
		//  validate query, add BEGIN and END
		if(queryUpdate.length() > 0){
			Query q = em.createNativeQuery(" BEGIN " + queryUpdate.toString() + " END; ");
			
			for(int i = 1; i <= countParam; i++)
				q.setParameter(i, nativeParams.get(i));
			
			q.executeUpdate();
		}
		
		return super.update(entity);
	}
	
	@Override
	public Provider markAsDisabled(Provider entity) throws BasePersistenceException,
			EntityWithRelationshipException {
		if(entity != null && entity.getSupervisor()){
			StringBuilder queryDisableSupPro = new StringBuilder()
			.append(" UPDATE RM_RELATION_SUP_PRO rsp SET rsp.STATUS = ?1 ")
			.append(" WHERE rsp.SUPERVISOR_ID = ?2 AND rsp.STATUS = ?3 ");
			
			em.createNativeQuery(queryDisableSupPro.toString())
			.setParameter(1, "INACTIVE")
			.setParameter(2, entity.getId())
			.setParameter(3, "ACTIVE")
			.executeUpdate();
		}
		
		return super.markAsDisabled(entity);
	}
	
	@Override
	public String getProviderName(Long providerId) {
		String result = null;
		
		try{
			Object o = em.createNativeQuery("SELECT name FROM rm_provider WHERE id = ?1")
						.setParameter(1, providerId)
						.setMaxResults(1).getSingleResult();
			result = String.valueOf(o);
		} catch (NoResultException nrex) {
			logger.warn("No se encuentra el proveedor con id=" + providerId, nrex);
		} catch (NonUniqueResultException nurex) {
			logger.warn("It found more than one record with the criteria provided in ManagerProvider.getProviderName", nurex);
		}
		
		return result;
	}
	
	/* (non-Javadoc)
	 * @see com.millicom.rm.interfaces.manager.business.IManagerSupervisorProviderRemote#getProviders(com.millicom.rm.entity.business.Provider)
	 */
	@Override
	public List<Provider> getProvidersBySupervisor(Provider supervisor) throws BasePersistenceException {
		String query = "SELECT sp.provider FROM SupervisorProvider sp "
				+ " WHERE sp.supervisor = :SUPERVISOR AND sp.status = :STATUS"
				+ " ORDER BY sp.provider.name ";
		
		Map<String, Object> params = new HashMap<String, Object>();
		params.put("SUPERVISOR", supervisor);
		params.put("STATUS", EnumStatus.ACTIVE);
		
		
		return getList(EnumQueryType.QUERY_JPQL, query, params);
	}
}
