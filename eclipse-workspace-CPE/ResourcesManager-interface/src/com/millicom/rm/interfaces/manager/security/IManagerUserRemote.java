package com.millicom.rm.interfaces.manager.security;

import javax.ejb.Remote;

import com.millicom.rm.api.exceptions.BasePersistenceException;
import com.millicom.rm.entity.security.User;
import com.millicom.rm.interfaces.manager.IManagerPersistence;

/**
 * 
 * @author gquinones
 *
 */
@Remote
public interface IManagerUserRemote extends IManagerPersistence<User> {

	/**
	 * Gets the user according to its user name
	 * 
	 * @param username
	 * @return use
	 * @throws BasePersistenceException
	 */
	public User getUser(String username) throws BasePersistenceException;

	/**
	 * Validates if a user exist
	 * 
	 * @param idUser
	 * @param password
	 * @return
	 * @throws BasePersistenceException
	 */
	public Boolean existUser(Long idUser, String password)
			throws BasePersistenceException;

	/**
	 * 
	 * @param username
	 * @return
	 * @throws BasePersistenceException
	 */
	public Boolean existUsername(String username)
			throws BasePersistenceException;

	/**
	 * 
	 * @param user
	 * @return
	 * @throws BasePersistenceException
	 */
	public Boolean existEmailUser(User user) throws BasePersistenceException;

}
