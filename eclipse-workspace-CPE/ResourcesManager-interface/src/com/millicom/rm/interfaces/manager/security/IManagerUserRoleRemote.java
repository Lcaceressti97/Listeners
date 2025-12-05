package com.millicom.rm.interfaces.manager.security;

import javax.ejb.Remote;

import com.millicom.rm.api.exceptions.BasePersistenceException;
import com.millicom.rm.entity.security.Role;
import com.millicom.rm.entity.security.User;
import com.millicom.rm.entity.security.UserRole;
import com.millicom.rm.interfaces.manager.IManagerPersistence;

/**
 * @author gquinones
 *
 */
@Remote
public interface IManagerUserRoleRemote extends IManagerPersistence<UserRole>{
	
	/**
	 * @param user
	 * @param role
	 * @return
	 * @throws BasePersistenceException
	 */
	public UserRole getUserRole(User user, Role role) throws BasePersistenceException;

}
