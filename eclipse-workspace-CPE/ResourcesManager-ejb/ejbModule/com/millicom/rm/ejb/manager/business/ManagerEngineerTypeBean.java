package com.millicom.rm.ejb.manager.business;

import java.util.HashMap;

import javax.ejb.Stateless;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;

import com.millicom.rm.api.enums.EnumQueryType;
import com.millicom.rm.api.enums.EnumStatus;
import com.millicom.rm.api.exceptions.BasePersistenceException;
import com.millicom.rm.api.logger.RMLogger;
import com.millicom.rm.api.logger.RMLoggerFactory;
import com.millicom.rm.ejb.manager.ManagerPersistence;
import com.millicom.rm.entity.business.EngineerType;
import com.millicom.rm.interfaces.manager.business.IManagerEngineerTypeRemote;

/**
 * Session Bean implementation class ManagerEngineerTypeBean
 * @author stefanini
 */
@Stateless(mappedName="managerEngineerTypeBean")
public class ManagerEngineerTypeBean extends ManagerPersistence<EngineerType> implements IManagerEngineerTypeRemote {

	/**
	 * The serialVersionUID attribute
	 */
	private static final long serialVersionUID = 1L;

	/**
	 * The logger.
	 */
	private static RMLogger logger = RMLoggerFactory
			.getLogger(ManagerEngineerTypeBean.class);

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
	 * @see com.millicom.rm.interfaces.manager.business.IManagerEngineerTypeRemote#getTypeByName(java.lang.String)
	 */
	@Override
	public EngineerType getTypeByName(String engineerType) throws BasePersistenceException {
		StringBuilder query = new StringBuilder();

		query.append("SELECT engineerType ");
		query.append("FROM EngineerType engineerType ");
		query.append("WHERE engineerType.name= :TYPE_NAME ");	
		query.append("AND engineerType.status = :STATUS ");		

		HashMap<String, Object> params = new HashMap<String, Object>();
		params.put("TYPE_NAME", engineerType);
		params.put("STATUS", EnumStatus.ACTIVE);

		

		try {
			return getElement(EnumQueryType.QUERY_JPQL, query.toString(),
					params) ;
		} catch (BasePersistenceException ex) {
			logger.error("Error getting the engineerType with name"
					+ engineerType + ")", ex);
			
			throw ex;
		}
	}	

}
