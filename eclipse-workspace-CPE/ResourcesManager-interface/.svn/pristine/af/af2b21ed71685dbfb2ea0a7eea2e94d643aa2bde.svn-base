/**
 * 
 */
package com.millicom.rm.interfaces.manager.business;

import java.util.List;

import javax.ejb.Remote;

import com.millicom.rm.api.exceptions.BasePersistenceException;
import com.millicom.rm.entity.business.Area;
import com.millicom.rm.entity.business.Region;
import com.millicom.rm.interfaces.manager.IManagerPersistence;

/**
 * @author stefanini
 *
 */
@Remote
public interface IManagerRegionRemote extends IManagerPersistence<Region> {

	/**
	 * Gets all the regions according to its area
	 * @param area
	 * @return
	 * @throws BasePersistenceException 
	 */
	List<Region> getRegionByParentArea(Area area) throws BasePersistenceException;
	
	
	/**
	 * @param name
	 * @return
	 * @throws BasePersistenceException
	 */
	Region getRegionByName(String name) throws BasePersistenceException;

	/**
	 * 
	 * @param regionKey
	 * @return
	 * @throws BasePersistenceException
	 */
	Region getRegionByKey(Long regionKey) throws BasePersistenceException;

}
