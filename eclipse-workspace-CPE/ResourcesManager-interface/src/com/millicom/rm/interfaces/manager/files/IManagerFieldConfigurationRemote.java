package com.millicom.rm.interfaces.manager.files;

import java.util.List;
import java.util.Map;

import javax.ejb.Remote;

import com.millicom.rm.api.exceptions.BasePersistenceException;
import com.millicom.rm.entity.files.FieldConfiguration;
import com.millicom.rm.entity.files.RowConfiguration;
import com.millicom.rm.interfaces.manager.IManagerPersistence;

/**
 * 
 * @author gquinones
 * 
 */
@Remote
public interface IManagerFieldConfigurationRemote extends IManagerPersistence<FieldConfiguration> {
	
	/**
	 * @param rowConfiguration
	 * @return
	 */
	public List<FieldConfiguration> getFieldConfigurationList(RowConfiguration rowConfiguration) throws BasePersistenceException;

	/**
	 * @param rowsConfiguration
	 * @return
	 */
	public Map<RowConfiguration, List<FieldConfiguration>> getMapFileConfiguration(List<RowConfiguration> rowsConfiguration) throws BasePersistenceException;
	
	/**
	 * @param fieldConfiguration
	 * @return
	 * @throws BasePersistenceException
	 */
	public Boolean existFieldConfiguration(FieldConfiguration fieldConfiguration) throws BasePersistenceException;
	
	
	/**
	 * @param rowConfig
	 * @return
	 */
	public List<Object> getAttributesAssigned(RowConfiguration rowConfig) throws BasePersistenceException;
}
