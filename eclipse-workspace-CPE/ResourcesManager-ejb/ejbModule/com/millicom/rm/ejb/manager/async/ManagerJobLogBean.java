package com.millicom.rm.ejb.manager.async;

import javax.annotation.Resource;
import javax.ejb.Stateless;
import javax.ejb.TransactionManagement;
import javax.ejb.TransactionManagementType;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.transaction.UserTransaction;

import com.millicom.rm.api.enums.EnumStatus;
import com.millicom.rm.api.exceptions.BasePersistenceException;
import com.millicom.rm.ejb.manager.ManagerPersistence;
import com.millicom.rm.entity.async.JobLog;
import com.millicom.rm.interfaces.manager.async.IManagerJobLogLocal;
import com.millicom.rm.interfaces.manager.async.IManagerJobLogRemote;
import com.millicom.rm.api.logger.RMLogger;
import com.millicom.rm.api.logger.RMLoggerFactory;

/**
 * @author gquinones
 *
 */
@Stateless(mappedName = "managerJobLogBean")
@TransactionManagement(TransactionManagementType.BEAN)
public class ManagerJobLogBean extends ManagerPersistence<JobLog> implements IManagerJobLogRemote, IManagerJobLogLocal {

	/**
	 * 
	 */
	@Resource
	private UserTransaction userTransaction;

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	/**
	 * 
	 */
	@PersistenceContext(unitName = "RESOURCES_MANAGER")
	private EntityManager entityManager;
	
	
	private static final RMLogger LOGGER = RMLoggerFactory.getLogger(ManagerJobLogBean.class);

	/*
	 * (non-Javadoc)
	 * 
	 * @see com.millicom.rm.ejb.ManagerPersistence#getEntityManager()
	 */
	@Override
	protected EntityManager getEntityManager() {
		return entityManager;
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see
	 * com.millicom.rm.ejb.manager.ManagerPersistence#persist(com.millicom.rm
	 * .entity.EntityBase)
	 */
	@Override
	public JobLog persist(JobLog jobLog) throws BasePersistenceException {
		
		try {
			if (jobLog.getStatus() == null) {
				jobLog.setStatus(EnumStatus.ACTIVE);
			}
			userTransaction.begin();
			getEntityManager().persist(jobLog);
			userTransaction.commit();

			return jobLog;
		} catch (Exception ex) {
			try {
				userTransaction.rollback();
			} catch (Exception e) {
				LOGGER.error("Error...", e);
				throw new BasePersistenceException("Error doing rollback of the action persist for the job log "
						+ jobLog.getId(), ex);
			}
			throw new BasePersistenceException("Error saving the job log " + jobLog.getId(), ex);
		}
	}

	/* (non-Javadoc)
	 * @see com.millicom.rm.ejb.manager.ManagerPersistence#update(com.millicom.rm.entity.EntityBase)
	 */
	@Override
	public JobLog update(JobLog jobLog) throws BasePersistenceException {
		try {
			userTransaction.begin();
			jobLog = getEntityManager().merge(jobLog);
			userTransaction.commit();
			return jobLog;
		} catch (Exception ex) {
			try {
				userTransaction.rollback();
			} catch (Exception e) {
				LOGGER.error("Error...", e);
				throw new BasePersistenceException("Error doing rollback of the action update for the job log "
						+ jobLog.getId(), ex);
			}
			throw new BasePersistenceException(
					"Error updating the job log " + jobLog.getId() + ". ", ex);
		}
	}

}
