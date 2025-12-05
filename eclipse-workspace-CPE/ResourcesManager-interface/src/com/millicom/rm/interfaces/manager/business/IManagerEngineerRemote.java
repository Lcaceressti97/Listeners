package com.millicom.rm.interfaces.manager.business;

import java.io.Serializable;
import java.util.List;

import javax.ejb.Remote;

import com.millicom.rm.api.exceptions.BasePersistenceException;
import com.millicom.rm.entity.business.Engineer;
import com.millicom.rm.entity.business.Provider;
import com.millicom.rm.interfaces.manager.IManagerPersistence;

/**
 * 
 * @author stefanini
 * 
 */
@Remote
public interface IManagerEngineerRemote extends IManagerPersistence<Engineer> {

	/**
	 * Validates if exist an item with the same value. This item can't be duplicated
	 * 
	 * @param engineerValidation
	 * @param item
	 * @param itemValue
	 * @return
	 * @throws BasePersistenceException
	 */
	Boolean existEngineerItem(Engineer engineer, String item, Serializable itemValue) throws BasePersistenceException;

	/**
	 * Gets a list of engineers with position and Status Activate
	 * 
	 * @return
	 * @throws BasePersistenceException
	 */
	List<Engineer> getEngineerListByPosition(Long position) throws BasePersistenceException;

	/**
	 * Gets a supervisor of the engineer according to its id
	 * 
	 * @param engineerId
	 * @return
	 * @throws BasePersistenceException
	 */
	Engineer getSupervisor(Long engineerId) throws BasePersistenceException;

	/**
	 * Gets an auxiliary of the engineer according to its id
	 * 
	 * @param engineerId
	 * @return
	 * @throws BasePersistenceException
	 */
	Engineer getAuxiliary(Long engineerId) throws BasePersistenceException;

	/**
	 * Gets a list of engineers according to its provider
	 * 
	 * @param provider
	 * @return
	 * @throws BasePersistenceException
	 */
	List<Engineer> getEngineersByProvider(Provider provider) throws BasePersistenceException;

	/**
	 * Gets an engineer according to its name
	 * 
	 * @param engineerName
	 * @return
	 * @throws BasePersistenceException
	 */
	Engineer getEngineerByName(String engineerName) throws BasePersistenceException;

	/**
	 * Gets the number of licenses avalaibles per operation in click software
	 */
	public int getClickLicenses() throws Exception;

	/** Obtains the number of Click licenses used **/
	public int getUsedClickLicenses();

	/** returns true if the loginName exists, false otherwise **/
	public boolean existsLoginName(String loginName);

}
