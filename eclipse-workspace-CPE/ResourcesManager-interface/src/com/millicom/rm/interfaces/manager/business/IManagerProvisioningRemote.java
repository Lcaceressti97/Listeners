package com.millicom.rm.interfaces.manager.business;

import java.util.List;

import javax.ejb.Remote;

import com.millicom.rm.api.exceptions.BasePersistenceException;
import com.millicom.rm.entity.business.Provisioning;
import com.millicom.rm.interfaces.manager.IManagerPersistence;

/**
 * 
 * @author stefanini
 *
 */
@Remote
public interface IManagerProvisioningRemote extends IManagerPersistence<Provisioning> {
	
	/**
	 * Return provisioning list by warehouse material {id}
	 * 
	 * @param id
	 * @return
	 */
	public List<Provisioning> getProvisioningListByWarehouseMaterial(Long id) throws BasePersistenceException;
	
}
