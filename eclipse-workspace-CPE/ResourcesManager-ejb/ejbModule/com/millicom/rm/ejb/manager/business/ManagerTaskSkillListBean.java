package com.millicom.rm.ejb.manager.business;

import javax.ejb.Stateless;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;

import com.millicom.rm.ejb.manager.ManagerPersistence;
import com.millicom.rm.entity.business.TaskSkillList;
import com.millicom.rm.interfaces.manager.business.IManagerTaskSkillListRemote;

/**
 * Session Bean implementation class ManagerTaskSkillListBean
 * 
 * @author stefanini
 */
@Stateless(mappedName = "managerTaskSkillListBean")
public class ManagerTaskSkillListBean extends ManagerPersistence<TaskSkillList>
		implements IManagerTaskSkillListRemote {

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
	public ManagerTaskSkillListBean() {
		
	}

}
