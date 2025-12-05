package com.millicom.rm.ejb.manager.security;

import javax.ejb.Stateless;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;

import com.millicom.rm.ejb.manager.ManagerPersistence;
import com.millicom.rm.entity.security.ModuleSystem;
import com.millicom.rm.interfaces.manager.security.IManagerModuleRemote;

/**
 * @author gquinones
 *
 */
@Stateless(mappedName="managerModuleBean")
public class ManagerModuleBean extends ManagerPersistence<ModuleSystem> implements IManagerModuleRemote{
	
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
	 * @see com.millicom.rm.ejb.ManagerPersistence#getEntityManager()
	 */
	@Override
	protected EntityManager getEntityManager() {
		return entityManager;
	}
}
