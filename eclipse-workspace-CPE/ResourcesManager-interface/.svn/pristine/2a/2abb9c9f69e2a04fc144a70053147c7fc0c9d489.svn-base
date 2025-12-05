package com.millicom.rm.interfaces.manager.async;

import javax.ejb.Remote;

import com.millicom.rm.api.exceptions.BasePersistenceException;
import com.millicom.rm.entity.async.AsynchronousReport;
import com.millicom.rm.interfaces.manager.IManagerPersistence;

/**
 * IManagerAsynchronousReportRemote.
 *
 * @author eaberrio@stefanini.com
 * @version 1.0
 * @since 05-jun-2016 14:59:15 2016
 */
@Remote
public interface IManagerAsynchronousReportRemote extends IManagerPersistence<AsynchronousReport>{


	/**
	 * Disable.
	 *
	 * @param entity the entity
	 * @return the asynchronous report
	 * @throws BasePersistenceException the base persistence exception
	 */
	AsynchronousReport disable(AsynchronousReport entity) throws BasePersistenceException;
	
	/**
	 * Find last register.
	 *
	 * @return the asynchronous report
	 * @throws BasePersistenceException the base persistence exception
	 */
	AsynchronousReport findLastRegister() throws BasePersistenceException;
}
