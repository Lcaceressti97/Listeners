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
import com.millicom.rm.entity.business.LaborTypeProvider;
import com.millicom.rm.interfaces.manager.business.IManagerLaborTypeProviderRemote;


@Stateless(mappedName = "managerLaborTypeProviderBean")
public class ManagerLaborTypeProviderBean extends ManagerPersistence<LaborTypeProvider> implements IManagerLaborTypeProviderRemote {
	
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
			.getLogger(ManagerLaborTypeProviderBean.class);
	
	
	@Override
	protected EntityManager getEntityManager() {
		return em;
	}

	@Override
	public List<LaborTypeProvider> getByLaborType(LaborType laborType) throws BasePersistenceException {
		
		StringBuilder query = new StringBuilder();

		query.append("SELECT laborTypeProvider ");
		query.append("FROM LaborTypeProvider laborTypeProvider ");
		query.append("WHERE laborTypeProvider.laborType.id = :LABOR_TYPE_ID ");
		query.append("AND laborTypeProvider.status = :STATUS ");

		HashMap<String, Object> params = new HashMap<String, Object>();
		params.put("LABOR_TYPE_ID", laborType.getId());
		params.put("STATUS", EnumStatus.ACTIVE);
		
		try {
			return getList(EnumQueryType.QUERY_JPQL, query.toString(),
					params);
		} catch (BasePersistenceException ex) {
			logger.error("Error getting the provider with labor type " + laborType, ex);
			throw ex;
		}
	}

}
