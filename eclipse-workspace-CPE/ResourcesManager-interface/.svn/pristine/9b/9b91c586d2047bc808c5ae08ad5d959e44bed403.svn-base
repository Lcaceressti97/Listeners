package com.millicom.rm.interfaces.manager.audit;

import javax.ejb.Remote;

import com.millicom.rm.api.exceptions.BaseException;
import com.millicom.rm.api.exceptions.BasePersistenceException;
import com.millicom.rm.entity.audit.WSAudit;
import com.millicom.rm.interfaces.manager.IManagerPersistence;

/**
 * The Interface IManagerWSAuditRemote.
 */
@Remote
public interface IManagerWSAuditRemote extends IManagerPersistence<WSAudit>{
	
	/**
	 * Delete historical ws audit.
	 *
	 * @param numbersDayToPreserve
	 *            the numbers day to preserve
	 */
	void deleteHistoricalWsAudit(Integer numbersDayToPreserve);
	
	/**
	 * Notify ws errors.
	 *
	 * @throws BaseException
	 *             the base exception
	 * @throws BasePersistenceException
	 *             the base persistence exception
	 */
	void notifyWsErrors() throws BaseException, BasePersistenceException;

}
