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
import com.millicom.rm.entity.business.TaskStatus;
import com.millicom.rm.interfaces.manager.business.IManagerTaskStatusRemote;

/**
 * Session Bean implementation class ManagerTaskStatusBean
 * 
 * @author stefanini
 */
@Stateless(mappedName = "managerTaskStatusBean")
public class ManagerTaskStatusBean extends ManagerPersistence<TaskStatus>
		implements IManagerTaskStatusRemote {

	/**
	 * The serialVersionUID attribute
	 */
	private static final long serialVersionUID = 1L;

	/**
	 * The logger.
	 */
	private static RMLogger logger = RMLoggerFactory
			.getLogger(ManagerTaskStatusBean.class);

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
	 * Default constructor.
	 */
	public ManagerTaskStatusBean() {

	}

	/*
	 * (non-Javadoc)
	 * @see com.millicom.rm.interfaces.manager.business.IManagerTaskStatusRemote#getTaskStatusByKey(java.lang.Long)
	 */
	@Override
	public TaskStatus getTaskStatusByKey(Long taskStatusKey) throws BasePersistenceException {
		StringBuilder query = new StringBuilder();

		query.append("SELECT taskStatus ");
		query.append("FROM TaskStatus taskStatus ");
		query.append("WHERE taskStatus.key = :KEY ");
		query.append("AND taskStatus.status = :STATUS ");

		HashMap<String, Object> params = new HashMap<String, Object>();
		params.put("KEY", taskStatusKey);
		params.put("STATUS", EnumStatus.ACTIVE);
		try {
			return getElement(EnumQueryType.QUERY_JPQL, query.toString(),
					params);
		} catch (BasePersistenceException ex) {
			logger.error("Error getting the task status  with key "+taskStatusKey,
					ex);
			throw ex;
		}
	}

	/*
	 * (non-Javadoc)
	 * @see com.millicom.rm.interfaces.manager.business.IManagerTaskStatusRemote#getTaskStatusByName(java.lang.String)
	 */
	@Override
	public TaskStatus getTaskStatusByName(String name)
			throws BasePersistenceException {
		StringBuilder query = new StringBuilder();

		query.append("SELECT taskStatus ");
		query.append("FROM TaskStatus taskStatus ");
		query.append("WHERE taskStatus.name = :NAME ");
		query.append("AND taskStatus.status = :STATUS ");

		HashMap<String, Object> params = new HashMap<String, Object>();
		params.put("NAME", name);
		params.put("STATUS", EnumStatus.ACTIVE);
		try {
			return getElement(EnumQueryType.QUERY_JPQL, query.toString(),
					params);
		} catch (BasePersistenceException ex) {
			logger.error("Error getting the task status  with name "+name,
					ex);
			throw ex;
		} catch (Exception ex) {
			logger.error("Error getting the task status  with name "+name,
					ex);
			throw new BasePersistenceException("Error getting the task status  with name "+name,ex);
		}
		
	}

}
