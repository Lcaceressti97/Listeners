package com.millicom.rm.interfaces.manager.audit;

import java.util.List;

import javax.ejb.Remote;

import com.millicom.rm.api.exceptions.BasePersistenceException;
import com.millicom.rm.entity.audit.ClassConfigAudit;
import com.millicom.rm.entity.audit.DetailConfigAudit;
import com.millicom.rm.interfaces.manager.IManagerPersistence;

@Remote
public interface IManagerDetailConfigAuditRemote extends IManagerPersistence<DetailConfigAudit>{
	
	/**
	 * @param classConfigAudit
	 * @return
	 * @throws BasePersistenceException
	 */
	public List<String> getListFieldsAudit(ClassConfigAudit classConfigAudit) throws BasePersistenceException;

}
