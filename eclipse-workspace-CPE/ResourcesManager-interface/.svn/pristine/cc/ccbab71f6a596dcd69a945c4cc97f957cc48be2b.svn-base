package com.millicom.rm.interfaces.manager.business;

import javax.ejb.Remote;

import com.millicom.rm.api.exceptions.BasePersistenceException;
import com.millicom.rm.entity.business.MCContractType;
import com.millicom.rm.interfaces.manager.IManagerPersistence;

/**
 * @author stefanini
 * 
 */
@Remote
public interface IManagerMCContractTypeRemote extends IManagerPersistence<MCContractType> {
	
	
	/**
	 * @param name
	 * @return
	 * @throws BasePersistenceException
	 */
	public MCContractType getMCContractTypeByName(String name)throws BasePersistenceException;
	
	/**
	 * @param contractType
	 * @return
	 * @throws BasePersistenceException
	 */
	public Boolean existMCContractType(MCContractType contractType) throws BasePersistenceException;

}
