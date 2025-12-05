package com.millicom.rm.ejb.manager.business;

import javax.ejb.Stateless;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;

import com.millicom.rm.ejb.manager.ManagerPersistence;
import com.millicom.rm.entity.business.TaskEngineer;
import com.millicom.rm.interfaces.manager.business.IManagerTaskEngineerRemote;

/**
 * Session Bean implementation class ManagerTaskEngineerBean
 * 
 * @author stefanini
 */
@Stateless(mappedName = "managerTaskEngineerBean")
public class ManagerTaskEngineerBean extends ManagerPersistence<TaskEngineer>
		implements IManagerTaskEngineerRemote {
	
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


	/**
	 * Default constructor.
	 */
	public ManagerTaskEngineerBean() {
		
	}

}
