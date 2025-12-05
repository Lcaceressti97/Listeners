/**
 * 
 */
package com.millicom.rm.interfaces.manager.business;

import java.util.List;

import javax.ejb.Remote;

import com.millicom.rm.api.exceptions.BasePersistenceException;
import com.millicom.rm.entity.business.Area;
import com.millicom.rm.entity.business.District;
import com.millicom.rm.entity.business.Region;
import com.millicom.rm.interfaces.manager.IManagerPersistence;

/**
 * @author stefanini
 * 
 */
@Remote
public interface IManagerDistrictRemote extends IManagerPersistence<District> {

	/**
	 * Gets a list of districts according to its region
	 * @param region
	 * @return
	 * @throws BasePersistenceException 
	 */
	List<District> getDistrictByRegion(Region region) throws BasePersistenceException;
	
	
	/**
	 * 
	 * @param name
	 * @return
	 * @throws BasePersistenceException
	 */
	District getDistrictByName(String name)throws BasePersistenceException;


	/**
	 * Gets a list of districts according to its area
	 * @param area
	 * @return
	 * @throws BasePersistenceException 
	 */
	List<District> getDistrictByArea(Area area) throws BasePersistenceException;

	/**
	 * 
	 * @param districtKey
	 * @return
	 * @throws BasePersistenceException 
	 */
	District getDistrictByKey(Long districtKey) throws BasePersistenceException;

}
