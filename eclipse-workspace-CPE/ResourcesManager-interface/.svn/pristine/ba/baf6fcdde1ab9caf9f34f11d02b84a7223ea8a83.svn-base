package com.millicom.rm.interfaces.manager.business;

import java.util.List;

import javax.ejb.Remote;

import com.millicom.rm.api.exceptions.BasePersistenceException;
import com.millicom.rm.entity.business.LaborType;
import com.millicom.rm.entity.business.LaborTypeTaskTypeCat;
import com.millicom.rm.interfaces.manager.IManagerPersistence;

@Remote
public interface IManagerLaborTypeTaskTypeCatRemote extends IManagerPersistence<LaborTypeTaskTypeCat> {
	
	public List<LaborTypeTaskTypeCat> getByLaborType(LaborType laborType) throws BasePersistenceException;
	
	public LaborTypeTaskTypeCat getByKey(Long key) throws BasePersistenceException;
	
	public LaborTypeTaskTypeCat getByLaborTypeAndTaskType(String laborTypeName, String taskTypeCat) throws BasePersistenceException;

}
