/**
 * 
 */
package com.millicom.rm.interfaces.manager.business;

import javax.ejb.Remote;

import com.millicom.rm.api.exceptions.BasePersistenceException;
import com.millicom.rm.entity.business.EngineerType;
import com.millicom.rm.interfaces.manager.IManagerPersistence;

/**
 * @author stefanini
 *
 */
@Remote
public interface IManagerEngineerTypeRemote extends	IManagerPersistence<EngineerType> {

	/**
	 * Gets a engineerType according to its name
	 * @param engineerType
	 * @return
	 * @throws BasePersistenceException 
	 */
	EngineerType getTypeByName(String engineerType) throws BasePersistenceException;

}
