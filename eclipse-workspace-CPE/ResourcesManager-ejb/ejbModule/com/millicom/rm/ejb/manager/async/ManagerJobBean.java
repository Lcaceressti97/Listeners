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
import com.millicom.rm.entity.async.JobGroup;
import com.millicom.rm.interfaces.manager.async.IManagerJobLocal;
import com.millicom.rm.interfaces.manager.async.IManagerJobRemote;

/**
 * @author gquinones
 *
 */
@Stateless(mappedName = "managerJobBean")
public class ManagerJobBean extends ManagerPersistence<Job> implements IManagerJobRemote, IManagerJobLocal {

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
	private static RMLogger logger = RMLoggerFactory.getLogger(ManagerJobBatchBean.class);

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
	 * @param jobName
	 * @return
	 * @throws BasePersistenceException
	 */
	public Boolean existJob(Job job) throws BasePersistenceException {

		StringBuilder query = new StringBuilder();
		query.append("SELECT job ");
		query.append("FROM Job job ");
		query.append("WHERE job.name = :JOB_NAME ");
		query.append("AND job.status = :STATUS ");
		
		if(job.getId() != null){
			query.append("AND job.id <> :ID_JOB ");
		}
		query.append("ORDER BY job.name");

		Map<String, Object> params = new HashMap<String, Object>();
		params.put("JOB_NAME", job.getName());
		params.put("STATUS", EnumStatus.ACTIVE);
		
		if(job.getId() != null){
			params.put("ID_JOB", job.getId());
		}

		try {
			return getElement(EnumQueryType.QUERY_JPQL, query.toString(), params) != null;
		} catch (BasePersistenceException e) {
			logger.error("Error getting Job " + job.getName(), e);
			throw e;
		}
	}

	/**
	 * @param jobGroup
	 * @return
	 * @throws BasePersistenceException
	 */
	public List<Job> getJobsByGroup(JobGroup jobGroup) throws BasePersistenceException {

		StringBuilder query = new StringBuilder();
		query.append("SELECT jb.job ");
		query.append("FROM JobBatch jb ");
		query.append("WHERE jb.jobGroup.id = :JOB_GROUP_ID ");
		query.append("AND jb.status = :STATUS ");

		Map<String, Object> params = new HashMap<String, Object>();
		params.put("JOB_GROUP_ID", jobGroup.getId());
		params.put("STATUS", EnumStatus.ACTIVE);

		try {
			return getList(EnumQueryType.QUERY_JPQL, query.toString(), params);
		} catch (BasePersistenceException e) {
			logger.error("Error getting Jobs of group " + jobGroup.getName(), e);
			throw e;
		}
	}

	
	/**
	 * @param jobGroup
	 * @return
	 * @throws BasePersistenceException
	 */
	public List<Job> getJobsWithoutBatch(JobGroup jobGroup) throws BasePersistenceException {

		StringBuilder query = new StringBuilder();

		query.append("SELECT job ");
		query.append("FROM Job job ");
		query.append("WHERE job.status = :STATUS ");
		query.append("AND job.id NOT IN ( ");
		query.append("SELECT jb.job.id ");
		query.append("FROM JobBatch jb ");
		query.append("WHERE jb.jobGroup.id = :JOB_GROUP_ID ");
		query.append("AND jb.status = :STATUS) ");
		query.append("ORDER BY job.name ");

		Map<String, Object> params = new HashMap<String, Object>();
		params.put("JOB_GROUP_ID", jobGroup.getId());
		params.put("STATUS", EnumStatus.ACTIVE);

		try {
			return getList(EnumQueryType.QUERY_JPQL, query.toString(), params);
		} catch (BasePersistenceException e) {
			logger.error("Error getting Jobs of group " + jobGroup.getName(), e);
			throw e;
		}
	}
}
