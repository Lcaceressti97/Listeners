package com.millicom.rm.interfaces.manager.files;

import java.util.List;

import javax.ejb.Remote;

import com.millicom.rm.api.exceptions.BasePersistenceException;
import com.millicom.rm.entity.files.FileConfiguration;
import com.millicom.rm.entity.files.RowConfiguration;
import com.millicom.rm.interfaces.manager.IManagerPersistence;

/**
 * 
 * @author gquinones
 * 
 */
@Remote
public interface IManagerRowConfigurationRemote extends IManagerPersistence<RowConfiguration> {

	/**
	 * @param fileConfiguration
	 * @return
	 */
	public List<RowConfiguration> getRowConfigurationList(FileConfiguration fileConfiguration);
	
	
	/**
	 * @param fileConfig
	 * @return
	 * @throws BasePersistenceException
	 */
	public Boolean existRowConfiguration(RowConfiguration rowConfiguration) throws BasePersistenceException;
}
