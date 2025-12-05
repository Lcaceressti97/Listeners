package com.millicom.rm.ejb.manager.business;

import javax.ejb.Stateless;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;

import com.millicom.rm.api.logger.RMLogger;
import com.millicom.rm.api.logger.RMLoggerFactory;
import com.millicom.rm.ejb.manager.ManagerPersistence;
import com.millicom.rm.entity.business.ShippingTechnician;
import com.millicom.rm.interfaces.manager.business.IManagerShippingTechnicianRemote;

/**
 * ManagerShippingTechnician.
 *
 * @author eaberrio@stefanini.com
 * @version 1.0
 * @since 29-ago-2016 14:14:29 2016
 */
@Stateless(mappedName = "managerShippingTechnicianBean")
public class ManagerShippingTechnician extends ManagerPersistence<ShippingTechnician> implements IManagerShippingTechnicianRemote {

	/** Attribute that determine a Constant of serialVersionUID. */
	private static final long serialVersionUID = 1L;
	
	/** The em attribute. */
	@PersistenceContext(unitName = "RESOURCES_MANAGER")
	private EntityManager em;
	
	/**
	 * The logger.
	 */
	private static RMLogger logger = RMLoggerFactory
			.getLogger(ManagerShippingTechnician.class);

	/* (non-Javadoc)
	 * @see com.millicom.rm.ejb.manager.ManagerPersistence#getEntityManager()
	 */
	@Override
	protected EntityManager getEntityManager() {
		return em;
	}	
}
