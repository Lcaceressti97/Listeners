package com.millicom.rm.interfaces.manager.security;

import java.util.List;

import javax.ejb.Remote;

import com.millicom.rm.api.exceptions.BasePersistenceException;
import com.millicom.rm.entity.security.Menu;
import com.millicom.rm.entity.security.Role;
import com.millicom.rm.interfaces.manager.IManagerPersistence;

/**
 * @author gquinones
 *
 */
@Remote
public interface IManagerMenuRemote extends IManagerPersistence<Menu>{
	
	/**
	 * @return
	 * @throws BasePersistenceException
	 */
	public List<Menu> getMenus() throws BasePersistenceException;
	
	/**
	 * @return
	 * @throws BasePersistenceException
	 */
	public List<Menu> getParentMenu() throws BasePersistenceException;
	
	/**
	 * @param menu
	 * @return
	 * @throws BasePersistenceException
	 */
	public Boolean existMenu(Menu menu) throws BasePersistenceException;
	
	
	/**
	 * @return
	 * @throws BasePersistenceException
	 */
	public List<Menu> getMenusByRole(Role role)throws BasePersistenceException;

}
