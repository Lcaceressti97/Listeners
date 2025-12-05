package com.millicom.rm.ejb.manager.business;

import java.math.BigDecimal;
import java.util.List;

import javax.ejb.Stateless;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;

import org.apache.commons.lang.math.NumberUtils;

import com.millicom.rm.api.enums.EnumStatus;
import com.millicom.rm.api.logger.RMLogger;
import com.millicom.rm.api.logger.RMLoggerFactory;
import com.millicom.rm.ejb.manager.ManagerPersistence;
import com.millicom.rm.entity.business.ShippingContractWarehouseMaterial;
import com.millicom.rm.entity.business.ShippingProvider;
import com.millicom.rm.entity.business.WarehouseMaterial;
import com.millicom.rm.interfaces.manager.business.IManagerShippingProviderRemote;

@Stateless(mappedName = "managerShippingProviderBean")
public class ManagerShippingProvider extends ManagerPersistence<ShippingProvider> implements IManagerShippingProviderRemote {

	/**
	 * 
	 */
	private static final long serialVersionUID = 2031209257529210175L;

	/**
	 * The em attribute
	 */
	@PersistenceContext(unitName = "RESOURCES_MANAGER")
	private EntityManager em;
	
	/**
	 * The logger.
	 */
	private static RMLogger logger = RMLoggerFactory
			.getLogger(ManagerShippingProvider.class);

	@Override
	protected EntityManager getEntityManager() {
		return em;
	}

	public Long nextShippingId() {
		try {
			BigDecimal c = (BigDecimal) em.createNativeQuery("SELECT MAX(ID) FROM RM_SHIPPING_PROVIDER").getSingleResult();
			
			if(c == null){
				return NumberUtils.LONG_ONE;
			}
			
			return c.longValue() + NumberUtils.LONG_ONE;
		} catch (Exception e) {
			logger.error("Error al consultar el id "+e.getMessage(), e);
			return NumberUtils.LONG_ZERO;
		}
	}
	
	public void persistWarehouseMaterialShipping(List<WarehouseMaterial> materials, ShippingProvider shippinProvider){
		
		for (WarehouseMaterial warehouseMaterial : materials) {
			
			ShippingContractWarehouseMaterial m = new ShippingContractWarehouseMaterial();
			m.setQuantity(warehouseMaterial.getAvailable());
			m.setStatus(EnumStatus.ACTIVE);
			m.setShippingProvider(shippinProvider);
			m.setWarehouseMaterial(warehouseMaterial);
			
			warehouseMaterial.setQuantity(null);
			
			em.persist(m);
		}
	}
	
	
	

}
