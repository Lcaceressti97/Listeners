package com.millicom.rm.interfaces.manager.business;

import javax.ejb.Remote;

import com.millicom.rm.api.exceptions.BasePersistenceException;
import com.millicom.rm.entity.business.Location;
import com.millicom.rm.interfaces.manager.IManagerPersistence;

/**
 * @author stefanini
 * 
 */
@Remote
public interface IManagerLocationRemote  extends IManagerPersistence<Location> {
	
	/**
	 * Validates if exist the node name
	 * @param location	 
	 * * @return
	 * @throws BasePersistenceException
	 */
	public Boolean existName(Location location) throws BasePersistenceException;
	
	/**
	 * Validates if exist the location
	 * @param location	 
	 * * @return
	 * @throws BasePersistenceException
	 */
	public Boolean existLocation(Location location) throws BasePersistenceException;
}
