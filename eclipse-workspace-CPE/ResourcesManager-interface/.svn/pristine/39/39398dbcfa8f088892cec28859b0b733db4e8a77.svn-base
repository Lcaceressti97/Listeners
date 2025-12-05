/**
 * 
 */
package com.millicom.rm.interfaces.manager.business;

import java.util.List;

import javax.ejb.Remote;

import com.millicom.rm.api.exceptions.BasePersistenceException;
import com.millicom.rm.entity.business.ContractType;
import com.millicom.rm.interfaces.manager.IManagerPersistence;

/**
 * @author stefanini
 * 
 */
@Remote
public interface IManagerContractTypeRemote extends
		IManagerPersistence<ContractType> {

	/**
	 * 
	 * @param contractTypeKey
	 * @return
	 * @throws BasePersistenceException 
	 */
	ContractType getContractTypeByKey(Long contractTypeKey) throws BasePersistenceException;
	
	/**
	 * Gets a contract type according to its name
	 * @param name
	 * @return
	 * @throws BasePersistenceException
	 */
	ContractType getContractTypeByName(String name) throws BasePersistenceException;
	/**
	 * Gets a list contract type according to its id
	 * @param id
	 * @return
	 * @throws BasePersistenceException
	 */
	List<ContractType> getContractTypeById () throws BasePersistenceException;

}
