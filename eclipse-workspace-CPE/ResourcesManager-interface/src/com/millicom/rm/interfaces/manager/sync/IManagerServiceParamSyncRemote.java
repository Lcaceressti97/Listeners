package com.millicom.rm.interfaces.manager.sync;

import java.util.List;

import javax.ejb.Remote;

import com.millicom.rm.api.exceptions.BasePersistenceException;
import com.millicom.rm.entity.sync.ServiceParamSync;
import com.millicom.rm.interfaces.manager.IManagerPersistence;

/**
 * 
 * @author stefanini
 *
 */
@Remote
public interface IManagerServiceParamSyncRemote extends IManagerPersistence<ServiceParamSync>{
	
	/**
	 * 
	 */
	public List<ServiceParamSync> getListServiceParamsSync(Long idServiceSync) throws BasePersistenceException;

}
