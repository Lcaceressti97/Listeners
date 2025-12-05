package com.millicom.rm.interfaces.manager.audit;

import java.util.List;

import javax.ejb.Remote;

import com.millicom.rm.api.exceptions.BasePersistenceException;
import com.millicom.rm.entity.audit.ClassConfigAudit;
import com.millicom.rm.interfaces.manager.IManagerPersistence;

/**
 * 
 * @author gquinones
 *
 */
@Remote
public interface IManagerClassConfigAuditRemote extends IManagerPersistence<ClassConfigAudit>{
	
	/**
	 * @param className
	 * @return
	 * @throws BasePersistenceException
	 */
	public ClassConfigAudit getClassConfigAudit(String className) throws BasePersistenceException;
	
	
	/**
	 * @return
	 */
	public List<ClassConfigAudit> getClassConfigAuditAssigned() throws BasePersistenceException;

}
