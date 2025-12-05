package com.millicom.rm.ejb.manager.business;

import java.util.HashMap;
import java.util.List;

import javax.ejb.Stateless;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;

import com.millicom.rm.api.enums.EnumQueryType;
import com.millicom.rm.api.enums.EnumStatus;
import com.millicom.rm.api.exceptions.BasePersistenceException;
import com.millicom.rm.api.logger.RMLogger;
import com.millicom.rm.api.logger.RMLoggerFactory;
import com.millicom.rm.ejb.manager.ManagerPersistence;
import com.millicom.rm.entity.business.LaborType;
import com.millicom.rm.entity.business.LaborTypeTaskTypeCat;
import com.millicom.rm.interfaces.manager.business.IManagerLaborTypeTaskTypeCatRemote;


@Stateless(mappedName = "managerLaborTypeTaskTypeCatBean")
public class ManagerLaborTypeTaskTypeCatBean extends ManagerPersistence<LaborTypeTaskTypeCat> implements IManagerLaborTypeTaskTypeCatRemote {
	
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
			.getLogger(ManagerLaborTypeTaskTypeCatBean.class);
	
	@Override
	protected EntityManager getEntityManager() {
		return em;
	}

	@Override
	public List<LaborTypeTaskTypeCat> getByLaborType(
			LaborType laborType) throws BasePersistenceException {
		
		StringBuilder query = new StringBuilder();

		query.append("SELECT ltc ");
		query.append("FROM LaborTypeTaskTypeCat ltc ");
		query.append("WHERE ltc.laborType.id = :LABOR_TYPE_ID ");
		query.append("AND ltc.status = :STATUS ");

		HashMap<String, Object> params = new HashMap<String, Object>();
		params.put("LABOR_TYPE_ID", laborType.getId());
		params.put("STATUS", EnumStatus.ACTIVE);
		
		try {
			return getList(EnumQueryType.QUERY_JPQL, query.toString(), params);
		} catch (BasePersistenceException ex) {
			logger.error("Error getting the categories with labor type " + laborType, ex);
			throw ex;
		}
	}

	@Override
	public LaborTypeTaskTypeCat getByKey(Long key) throws BasePersistenceException {
		
		StringBuilder query = new StringBuilder();

		query.append("SELECT laborTypeTaskTypeCat ");
		query.append("FROM LaborTypeTaskTypeCat laborTypeTaskTypeCat ");
		query.append("WHERE laborTypeTaskTypeCat.key = :KEY ");
		query.append("AND laborTypeTaskTypeCat.status = :STATUS ");
		

		HashMap<String, Object> params = new HashMap<String, Object>();
		params.put("KEY", key);
		params.put("STATUS", EnumStatus.ACTIVE);		

		try {
			return getElement(EnumQueryType.QUERY_JPQL, query.toString(),
					params) ;
		} catch (BasePersistenceException ex) {
			logger.error("Error getting the laborTypeTaskTypeCat"
					+ key + ")", ex);
			throw ex;
		}
	}
	
	
	public LaborTypeTaskTypeCat getByLaborTypeAndTaskType(String laborTypeName, String taskTypeCat) throws BasePersistenceException {
		
		StringBuilder query = new StringBuilder();

		query.append("SELECT laborTypeTaskTypeCat ");
		query.append("FROM LaborTypeTaskTypeCat laborTypeTaskTypeCat ");
		query.append("WHERE laborTypeTaskTypeCat.laborType.name = :LABOR_TYPE_NAME ");
		query.append(" AND laborTypeTaskTypeCat.taskTypeCategory.name = :TASK_TYPE_CAT_NAME ");
		query.append(" AND laborTypeTaskTypeCat.status = :STATUS ");
		
		return (LaborTypeTaskTypeCat)em.createQuery(query.toString())
				.setParameter("LABOR_TYPE_NAME", laborTypeName)
				.setParameter("TASK_TYPE_CAT_NAME", taskTypeCat)
				.setParameter("STATUS", EnumStatus.ACTIVE)
				.setMaxResults(1)
				.getSingleResult();
		
	}
	

}
