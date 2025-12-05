package com.millicom.rm.interfaces.manager.business;

import java.util.List;

import javax.ejb.Remote;

import com.millicom.rm.api.exceptions.BasePersistenceException;
import com.millicom.rm.entity.business.EngineerDistrict;
import com.millicom.rm.interfaces.manager.IManagerPersistence;

/**
 * 
 * @author stefanini
 *
 */
@Remote
public interface IManagerEngineerDistrictRemote extends
		IManagerPersistence<EngineerDistrict> {
	
	/**
	 * Gets the engineer's districts according to engineer id
	 * @param id
	 * @return {@link List}
	 */
	public List<EngineerDistrict> getEngineerDistrictsByEngineerId(Long id) throws BasePersistenceException; 

}
