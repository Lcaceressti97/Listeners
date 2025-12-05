/**
 * 
 */
package com.millicom.rm.interfaces.manager.business;

import javax.ejb.Remote;

import com.millicom.rm.api.exceptions.BasePersistenceException;
import com.millicom.rm.entity.business.ClosingReasonType;
import com.millicom.rm.interfaces.manager.IManagerPersistence;

/**
 * @author stefanini
 * 
 */
@Remote
public interface IManagerClosingReasonTypeRemote extends
		IManagerPersistence<ClosingReasonType> {
	
	
	/**
	 * @param name
	 * @return
	 * @throws BasePersistenceException
	 */
	public ClosingReasonType getClosingReasonTypeByName(String name)throws BasePersistenceException;

}
