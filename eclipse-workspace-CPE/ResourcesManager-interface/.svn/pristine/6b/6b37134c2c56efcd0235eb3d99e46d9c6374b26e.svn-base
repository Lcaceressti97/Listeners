package com.millicom.rm.interfaces.manager.security;

import java.util.List;

import javax.ejb.Remote;

import com.millicom.rm.api.exceptions.BasePersistenceException;
import com.millicom.rm.entity.security.Role;
import com.millicom.rm.entity.security.User;
import com.millicom.rm.interfaces.manager.IManagerPersistence;

/**
 * @author gquinones
 *
 */
@Remote
public interface IManagerRoleRemote extends IManagerPersistence<Role>{
	
	/**
	 * @param role
	 * @return
	 * @throws BasePersistenceException
	 */
	public Boolean existRole(Role role) throws BasePersistenceException;
	
	
	/**
	 * @param user
	 * @return
	 * @throws BasePersistenceException
	 */
	public List<Role> getRolesByUser(User user) throws BasePersistenceException;

}
