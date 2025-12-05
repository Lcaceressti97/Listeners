package com.millicom.rm.ejb.manager.business;

import javax.ejb.Stateless;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;

import com.millicom.rm.ejb.manager.ManagerPersistence;
import com.millicom.rm.entity.business.EngineerStatus;
import com.millicom.rm.interfaces.manager.business.IManagerEngineerStatusRemote;

/**
 * Session Bean implementation class ManagerEngineerStatusBean
 * @author stefanini
 */
@Stateless(mappedName = "managerEngineerStatusBean")
public class ManagerEngineerStatusBean extends ManagerPersistence<EngineerStatus> implements IManagerEngineerStatusRemote {

	/**
	 * The serialVersionUID attribute
	 */
	private static final long serialVersionUID = 1L;

	/**
	 * The em attribute
	 */
	@PersistenceContext(unitName = "RESOURCES_MANAGER")
	private EntityManager em;

	/*
	 * (non-Javadoc)
	 * 
	 * @see
	 * com.millicom.rm.api.persistence.ManagerPersistence#getEntityManager()
	 */
	@Override
	protected EntityManager getEntityManager() {
		return em;
	}
}
