package com.millicom.rm.interfaces.manager.security;

import java.util.List;

import javax.ejb.Remote;

import com.millicom.rm.api.exceptions.BasePersistenceException;
import com.millicom.rm.entity.security.Password;
import com.millicom.rm.entity.security.User;
import com.millicom.rm.interfaces.manager.IManagerPersistence;

@Remote
public interface IManagerPasswordRemote extends IManagerPersistence<Password>{
	
	/**
	 * @param currentPassword
	 * @param user
	 * @return
	 */
	public Boolean isCurrentPassword(String currentPassword, User user) throws BasePersistenceException;
	
	/**
	 * @param user
	 * @return
	 */
	public List<Password> getPasswordsByUser(User user) throws BasePersistenceException;
	
	/**
	 * @param user
	 * @return
	 * @throws BasePersistenceException
	 */
	public Boolean hasPassword(User user) throws BasePersistenceException;
	

}
