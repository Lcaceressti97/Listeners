/*
 * Classname: ViewProviderShippingList.java
 * @version 1/03/2017
 * Copyright (c) Millicom
 */
package com.millicom.rm.web.beans.business.viewShipping;

import com.millicom.rm.entity.business.ShippingProvider;
import com.millicom.rm.interfaces.lookup.HandlerLookupEjb;
import com.millicom.rm.interfaces.manager.IManagerPersistence;
import com.millicom.rm.web.common.ListDataModelFilterable;

/**
 * The Class ViewProviderShippingList.
 */
public class ViewProviderShippingList extends
		ListDataModelFilterable<ShippingProvider> {

	/**
	 * The Constant serialVersionUID.
	 */
	private static final long serialVersionUID = 1L;

	/**
	 * Instantiates a new view provider shipping list.
	 */
	public ViewProviderShippingList() {
		super();
	}

	/**
	 * Instantiates a new view provider shipping list.
	 *
	 * @param showData
	 *            the show data
	 */
	public ViewProviderShippingList(Boolean showData) {
		super(showData);
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see com.millicom.rm.web.common.DataModel#getManagerPersistence()
	 */
	@Override
	protected IManagerPersistence<ShippingProvider> getManagerPersistence() {
		return HandlerLookupEjb.getShippingProviderManager();
	}

}
