package com.millicom.rm.interfaces.manager.sync;

import javax.ejb.Remote;

import com.millicom.rm.entity.sync.ServiceSync;
import com.millicom.rm.interfaces.manager.IManagerPersistence;

/**
 * 
 * @author stefanini
 *
 */
@Remote
public interface IManagerServiceSyncRemote extends IManagerPersistence<ServiceSync>{

}
