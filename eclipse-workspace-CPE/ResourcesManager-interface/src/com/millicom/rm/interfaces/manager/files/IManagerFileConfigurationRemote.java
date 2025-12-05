package com.millicom.rm.interfaces.manager.files;

import javax.ejb.Remote;

import com.millicom.rm.api.exceptions.BasePersistenceException;
import com.millicom.rm.entity.files.FileConfiguration;
import com.millicom.rm.interfaces.manager.IManagerPersistence;

/**
 * 
 * @author gquinones
 * 
 */
@Remote
public interface IManagerFileConfigurationRemote extends IManagerPersistence<FileConfiguration> {
	
	/**
	 * @param fileConfig
	 * @return
	 * @throws BasePersistenceException
	 */
	public Boolean existFileConfig(FileConfiguration fileConfig) throws BasePersistenceException;
	
	
	/**
	 * @param fileName
	 * @param fileFormat
	 * @return
	 * @throws BasePersistenceException
	 */
	public FileConfiguration getFileConfiguration(String fileName) throws BasePersistenceException;

}
