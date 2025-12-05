package com.millicom.rm.ejb.manager.business;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

import javax.ejb.Stateless;
import javax.persistence.EntityManager;
import javax.persistence.NoResultException;
import javax.persistence.PersistenceContext;

import org.apache.commons.lang.math.NumberUtils;

import com.millicom.rm.api.enums.EnumQueryType;
import com.millicom.rm.api.enums.EnumStatus;
import com.millicom.rm.api.exceptions.BaseException;
import com.millicom.rm.api.exceptions.BasePersistenceException;
import com.millicom.rm.api.lang.KeyMessages;
import com.millicom.rm.api.lang.MessagesProperties;
import com.millicom.rm.api.logger.RMLogger;
import com.millicom.rm.api.logger.RMLoggerFactory;
import com.millicom.rm.api.util.EnumSystemParameterName;
import com.millicom.rm.ejb.manager.ManagerPersistence;
import com.millicom.rm.entity.business.LaborType;
import com.millicom.rm.entity.business.LaborTypeTaskTypeCat;
import com.millicom.rm.entity.business.Provider;
import com.millicom.rm.entity.business.TaskTypeCategory;
import com.millicom.rm.entity.security.SystemParameter;
import com.millicom.rm.interfaces.lookup.HandlerLookupEjb;
import com.millicom.rm.interfaces.manager.business.IManagerLaborTypeRemote;
import com.millicom.rm.interfaces.manager.business.IManagerLaborTypeTaskTypeCatRemote;
import com.millicom.rm.interfaces.manager.business.IManagerTaskTypeCategoryRemote;


@Stateless(mappedName = "managerLaborTypeBean")
public class ManagerLaborTypeBean extends ManagerPersistence<LaborType> implements IManagerLaborTypeRemote {
	
	/**
	 * 
	 */
	private static final long serialVersionUID = 304236848255460083L;

	/**
	 * The em attribute
	 */
	@PersistenceContext(unitName = "RESOURCES_MANAGER")
	private EntityManager em;
	
	/**
	 * The logger.
	 */
	private static RMLogger logger = RMLoggerFactory
			.getLogger(ManagerLaborTypeBean.class);
	
	
	public Boolean existName(LaborType laborType){
		Long count = (Long)em.createQuery("SELECT COUNT(laborType) "
				+ "FROM LaborType laborType "
				+ "WHERE laborType.status = :STATUS "
				+ "AND UPPER(laborType.name) = UPPER(:NAME) "
				+ "AND laborType.id <> :ID ")
		.setParameter("NAME", laborType.getName())
		.setParameter("ID", laborType.getId() != null ? laborType.getId() : NumberUtils.LONG_MINUS_ONE)
		.setParameter("STATUS", EnumStatus.ACTIVE)
		.getSingleResult();
		
		return count.compareTo(NumberUtils.LONG_ZERO) > 0;
	}
	
	@Override
	protected EntityManager getEntityManager() {
		return em;
	}

	@Override
	public LaborType update(LaborType entity) throws BasePersistenceException {
		List<Provider> providers = new ArrayList<Provider>();
		List<TaskTypeCategory> taskTypeCategories = new ArrayList<TaskTypeCategory>();
		IManagerLaborTypeTaskTypeCatRemote managerLaborTypeTaskTypeCatBean = HandlerLookupEjb.getLaborTypeTaskTypeCatManager();
		List<LaborTypeTaskTypeCat> laborTypeCategories = managerLaborTypeTaskTypeCatBean.getByLaborType(entity);
		List<LaborTypeTaskTypeCat> laborTypeCategoriesDelete = entity.getLaborTypeTaskTypeCategoriesDelete();
		
		if(entity.getProviders() != null){
			providers.addAll(entity.getProviders());
		}
		
		if(entity.getTaskTypeCategories() != null){
			taskTypeCategories.addAll(entity.getTaskTypeCategories());
		}
		
		if(entity.getLaborTypeTaskTypeCategories() != null){
			for(LaborTypeTaskTypeCat category : laborTypeCategories){
				for(LaborTypeTaskTypeCat newCategory : entity.getLaborTypeTaskTypeCategories()){
					if(category.getExternalRefID().equals(newCategory.getExternalRefID())){
						category.setKey(newCategory.getKey());
						break;
					}
				}
			}
		}
		
		entity = super.update(entity);
		entity.setProviders(providers);
		entity.setTaskTypeCategories(taskTypeCategories);
		entity.setLaborTypeTaskTypeCategories(laborTypeCategories);
		entity.setLaborTypeTaskTypeCategoriesDelete(laborTypeCategoriesDelete);
		
		managerLaborTypeTaskTypeCatBean.update(laborTypeCategories);
		
		return entity;
	}

	@Override
	public LaborType getLaborTypeByName(String name) throws BasePersistenceException {
		StringBuilder query = new StringBuilder();

		query.append("SELECT laborType ");
		query.append("FROM LaborType laborType ");
		query.append("WHERE laborType.name = :NAME ");
		query.append("AND laborType.status = :STATUS ");

		HashMap<String, Object> params = new HashMap<String, Object>();
		params.put("NAME", name);
		params.put("STATUS", EnumStatus.ACTIVE);
		
		try {
			return getElement(EnumQueryType.QUERY_JPQL, query.toString(),
					params);
		} catch (BasePersistenceException ex) {
			logger.error("Error getting the laborType with name " + name, ex);
			throw ex;
		}
	}
	
	/* (non-Javadoc)
	 * @see com.millicom.rm.interfaces.manager.business.IManagerLaborTypeRemote#synchronizeData(
	 * com.millicom.rm.entity.business.LaborType, com.millicom.rm.entity.business.LaborType)
	 */
	@Override
	public void synchronizeData(LaborType newLaborType, LaborType oldLaborType) {
		
		boolean isSameData = true;
		
		if(oldLaborType.getRevision() == null || oldLaborType.getRevision().intValue() != newLaborType.getRevision().intValue()){
			isSameData = false;
		}
		
		if (!newLaborType.getName().equals(oldLaborType.getName())) {
			isSameData = false;
		}
		
		if (!isSameData) {
			try {
				newLaborType.setVersion(oldLaborType.getVersion());
				update(newLaborType);
			} catch (BasePersistenceException e) {
				logger.error(
						"Error updating the TasktypeCategory in the synchronization process", e);
			} catch (Exception e) {
				logger.error(
						"Error updating the TasktypeCategory in the synchronization process", e);
			}
		}
		
		IManagerLaborTypeTaskTypeCatRemote managerLaborTypeTaskTypeCat = HandlerLookupEjb.getLaborTypeTaskTypeCatManager();
		IManagerTaskTypeCategoryRemote managerTaskTypeCategory = HandlerLookupEjb.getTaskTypeCategoryManager();
		
		try {
			for(LaborTypeTaskTypeCat cat : newLaborType.getLaborTypeTaskTypeCategories()){
				
				
				LaborTypeTaskTypeCat catExist = managerLaborTypeTaskTypeCat.getByLaborTypeAndTaskType(newLaborType.getName(), cat.getTaskTypeCategory().getName());
				
				if(catExist == null || catExist.getId() == null){
					TaskTypeCategory ttc = managerTaskTypeCategory.getTaskTypeCategoryByName(cat.getTaskTypeCategory().getName());
					cat.setTaskTypeCategory(ttc);
					cat.setLaborType(oldLaborType);
					managerLaborTypeTaskTypeCat.persist(cat);
				} else {
					catExist.setKey(cat.getKey());
					catExist.setExternalRefID(cat.getExternalRefID());
					managerLaborTypeTaskTypeCat.update(catExist);
				}
			}
		} catch (BasePersistenceException e) {
			logger.error(
					"Error updating the LaborTypeTaskTypeCat in the synchronization process", e);
		} catch (Exception e) {
			logger.error(
					"Error updating the LaborTypeTaskTypeCat in the synchronization process", e);
		}
	}
	
	@Override
	public String nextLaborTypeCode() throws BaseException {
		String code = "";
		
		try {
			SystemParameter countryParameter = HandlerLookupEjb.getSystemParameterManager().getSystemParameter(EnumSystemParameterName.PREFIX_COUNTRY);

			BigDecimal c = null; 
			try{
				c = (BigDecimal) em.createNativeQuery("SELECT COUNT(ID) FROM RM_LABOR_TYPE").getSingleResult();
				c = c.add(BigDecimal.ONE);
			} catch(NoResultException nre){
				logger.error("Error, no result", nre);
				c = BigDecimal.ONE;
			}
			
			Object exist = null;
			do{
				code = countryParameter.getValue().concat(String.format("%03d", c.intValue()));
				
				try{
					exist = em.createNativeQuery("SELECT DISTINCT(CODE) FROM RM_LABOR_TYPE WHERE CODE = ?")
							.setParameter(1, code).getSingleResult();
				} catch(NoResultException nre){
					logger.error("Error, no result", nre);
					exist = null;
				}
						
				c = c.add(BigDecimal.ONE);
			} while(exist != null);
				
			if(code.length() > 5){
				logger.error("Error creando el código del tipo de labor, supera los 5 caracteres. " + " Code = " + code);
				throw new BaseException(MessagesProperties.getProperty(KeyMessages.ERROR_LABOR_TYPE_CODELENGHT));
			}
		} catch (Exception e) {
			logger.error("Error al consultar el id "+e.getMessage(), e);
			code = "ERROR";
		}
	
		return code;
	}

}
