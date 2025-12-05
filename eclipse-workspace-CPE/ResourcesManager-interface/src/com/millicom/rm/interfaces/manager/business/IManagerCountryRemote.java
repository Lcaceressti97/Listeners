/**
 * 
 */
package com.millicom.rm.interfaces.manager.business;

import javax.ejb.Remote;

import com.millicom.rm.api.exceptions.BasePersistenceException;
import com.millicom.rm.entity.business.Country;
import com.millicom.rm.interfaces.manager.IManagerPersistence;

/**
 * @author stefanini
 * 
 */
@Remote
public interface IManagerCountryRemote extends IManagerPersistence<Country> {
	
	/**
	 * @param key
	 * @return
	 * @throws BasePersistenceException
	 */
	public Country getCountryByName(String name)throws BasePersistenceException;
	
	/**
	 * @param country
	 * @return
	 * @throws BasePersistenceException
	 */
	public Boolean existCountry(Country country) throws BasePersistenceException;

}
