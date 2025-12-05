package com.millicom.rm.ejb.manager.business;

import com.millicom.rm.ejb.manager.ManagerPersistence;
import com.millicom.rm.entity.business.TaskSkill;
import com.millicom.rm.interfaces.manager.business.IManagerTaskSkillRemote;

import javax.ejb.Stateless;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;

/**
 * Session Bean implementation class ManagerTaskSkillBean
 * 
 * @author stefanini
 */
@Stateless(mappedName = "managerTaskSkillBean")
public class ManagerTaskSkillBean extends ManagerPersistence<TaskSkill>
		implements IManagerTaskSkillRemote {
	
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
	public ManagerTaskSkillBean() {
		
	}

}
