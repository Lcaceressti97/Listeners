package com.millicom.rm.interfaces.manager.security;

import java.util.List;

import javax.ejb.Remote;

import com.millicom.rm.api.exceptions.BasePersistenceException;
import com.millicom.rm.entity.security.ActionMenu;
import com.millicom.rm.interfaces.manager.IManagerPersistence;

/**
 * @author gquinones
 *
 */
@Remote
public interface IManagerActionMenuRemote extends IManagerPersistence<ActionMenu>{
	
	/**
	 * @return
	 * @throws BasePersistenceException
	 */
	public List<ActionMenu> getActionsNotAssigned() throws BasePersistenceException;

}
