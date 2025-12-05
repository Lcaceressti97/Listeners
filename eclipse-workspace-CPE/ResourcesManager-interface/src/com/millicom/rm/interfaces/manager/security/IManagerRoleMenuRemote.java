package com.millicom.rm.interfaces.manager.security;

import java.util.List;

import javax.ejb.Remote;

import com.millicom.rm.api.exceptions.BasePersistenceException;
import com.millicom.rm.entity.security.Menu;
import com.millicom.rm.entity.security.Role;
import com.millicom.rm.entity.security.RoleMenu;
import com.millicom.rm.entity.security.User;
import com.millicom.rm.interfaces.manager.IManagerPersistence;

/**
 * @author gquinones
 *
 */
@Remote
public interface IManagerRoleMenuRemote extends IManagerPersistence<RoleMenu>{
	
	
	/**
	 * @param role
	 * @param menu
	 * @return
	 * @throws BasePersistenceException
	 */
	public RoleMenu getRoleMenu(Role role, Menu menu) throws BasePersistenceException;
	
	
	/**
	 * @param user
	 * @return
	 * @throws BasePersistenceException
	 */
	public List<RoleMenu> getRoleMenuByUser(User user) throws BasePersistenceException;

}
