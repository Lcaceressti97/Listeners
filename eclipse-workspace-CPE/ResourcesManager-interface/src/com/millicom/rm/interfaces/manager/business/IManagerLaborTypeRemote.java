package com.millicom.rm.interfaces.manager.business;

import javax.ejb.Remote;

import com.millicom.rm.api.exceptions.BaseException;
import com.millicom.rm.api.exceptions.BasePersistenceException;
import com.millicom.rm.entity.business.LaborType;
import com.millicom.rm.interfaces.manager.IManagerPersistence;

@Remote
public interface IManagerLaborTypeRemote extends IManagerPersistence<LaborType> {
	
	/**
	 * Validates if exist a laborType with the same name
	 * 
	 * @param laborType
	 * @return
	 * @throws BasePersistenceException
	 */
	Boolean existName(LaborType laborType) throws BasePersistenceException;
	
	/**
	 * @param name
	 * @return
	 * @throws BasePersistenceException
	 */
	LaborType getLaborTypeByName(String name) throws BasePersistenceException;
	
	/**
	 * @param newLaborType
	 * @param oldLaborType
	 */
	void synchronizeData(LaborType newLaborType, LaborType oldLaborType);
	
	/**
	 * @return next code
	 * @throws BaseException 
	 */
	String nextLaborTypeCode() throws BaseException;
	
}
