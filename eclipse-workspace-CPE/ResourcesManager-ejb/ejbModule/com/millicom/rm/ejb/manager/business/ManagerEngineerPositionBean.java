/**
 * 
 */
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
import com.millicom.rm.entity.business.EngineerPosition;
import com.millicom.rm.interfaces.manager.business.IManagerEngineerPositionRemote;

/**
 * @author stefanini
 *
 */
@Stateless(mappedName="managerEngineerPositionBean")
public class ManagerEngineerPositionBean extends
		ManagerPersistence<EngineerPosition> implements
		IManagerEngineerPositionRemote {
	/**
	 * The serialVersionUID attribute
	 */
	private static final long serialVersionUID = 1L;

	/**
	 * The logger.
	 */
	private static RMLogger logger = RMLoggerFactory
			.getLogger(ManagerEngineerPositionBean.class);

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
	 * @see com.millicom.rm.interfaces.manager.business.IManagerEngineerPositionRemote#getPositionByName(java.lang.String)
	 */
	@Override
	public EngineerPosition getPositionByName(String position) throws BasePersistenceException {
		StringBuilder query = new StringBuilder();

		query.append("SELECT position ");
		query.append("FROM EngineerPosition position ");
		query.append("WHERE position.name= :POSITION_NAME");	
		query.append(" AND position.status = :STATUS ");		

		HashMap<String, Object> params = new HashMap<String, Object>();
		params.put("POSITION_NAME", position);
		params.put("STATUS", EnumStatus.ACTIVE);

		

		try {
			return getElement(EnumQueryType.QUERY_JPQL, query.toString(),
					params) ;
		} catch (BasePersistenceException ex) {
			logger.error("Error getting the position with name"
					+ position + ")", ex);
			
			throw ex;
		}
	}
}
