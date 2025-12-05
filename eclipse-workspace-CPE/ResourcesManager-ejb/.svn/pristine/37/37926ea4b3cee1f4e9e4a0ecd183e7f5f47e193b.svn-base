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
import com.millicom.rm.entity.async.Job;
import com.millicom.rm.entity.async.JobBatch;
import com.millicom.rm.entity.async.JobGroup;
import com.millicom.rm.interfaces.manager.async.IManagerJobBatchLocal;
import com.millicom.rm.interfaces.manager.async.IManagerJobBatchRemote;

/**
 * 
 * @author gquinones
 *
 */
@Stateless(mappedName="managerJobBatchBean")
public class ManagerJobBatchBean extends ManagerPersistence<JobBatch> implements IManagerJobBatchRemote, IManagerJobBatchLocal{

	private static final long serialVersionUID = 1L;
	
	/**
	 * 
	 */
	@PersistenceContext(unitName = "RESOURCES_MANAGER")
	private EntityManager entityManager;
	
	/**
	 * 
	 */
	private static RMLogger logger = RMLoggerFactory.getLogger(ManagerJobBatchBean.class);

	/* (non-Javadoc)
	 * @see com.millicom.rm.ejb.ManagerPersistence#getEntityManager()
	 */
	@Override
	protected EntityManager getEntityManager() {
		return entityManager;
	}

	
	/**
	 * @param jobBath
	 * @return
	 * @throws BasePersistenceException 
	 */
	public List<JobBatch> getJobBatch(JobGroup jobGroup) throws BasePersistenceException {
		
		StringBuilder query = new StringBuilder();
		
		query.append("SELECT jb ");
		query.append("FROM JobBatch jb ");
		query.append("WHERE jb.jobGroup.id = :JOB_GROUP_ID ");
		query.append("AND jb.status = :STATUS ");

		Map<String, Object> params = new HashMap<String, Object>();
		params.put("JOB_GROUP_ID",jobGroup.getId());
		params.put("STATUS",EnumStatus.ACTIVE);
		
		try {
			return getList(EnumQueryType.QUERY_JPQL, query.toString(), params);
		} catch (BasePersistenceException e) {
			logger.error("Error getting batch of jobs", e);
			throw e;
		}
	}
	
	
	/* (non-Javadoc)
	 * @see com.millicom.rm.interfaces.manager.async.IManagerJobBatchRemote#getJobBatch(com.millicom.rm.entity.async.JobGroup, com.millicom.rm.entity.async.Job)
	 */
	public JobBatch getJobBatch(JobGroup jobGroup, Job job) throws BasePersistenceException {
		
		StringBuilder query = new StringBuilder();
		
		query.append("SELECT jb ");
		query.append("FROM JobBatch jb ");
		query.append("WHERE jb.jobGroup.id = :JOB_GROUP_ID ");
		query.append("AND jb.job.id = :JOB_ID ");
		query.append("AND jb.status = :STATUS ");

		Map<String, Object> params = new HashMap<String, Object>();
		params.put("JOB_GROUP_ID",jobGroup.getId());
		params.put("JOB_ID",job.getId());
		params.put("STATUS",EnumStatus.ACTIVE);
		
		try {
			return getElement(EnumQueryType.QUERY_JPQL, query.toString(), params);
		} catch (BasePersistenceException e) {
			logger.error("Error getting batch of jobGroup "+jobGroup.getId() +" and job "+job.getId(), e);
			throw e;
		}
	}
	
	
}
