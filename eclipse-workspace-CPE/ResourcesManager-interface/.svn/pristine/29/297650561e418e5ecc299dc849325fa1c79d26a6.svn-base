package com.millicom.rm.interfaces.manager.business;

import javax.ejb.Remote;

import com.millicom.rm.api.exceptions.BasePersistenceException;
import com.millicom.rm.entity.business.EngineerPosition;
import com.millicom.rm.interfaces.manager.IManagerPersistence;

/**
 * 
 * @author stefanini
 *
 */
@Remote
public interface IManagerEngineerPositionRemote extends
		IManagerPersistence<EngineerPosition> {

	/**
	 * Gets a position according to its name
	 * @param position
	 * @return
	 * @throws BasePersistenceException 
	 */
	EngineerPosition getPositionByName(String position) throws BasePersistenceException;

}
