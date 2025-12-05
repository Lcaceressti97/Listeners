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
import com.millicom.rm.entity.async.JobBatch;
import com.millicom.rm.entity.async.JobParameter;
import com.millicom.rm.interfaces.manager.async.IManagerJobParameterLocal;
import com.millicom.rm.interfaces.manager.async.IManagerJobParameterRemote;

/**
 * @author gquinones
 *
 */
@Stateless(mappedName = "managerJobParameterBean")
public class ManagerJobParameterBean extends ManagerPersistence<JobParameter> implements IManagerJobParameterLocal, IManagerJobParameterRemote{
	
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
	 * @param idJob
	 * @param paramName
	 * @param idParam
	 * @return
	 * @throws BasePersistenceException
	 */
	public boolean existJobParameter(JobParameter jobParameter) throws BasePersistenceException {
		
		StringBuilder query = new StringBuilder();
		
		query.append("SELECT jp ");
		query.append("FROM JobParameter jp ");
		query.append("WHERE jp.name = :PARAM_NAME ");
		query.append("AND jp.jobBatch.id = :JOB_BATCH_ID ");
		query.append("AND jp.status = :STATUS ");
		
		if(jobParameter.getId() != null){
			query.append("AND jp.id <> :ID_PARAM ");
		}

		Map<String, Object> params = new HashMap<String, Object>();
		params.put("PARAM_NAME", jobParameter.getName());
		params.put("JOB_BATCH_ID", jobParameter.getJobBatch().getId());
		params.put("STATUS", EnumStatus.ACTIVE);
		
		if(jobParameter.getId() != null){
			params.put("ID_PARAM", jobParameter.getId());
		}
		
		try {
			return getElement(EnumQueryType.QUERY_JPQL, query.toString(), params) != null;
		} catch (BasePersistenceException e) {
			logger.error("Error getting the job's parameters", e);
			throw e;
		}
	}
	
	/* (non-Javadoc)
	 * @see com.millicom.rm.interfaces.manager.async.IManagerJobParameterLocal#getParametersByJobBatch(com.millicom.rm.entity.async.JobBatch)
	 */
	public List<JobParameter> getParametersByJobBatch(JobBatch jobBatch) throws BasePersistenceException{
		
		StringBuilder query = new StringBuilder();
		
		query.append("SELECT jp ");
		query.append("FROM JobParameter jp ");
		query.append("WHERE jp.jobBatch.id = :JOB_BATCH_ID ");
		query.append("AND jp.status = :STATUS ");
		
		Map<String, Object> params = new HashMap<String, Object>();
		params.put("JOB_BATCH_ID", jobBatch.getId());
		params.put("STATUS", EnumStatus.ACTIVE);
		
		try {
			return getList(EnumQueryType.QUERY_JPQL, query.toString(), params);
		} catch (BasePersistenceException e) {
			logger.error("Error getting the job's parameters "+jobBatch.getJob().getName() +" for the group "+jobBatch.getJobGroup().getName(), e);
			throw e;
		}
	}

}
