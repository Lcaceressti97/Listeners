package com.millicom.rm.ejb.manager.audit;

import javax.ejb.Stateless;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;

import com.millicom.rm.ejb.manager.ManagerPersistence;
import com.millicom.rm.entity.audit.WSAuditMaster;
import com.millicom.rm.interfaces.manager.audit.IManagerWSAuditMasterRemote;

/**
 * Session Bean implementation class ManagerWSAuditMasterBean
 * 
 * @author stefanini
 */
@Stateless(mappedName = "managerWSAuditMasterBean")
public class ManagerWSAuditMasterBean extends ManagerPersistence<WSAuditMaster> implements IManagerWSAuditMasterRemote {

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
