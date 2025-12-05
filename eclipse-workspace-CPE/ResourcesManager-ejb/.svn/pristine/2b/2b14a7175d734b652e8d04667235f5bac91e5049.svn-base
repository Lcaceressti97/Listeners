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
import com.millicom.rm.entity.business.NodeEventCause;
import com.millicom.rm.interfaces.manager.business.IManagerCauseRemote;

@Stateless(mappedName = "managerCauseBean")
public class ManagerCauseBean extends ManagerPersistence<NodeEventCause> implements IManagerCauseRemote {

	/**
	 * The serialVersionUID attribute
	 */
	private static final long serialVersionUID = 1L;

	/**
	 * The logger.
	 */
	private static RMLogger logger = RMLoggerFactory.getLogger(ManagerCauseBean.class);

	/**
	 * The em attribute
	 */
	@PersistenceContext(unitName = "RESOURCES_MANAGER")
	private EntityManager em;

	
	@Override
	protected EntityManager getEntityManager() {
		return em;
	}

	public ManagerCauseBean() {
		
	}
	
	@Override
	public List<NodeEventCause> getNodeEventCauseList() throws BasePersistenceException {

		StringBuilder query = new StringBuilder();

		query.append("SELECT cause ");
		query.append("FROM NodeEventCause cause ");
		query.append("WHERE cause.status ");
		query.append("= :STATUS ");
		query.append("ORDER BY cause.name ");

		HashMap<String, Object> params = new HashMap<String, Object>();
		params.put("STATUS", EnumStatus.ACTIVE);

		try {

			return getList(EnumQueryType.QUERY_JPQL, query.toString(), params);

		} catch (BasePersistenceException ex) {
			logger.error("Error getting the cause getNodeEventCauseList()()", ex);
			throw ex;
		}
		
	}
	
	
}
