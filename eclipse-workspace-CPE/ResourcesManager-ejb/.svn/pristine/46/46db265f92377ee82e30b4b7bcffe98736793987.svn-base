package com.millicom.rm.ejb.manager.business;

import javax.ejb.Stateless;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;

import com.millicom.rm.ejb.manager.ManagerPersistence;
import com.millicom.rm.entity.business.OgmError;
import com.millicom.rm.interfaces.manager.business.IManagerOgmErrorRemote;

/**
 * @author stefanini
 *
 */
@Stateless(mappedName="managerOgmErrorBean")
public class ManagerOgmErrorBean  extends ManagerPersistence<OgmError> implements IManagerOgmErrorRemote{

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	/**
	 * The em attribute
	 */
	@PersistenceContext(unitName = "RESOURCES_MANAGER")
	private EntityManager em;

	@Override
	protected EntityManager getEntityManager() {		
		return em;
	}

}
