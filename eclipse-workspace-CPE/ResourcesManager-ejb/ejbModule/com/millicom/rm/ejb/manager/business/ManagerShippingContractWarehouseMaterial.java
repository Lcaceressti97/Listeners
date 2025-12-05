package com.millicom.rm.ejb.manager.business;

import javax.ejb.Stateless;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;

import com.millicom.rm.api.logger.RMLogger;
import com.millicom.rm.api.logger.RMLoggerFactory;
import com.millicom.rm.ejb.manager.ManagerPersistence;
import com.millicom.rm.entity.business.ShippingContractWarehouseMaterial;
import com.millicom.rm.interfaces.manager.business.IManagerShippingContractorMaterialRemote;

/**
 * ManagerShippingContractWarehouseMaterial.
 *
 * @author eaberrio@stefanini.com
 * @version 1.0
 * @since 31-ago-2016 11:23:58 2016
 */
@Stateless(mappedName = "managerShippingContractWarehouseMaterialBean")
public class ManagerShippingContractWarehouseMaterial extends ManagerPersistence<ShippingContractWarehouseMaterial> implements IManagerShippingContractorMaterialRemote {
	
	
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
