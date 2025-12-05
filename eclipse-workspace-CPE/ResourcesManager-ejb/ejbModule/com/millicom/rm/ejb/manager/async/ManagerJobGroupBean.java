package com.millicom.rm.ejb.manager.async;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.ejb.EJB;
import javax.ejb.Stateless;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;

import com.millicom.rm.api.enums.EnumExecutionStatus;
import com.millicom.rm.api.enums.EnumQueryType;
import com.millicom.rm.api.enums.EnumStatus;
import com.millicom.rm.api.exceptions.BasePersistenceException;
import com.millicom.rm.api.logger.RMLogger;
import com.millicom.rm.api.logger.RMLoggerFactory;
import com.millicom.rm.ejb.manager.ManagerPersistence;
import com.millicom.rm.entity.async.JobBatch;
import com.millicom.rm.entity.async.JobGroup;
import com.millicom.rm.interfaces.manager.async.IManagerJobBatchLocal;
import com.millicom.rm.interfaces.manager.async.IManagerJobGroupLocal;
import com.millicom.rm.interfaces.manager.async.IManagerJobGroupRemote;

/**
 * 
 * @author gquinones
 *
 */
@Stateless(mappedName = "managerJobGroupBean")
public class ManagerJobGroupBean extends ManagerPersistence<JobGroup> implements IManagerJobGroupRemote,
		IManagerJobGroupLocal {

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
	private static RMLogger logger = RMLoggerFactory.getLogger(ManagerJobGroupBean.class);

	/**
	 * 
	 */
	@EJB
	private IManagerJobBatchLocal managerJobBatch;

	/*
	 * (non-Javadoc)
	 * 
	 * @see com.millicom.rm.ejb.ManagerPersistence#getEntityManager()
	 */
	@Override
	protected EntityManager getEntityManager() {
		return entityManager;
	}

	/* (non-Javadoc)
	 * @see com.millicom.rm.interfaces.async.IManagerJobGroupRemote#existJobGroup(java.lang.String, java.lang.Long)
	 */
	public boolean existJobGroup(String nameJobGroup, Long idJobGroup) throws BasePersistenceException {

		StringBuilder query = new StringBuilder();
		query.append("SELECT jg.id ");
		query.append("FROM JobGroup jg ");
		query.append("WHERE jg.name = :NAME_JOB_GROUP ");
		query.append("AND jg.id <> :ID_JOB_GROUP ");

		Map<String, Object> params = new HashMap<String, Object>();
		params.put("NAME_JOB_GROUP", nameJobGroup);
		params.put("ID_JOB_GROUP", idJobGroup);

		try {
			return getElement(EnumQueryType.QUERY_JPQL, query.toString(), params) != null;
		} catch (BasePersistenceException e) {
			logger.error("Error getting group of jobs name:"+nameJobGroup +" id:"+idJobGroup, e);
			throw e;
		}
	}
	
	/* (non-Javadoc)
	 * @see com.millicom.rm.interfaces.async.IManagerJobGroupRemote#existJobGroup(java.lang.String)
	 */
	public boolean existJobGroup(String nameJobGroup) throws BasePersistenceException {

		StringBuilder query = new StringBuilder();

		query.append("SELECT jg ");
		query.append("FROM JobGroup jg ");
		query.append("WHERE jg.name = :NAME_JOB_GROUP ");

		Map<String, Object> params = new HashMap<String, Object>();
		params.put("NAME_JOB_GROUP", nameJobGroup);

		try {
			return getElement(EnumQueryType.QUERY_JPQL, query.toString(), params) != null;
		} catch (BasePersistenceException e) {
			logger.error("Error getting group of jobs name:"+nameJobGroup, e);
			throw e;
		}
	}
	
	/* (non-Javadoc)
	 * @see com.millicom.rm.interfaces.async.IManagerJobGroupRemote#getJobGroup(java.util.List)
	 */
	public List<JobGroup> getJobGroup(List<EnumExecutionStatus> executionStatus) throws BasePersistenceException{
		
		StringBuilder query = new StringBuilder();

		query.append("SELECT jg.id ");
		query.append("FROM JobGroup jg ");		
		query.append("WHERE jg.status = :STATUS ");
		query.append("AND jg.executionStatus IN (:EXECUTION_STATUS)");
		
		Map<String, Object> params = new HashMap<String, Object>();
		params.put("STATUS", EnumStatus.ACTIVE);
		params.put("EXECUTION_STATUS", executionStatus);
		
		try{
			return getList(EnumQueryType.QUERY_JPQL, query.toString(), params);
		} catch (BasePersistenceException e) {
			logger.error("Error getting list group of jobs", e);
			throw e;
		}
	}

	
	/* (non-Javadoc)
	 * @see com.millicom.rm.ejb.ManagerPersistence#markAsDisabled(com.millicom.rm.api.entity.EntityBase)
	 */
	@Override
	public JobGroup markAsDisabled(JobGroup jobGroup) throws BasePersistenceException {
		// se crea la lista de los loteproceso asociados al lote de ejecucion
		List<JobBatch> jobsBath = managerJobBatch.getJobBatch(jobGroup);
		if (!jobsBath.isEmpty()) {
			// se elimina la lista de loteproceso asociados
			managerJobBatch.markAsDisabled(jobsBath);
		}

		// se desactiva el lote ejecucion
		return super.markAsDisabled(jobGroup);
	}
}
