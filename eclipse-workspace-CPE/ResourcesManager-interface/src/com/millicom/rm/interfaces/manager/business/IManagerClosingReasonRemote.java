package com.millicom.rm.interfaces.manager.business;

import java.util.List;

import javax.ejb.Remote;

import com.millicom.rm.api.enums.EnumClosingReasonType;
import com.millicom.rm.api.exceptions.BasePersistenceException;
import com.millicom.rm.entity.business.ClosingReason;
import com.millicom.rm.entity.business.ClosingReasonType;
import com.millicom.rm.interfaces.manager.IManagerPersistence;

/**
 * 
 * @author stefanini
 * 
 */
@Remote
public interface IManagerClosingReasonRemote extends
		IManagerPersistence<ClosingReason> {

	/**
	 * Validates if exist a ClosingReason with the same name
	 * 
	 * @param closingReason
	 * @return
	 * @throws BasePersistenceException
	 */
	public Boolean existName(ClosingReason closingReason)
			throws BasePersistenceException;

	/**
	 * Gets the closing reason according to its type
	 * @param type
	 * @return
	 * @throws BasePersistenceException 
	 */
	public List<ClosingReason> getClosinReasonByType(EnumClosingReasonType type) throws BasePersistenceException;

	/**
	 * Synchronizes data
	 * @param newReason
	 * @param oldReason
	 */
	public void synchronizeData(ClosingReason newReason,
			ClosingReason oldReason);
	
	/**
	 * Get a ClosingReason according to its name and its type
	 * 
	 * @param name
	 * @param type
	 * @return
	 * @throws BasePersistenceException
	 */
	public ClosingReason getClosingReasonByNameAndType(String name, ClosingReasonType type)
			throws BasePersistenceException;

}
