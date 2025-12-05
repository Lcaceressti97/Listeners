/**
 * 
 */
package com.millicom.rm.interfaces.manager.business;

import java.io.Serializable;
import java.util.List;

import javax.ejb.Remote;

import com.millicom.rm.api.exceptions.BasePersistenceException;
import com.millicom.rm.entity.business.LaborType;
import com.millicom.rm.entity.business.Provider;
import com.millicom.rm.interfaces.manager.IManagerPersistence;

/**
 * @author stefanini
 * 
 */
@Remote
public interface IManagerProviderRemote extends IManagerPersistence<Provider> {

	/**
	 * Validates if a provider's item is used by another provider
	 * @param provider
	 * @param item
	 * @param itemValue
	 * @return
	 * @throws BasePersistenceException
	 */
	public Boolean existProviderItem(Provider provider, String item,
			Serializable itemValue) throws BasePersistenceException;

	/**
	 * Gets a provider according to its name
	 * @param providerName
	 * @return
	 * @throws BasePersistenceException 
	 */
	public Provider getProviderByName(String providerName) throws BasePersistenceException;
	
	/**
	 * Gets list of providers by a laborType
	 * 
	 * @param laborType
	 * @return
	 * @throws BasePersistenceException
	 */
	public List<Provider> getProvidersByLaborType(LaborType laborType) throws BasePersistenceException;

	/**
	 * Exist provider email.
	 *
	 * @param provider the provider
	 * @param email the email
	 * @return the boolean
	 * @throws BasePersistenceException the base persistence exception
	 */
	Boolean existProviderEmail(Provider provider, Serializable email) throws BasePersistenceException;
	
	/**
	 * @param userName
	 * @return
	 */
	public Provider getProviderByUserName(String userName);
	
	/**
	 * @return
	 */
	public List<Provider> getProvidersNoWerehouseMaterial();
	
	/**
	 * Gets the warehouse material supervisor.
	 *
	 * @return the warehouse material supervisor
	 * @throws BasePersistenceException 
	 */
	public Provider getWarehouseMaterialSupervisor() throws BasePersistenceException;
	
	/**
	 * Gets global supervisor if exists
	 * 
	 * @return null if there is not a global supervisor
	 * @throws BasePersistenceException
	 */
	public Provider getSupervisor() throws BasePersistenceException;
	
	/**
	 * Gets the supervisor of provider
	 * 
	 * @param provider
	 * @return null if provider haven't supervisor 
	 * @throws BasePersistenceException
	 */
	public Provider getSupervisor(Provider provider) throws BasePersistenceException;
	
	/**
	 * Gets the name of the provider
	 * 
	 * @param providerId
	 * @return
	 * @throws BasePersistenceException
	 */
	public String getProviderName(Long providerId);
	
	/**
	 * Gets all providers by supervisor
	 * 
	 * @param supervisor
	 * @return
	 * @throws BasePersistenceException
	 */
	public List<Provider> getProvidersBySupervisor(Provider supervisor) throws BasePersistenceException;

}
