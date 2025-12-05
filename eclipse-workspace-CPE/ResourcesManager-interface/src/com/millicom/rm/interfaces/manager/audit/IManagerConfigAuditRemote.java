package com.millicom.rm.interfaces.manager.audit;

import javax.ejb.Remote;

import com.millicom.rm.api.exceptions.BasePersistenceException;
import com.millicom.rm.entity.audit.ClassConfigAudit;
import com.millicom.rm.entity.audit.ConfigurationAudit;
import com.millicom.rm.interfaces.manager.IManagerPersistence;

/**
 * 
 * @author gquinones
 *
 */
@Remote
public interface IManagerConfigAuditRemote extends IManagerPersistence<ConfigurationAudit>{
	
	/**
	 * @param classConfigAudit
	 * @return
	 * @throws BasePersistenceException
	 */
	public Boolean isEnableAudit(ClassConfigAudit classConfigAudit) throws BasePersistenceException;

}
