package com.millicom.rm.interfaces.manager.security;

import java.util.List;

import javax.ejb.Remote;

import com.millicom.rm.entity.security.Permission;
import com.millicom.rm.entity.security.RoleMenu;
import com.millicom.rm.entity.security.User;
import com.millicom.rm.interfaces.manager.IManagerPersistence;

/**
 * 
 * @author gquinones
 *
 */
@Remote
public interface IManagerPermissionRemote extends IManagerPersistence<Permission> {

	/**
	 * 
	 * @param idUser
	 * @return
	 */
	public List<Permission> getPermissionsUser(Long idUser);

	/**
	 * @param user
	 * @param roleMenu
	 * @return
	 */
	public Permission getPermission(User user, RoleMenu roleMenu);

}
