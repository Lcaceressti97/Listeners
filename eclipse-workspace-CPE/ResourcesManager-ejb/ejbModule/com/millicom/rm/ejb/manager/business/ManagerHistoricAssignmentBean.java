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
import com.millicom.rm.entity.business.HistoricAssignment;
import com.millicom.rm.entity.business.Task;
import com.millicom.rm.interfaces.manager.business.IManagerHistoricAssignmentRemote;

/**
 * 
 * @author stefanini
 *
 */
@Stateless(mappedName = "managerHistoricAssignmentBean")
public class ManagerHistoricAssignmentBean extends ManagerPersistence<HistoricAssignment> implements
	IManagerHistoricAssignmentRemote{


	/**
	 * The serialVersionUID
	 */
	private static final long serialVersionUID = 1L;
	
	/**
	 * The em attribute
	 */
	@PersistenceContext(unitName = "RESOURCES_MANAGER")
	private EntityManager em;
	
	/**
	 * 
	 */
	private static RMLogger logger = RMLoggerFactory
			.getLogger(ManagerHistoricAssignmentBean.class);

	/*
	 * (non-Javadoc)
	 * @see com.millicom.rm.ejb.manager.ManagerPersistence#getEntityManager()
	 */
	@Override
	protected EntityManager getEntityManager() {
		return em;
	}

	/*
	 * (non-Javadoc)
	 * @see com.millicom.rm.interfaces.manager.business.IManagerHistoricAssignmentRemote#getHistoricByTask(com.millicom.rm.entity.business.Task)
	 */
	@Override
	public List<HistoricAssignment> getHistoricByTask(Task task) throws BasePersistenceException {
		StringBuilder query = new StringBuilder();

		query.append("SELECT historic ");
		query.append("FROM HistoricAssignment historic ");
		query.append("WHERE historic.task.id = :TASK_ID ");
		query.append("AND historic.status = :STATUS ");
		query.append("ORDER BY historic.changeDate ASC ");
		HashMap<String, Object> params = new HashMap<String, Object>();
		params.put("TASK_ID", task.getId());
		params.put("STATUS", EnumStatus.ACTIVE);

		try {
			return getList(EnumQueryType.QUERY_JPQL, query.toString(), params);
		} catch (BasePersistenceException ex) {
			logger.error(
					"Error getting the assignments in getHistoricByTask("
							+ task + ")", ex);
			throw ex;
		}
	}

}
