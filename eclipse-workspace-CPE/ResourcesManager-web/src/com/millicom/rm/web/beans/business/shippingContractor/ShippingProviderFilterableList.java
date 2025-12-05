/*
 * Classname: ShippingProviderFilterableList.java
 * @version 27/02/2017
 * Copyright (c) Millicom
 */
package com.millicom.rm.web.beans.business.shippingContractor;

import com.millicom.rm.entity.business.ShippingProvider;
import com.millicom.rm.interfaces.lookup.HandlerLookupEjb;
import com.millicom.rm.interfaces.manager.IManagerPersistence;
import com.millicom.rm.interfaces.manager.business.IManagerShippingProviderRemote;
import com.millicom.rm.web.common.ListDataModelFilterable;

/**
 * The Class ShippingProviderFilterableList.
 */
public class ShippingProviderFilterableList extends ListDataModelFilterable<ShippingProvider> {

	/**
	 * The Constant serialVersionUID.
	 */
	private static final long serialVersionUID = -1057156116574756128L;

	/* (non-Javadoc)
	 * @see com.millicom.rm.web.common.DataModel#getManagerPersistence()
	 */
	@Override
	protected IManagerPersistence<ShippingProvider> getManagerPersistence() {
		return (IManagerShippingProviderRemote)HandlerLookupEjb.getManagerInstance("managerShippingProviderBean", IManagerShippingProviderRemote.class);
	}

}
