package com.millicom.rm.interfaces.manager.audit;

import javax.ejb.Remote;

import com.millicom.rm.api.entity.EntityBase;
import com.millicom.rm.api.exceptions.BasePersistenceException;
import com.millicom.rm.entity.audit.LogAudit;
import com.millicom.rm.interfaces.manager.IManagerPersistence;

/**
 * 
 * @author gquinones
 *
 */
@Remote
public interface IManagerLogAuditRemote extends IManagerPersistence<LogAudit>{
	
	/**
	 * @param fieldName
	 * @param entity
	 * @return
	 * @throws BasePersistenceException
	 */
	public LogAudit getLastLogStoredByField(String fieldName, EntityBase entity) throws BasePersistenceException;

}
