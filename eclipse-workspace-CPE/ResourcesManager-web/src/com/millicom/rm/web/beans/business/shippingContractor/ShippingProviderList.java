package com.millicom.rm.web.beans.business.shippingContractor;

import com.millicom.rm.entity.business.ShippingProvider;
import com.millicom.rm.interfaces.lookup.HandlerLookupEjb;
import com.millicom.rm.interfaces.manager.IManagerPersistence;
import com.millicom.rm.interfaces.manager.business.IManagerShippingProviderRemote;
import com.millicom.rm.web.common.ListDataModelEditable;


public class ShippingProviderList extends ListDataModelEditable<ShippingProvider> {

	/**
	 * 
	 */
	private static final long serialVersionUID = -1147045036088523974L;

	@Override
	protected IManagerPersistence<ShippingProvider> getManagerPersistence() {
		return (IManagerShippingProviderRemote)HandlerLookupEjb.getManagerInstance("managerShippingProviderBean", IManagerShippingProviderRemote.class);
	}

}
