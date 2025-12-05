package com.millicom.rm.interfaces.manager.business;

import java.util.List;

import javax.ejb.Remote;

import com.millicom.rm.api.exceptions.BasePersistenceException;
import com.millicom.rm.entity.business.LaborType;
import com.millicom.rm.entity.business.LaborTypeProvider;
import com.millicom.rm.interfaces.manager.IManagerPersistence;

@Remote
public interface IManagerLaborTypeProviderRemote extends IManagerPersistence<LaborTypeProvider> {
	
	public List<LaborTypeProvider> getByLaborType(LaborType laborType) throws BasePersistenceException;

}
