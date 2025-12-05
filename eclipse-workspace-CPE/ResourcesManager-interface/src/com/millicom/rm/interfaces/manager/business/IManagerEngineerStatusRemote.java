package com.millicom.rm.interfaces.manager.business;

import javax.ejb.Remote;

import com.millicom.rm.entity.business.EngineerStatus;
import com.millicom.rm.interfaces.manager.IManagerPersistence;

/**
 * 
 * @author stefanini
 *
 */
@Remote
public interface IManagerEngineerStatusRemote extends
		IManagerPersistence<EngineerStatus> {

}
