/**
 * 
 */
package com.millicom.rm.interfaces.manager.business;

import javax.ejb.Remote;

import com.millicom.rm.api.exceptions.BasePersistenceException;
import com.millicom.rm.entity.business.NonAvailabilityType;
import com.millicom.rm.interfaces.manager.IManagerPersistence;

/**
 * @author stefanini
 *
 */
@Remote 
public interface IManagerNonAvailabilityTypeRemote extends IManagerPersistence<NonAvailabilityType>{

	/**
	 * 
	 * @param nonAvailabilityKey
	 * @return
	 * @throws BasePersistenceException 
	 */
	NonAvailabilityType getNonAvailabiltyTypeByKey(Long nonAvailabilityKey) throws BasePersistenceException;
	
	/**
	 * 
	 * @param name
	 * @return
	 * @throws BasePersistenceException
	 */
	NonAvailabilityType getNonAvailabiltyTypeByName(String name) throws BasePersistenceException;

}
