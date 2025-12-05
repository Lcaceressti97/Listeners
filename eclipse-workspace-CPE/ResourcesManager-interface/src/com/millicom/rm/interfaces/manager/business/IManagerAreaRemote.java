package com.millicom.rm.interfaces.manager.business;

import javax.ejb.Remote;

import com.millicom.rm.api.exceptions.BasePersistenceException;
import com.millicom.rm.entity.business.Area;
import com.millicom.rm.interfaces.manager.IManagerPersistence;

/**
 * 
 * @author stefanini
 *
 */
@Remote
public interface IManagerAreaRemote extends IManagerPersistence<Area> {
	
	
	/**
	 * @param name
	 * @return
	 * @throws BasePersistenceException
	 */
	public Area getAreaByName(String name)throws BasePersistenceException;

	/**
	 * 
	 * @param key
	 * @return
	 * @throws BasePersistenceException 
	 */
	public Area getAreaByKey(Long key) throws BasePersistenceException;
	
	/**
	 * @param id
	 * @return
	 * @throws BasePersistenceException
	 */
	public Area getAreaById(Long id) throws BasePersistenceException;

}
