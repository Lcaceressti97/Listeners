package com.millicom.rm.interfaces.manager.business;

import java.util.List;

import javax.ejb.Remote;

import com.millicom.rm.api.exceptions.BasePersistenceException;
import com.millicom.rm.entity.business.Provider;
import com.millicom.rm.entity.business.SupervisorProvider;
import com.millicom.rm.interfaces.manager.IManagerPersistence;

/**
 * @author stefanini
 * 
 */
@Remote
public interface IManagerSupervisorProviderRemote extends IManagerPersistence<SupervisorProvider> {
	
	/**
	 * Gets all active providers with their supervisors
	 * Providers without supervisor are in list supervisor = new Provider(-1)
	 * 
	 * @return
	 * @throws BasePersistenceException
	 */
	public List<SupervisorProvider> getAllProviders() throws BasePersistenceException;
	
	/**
	 * Gets the relationship between supervisor and provider
	 * 
	 * @param supervisor
	 * @param provider
	 * @return
	 */
	public SupervisorProvider getSupervisorProvider(Provider supervisor, Provider provider) throws BasePersistenceException;
	
	/**
	 * Gets the relationships by provider
	 * 
	 * @param provider
	 * @return
	 * @throws BasePersistenceException
	 */
	public SupervisorProvider getSupervisor(Provider provider) throws BasePersistenceException;
	
}
