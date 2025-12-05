package com.millicom.rm.ejb.manager.async;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.ejb.Stateless;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;

import com.millicom.rm.api.enums.EnumQueryType;
import com.millicom.rm.api.enums.EnumStatus;
import com.millicom.rm.api.exceptions.BasePersistenceException;
import com.millicom.rm.api.logger.RMLogger;
import com.millicom.rm.api.logger.RMLoggerFactory;
import com.millicom.rm.ejb.manager.ManagerPersistence;
import com.millicom.rm.entity.async.JobClass;
import com.millicom.rm.interfaces.manager.async.IManagerJobClassLocal;
import com.millicom.rm.interfaces.manager.async.IManagerJobClassRemote;

/**
 * @author gquinones
 *
 */
@Stateless(mappedName ="managerJobClassBean")
public class ManagerJobClassBean extends ManagerPersistence<JobClass> implements IManagerJobClassRemote, IManagerJobClassLocal{

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	/**
	 * 
	 */
	@PersistenceContext(unitName = "RESOURCES_MANAGER")
	private EntityManager entityManager;

	/**
	 * 
	 */
	private static RMLogger logger = RMLoggerFactory.getLogger(ManagerJobClassBean.class);

	/*
	 * (non-Javadoc)
	 * 
	 * @see com.millicom.rm.ejb.ManagerPersistence#getEntityManager()
	 */
	@Override
	protected EntityManager getEntityManager() {
		return entityManager;
	}
	
	/**
	 * @return
	 * @throws BasePersistenceException
	 */
	public List<JobClass> getJobClassNotAssigned() throws BasePersistenceException{
		
		StringBuilder query = new StringBuilder();
		query.append("SELECT jc ");
		query.append("FROM JobClass jc ");
		query.append("WHERE NOT EXISTS");
		query.append("	(SELECT job.jobClass");
		query.append("	FROM Job job");
		query.append("	WHERE job.jobClass.id = jc.id");
		query.append("	AND job.status = :STATUS) ");
		query.append("AND jc.status = :STATUS ");
		query.append("ORDER BY jc.name ASC ");
		
		Map<String, Object> params = new HashMap<String, Object>();
		params.put("STATUS", EnumStatus.ACTIVE);

		try {
			return getList(EnumQueryType.QUERY_JPQL, query.toString(), params);
			
		} catch (BasePersistenceException e) {
			logger.error("Error getting the list of class of jobs", e);
			throw e;
		}		
	}

}
