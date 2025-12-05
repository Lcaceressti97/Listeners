package com.millicom.rm.ejb.manager.business;

import javax.ejb.Stateless;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;

import com.millicom.rm.api.logger.RMLogger;
import com.millicom.rm.api.logger.RMLoggerFactory;
import com.millicom.rm.ejb.manager.ManagerPersistence;
import com.millicom.rm.entity.business.ShippingTechnicianMaterial;
import com.millicom.rm.interfaces.manager.business.IManagerShippingTechnicianMaterialRemote;

/**
 * ManagerShippingTechnicianMaterial.
 *
 * @author eaberrio@stefanini.com
 * @version 1.0
 * @since 31-ago-2016 11:26:51 2016
 */
@Stateless(mappedName = "managerShippingTechnicianMaterialBean")
public class ManagerShippingTechnicianMaterial extends ManagerPersistence<ShippingTechnicianMaterial>
		implements IManagerShippingTechnicianMaterialRemote {

	/** The em attribute. */
	@PersistenceContext(unitName = "RESOURCES_MANAGER")
	private EntityManager em;

	/**
	 * The logger.
	 */
	private static RMLogger logger = RMLoggerFactory.getLogger(ManagerShippingTechnician.class);

	/** Attribute that determine a Constant of serialVersionUID. */
	private static final long serialVersionUID = 1L;

	/*
	 * (non-Javadoc)
	 * 
	 * @see com.millicom.rm.ejb.manager.ManagerPersistence#getEntityManager()
	 */
	@Override
	protected EntityManager getEntityManager() {
		return em;
	}

}
