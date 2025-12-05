package com.millicom.rm.interfaces.manager.business;

import javax.ejb.Remote;

import com.millicom.rm.entity.business.OgmError;
import com.millicom.rm.interfaces.manager.IManagerPersistence;

/**
 * @author stefanini
 * 
 */
@Remote
public interface IManagerOgmErrorRemote extends IManagerPersistence<OgmError>{

}
