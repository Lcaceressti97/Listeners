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
import com.millicom.rm.entity.business.ClosingReasonType;
import com.millicom.rm.interfaces.manager.business.IManagerClosingReasonTypeRemote;

/**
 * @author stefanini
 *
 */
@Stateless(mappedName="managerClosingReasonTypeBean")
public class ManagerClosingReasonTypeBean extends ManagerPersistence<ClosingReasonType> implements IManagerClosingReasonTypeRemote{

	/**
	 * The serialVersionUID attribute
	 */
	private static final long serialVersionUID = 1L;

	/**
	 * The logger.
	 */
	private static RMLogger logger = RMLoggerFactory
			.getLogger(ManagerClosingReasonTypeBean.class);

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
	
	/**
	 * @param name
	 * @return
	 * @throws BasePersistenceException
	 */
	@Override
	public ClosingReasonType getClosingReasonTypeByName(String name)throws BasePersistenceException {
		StringBuilder query = new StringBuilder();

		query.append("SELECT crt ");
		query.append("FROM ClosingReasonType crt ");
		query.append("WHERE crt.name = :NAME ");
		query.append("AND crt.status = :STATUS ");

		HashMap<String, Object> params = new HashMap<String, Object>();
		params.put("NAME", name);
		params.put("STATUS", EnumStatus.ACTIVE);
		try {
			return getElement(EnumQueryType.QUERY_JPQL, query.toString(),
					params);
		} catch (BasePersistenceException ex) {
			logger.error("Error getting the closingReasonType with name "+name,
					ex);
			throw ex;
		}
	}
}
