package com.millicom.rm.interfaces.manager.security;

import javax.ejb.Remote;

import com.millicom.rm.entity.security.ModuleSystem;
import com.millicom.rm.interfaces.manager.IManagerPersistence;

/**
 * 
 * @author stefanini
 *
 */
@Remote
public interface IManagerModuleRemote extends IManagerPersistence<ModuleSystem>{

}
