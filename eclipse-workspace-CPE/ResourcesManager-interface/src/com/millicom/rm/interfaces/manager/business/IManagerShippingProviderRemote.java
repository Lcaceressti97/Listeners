package com.millicom.rm.interfaces.manager.business;

import java.util.List;

import javax.ejb.Remote;

import com.millicom.rm.entity.business.ShippingProvider;
import com.millicom.rm.entity.business.WarehouseMaterial;
import com.millicom.rm.interfaces.manager.IManagerPersistence;

@Remote
public interface IManagerShippingProviderRemote  extends IManagerPersistence<ShippingProvider> {
	
	public Long nextShippingId();
	
	public void persistWarehouseMaterialShipping(List<WarehouseMaterial> materials, ShippingProvider shippinProvider);

}
