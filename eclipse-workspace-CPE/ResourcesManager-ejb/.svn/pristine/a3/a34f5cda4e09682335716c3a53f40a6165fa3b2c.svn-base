package com.millicom.rm.ejb.manager.sync;

import javax.ejb.Stateless;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;

import com.millicom.rm.ejb.manager.ManagerPersistence;
import com.millicom.rm.entity.sync.ServiceSync;
import com.millicom.rm.interfaces.manager.sync.IManagerServiceSyncRemote;

/**
 * @author gquinones
 *
 */
@Stateless(mappedName = "managerServiceSyncBean")
public class ManagerServiceSyncBean extends ManagerPersistence<ServiceSync> implements IManagerServiceSyncRemote {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	
	/**
	 * 
	 */
	@PersistenceContext(unitName = "RESOURCES_MANAGER")
	private EntityManager entityManager;

	/* (non-Javadoc)
	 * @see com.millicom.rm.ejb.manager.ManagerPersistence#getEntityManager()
	 */
	@Override
	protected EntityManager getEntityManager() {
		return entityManager;
	}

}
