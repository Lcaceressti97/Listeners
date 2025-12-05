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
import com.millicom.rm.entity.business.Assignment;
import com.millicom.rm.entity.business.Task;
import com.millicom.rm.interfaces.manager.business.IManagerAssignmentRemote;

/**
 * @author stefanini
 * 
 */

@Stateless(mappedName = "managerAssignmentBean")
public class ManagerAssignmentBean extends ManagerPersistence<Assignment>
		implements IManagerAssignmentRemote {

	/**
	 * The serialVersionUID attribute
	 */
	private static final long serialVersionUID = 1L;

	/**
	 * The em attribute
	 */
	@PersistenceContext(unitName = "RESOURCES_MANAGER")
	private EntityManager em;
	
	/**
	 * The logger.
	 */
	private static RMLogger logger = RMLoggerFactory.getLogger(ManagerAssignmentBean.class);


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
	 * @see com.millicom.rm.interfaces.manager.business.IManagerAssignmentRemote#getAssignmentByTask(com.millicom.rm.entity.business.Task)
	 */
	@Override
	public Assignment getAssignmentByTask(Task taskTarget) throws BasePersistenceException {
		StringBuilder query = new StringBuilder();

		query.append("SELECT assignment ");
		query.append("FROM Assignment assignment ");
		query.append("WHERE assignment.task.id ");
		query.append("= :TASK_ID ");
		query.append("AND assignment.status = :STATUS ");

		HashMap<String, Object> params = new HashMap<String, Object>();
		params.put("TASK_ID", taskTarget.getId());
		params.put("STATUS", EnumStatus.ACTIVE);

		try {
			return getElement(EnumQueryType.QUERY_JPQL, query.toString(), params);			
		} catch (BasePersistenceException ex) {
			logger.error("Error getting the assignment by its task", ex);
			throw ex;
		}
	}
	
}
