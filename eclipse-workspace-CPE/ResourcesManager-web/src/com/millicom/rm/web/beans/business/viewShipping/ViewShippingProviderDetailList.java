/*
 * Classname: ViewShippingProviderDetailList.java
 * @version 1/03/2017
 * Copyright (c) Millicom
 */
package com.millicom.rm.web.beans.business.viewShipping;

import com.millicom.rm.entity.business.ShippingContractWarehouseMaterial;
import com.millicom.rm.interfaces.lookup.HandlerLookupEjb;
import com.millicom.rm.interfaces.manager.IManagerPersistence;
import com.millicom.rm.web.common.ListDataModelFilterable;

/**
 * The Class ViewShippingProviderDetailList.
 */
public class ViewShippingProviderDetailList extends
		ListDataModelFilterable<ShippingContractWarehouseMaterial> {

	/**
	 * The Constant serialVersionUID.
	 */
	private static final long serialVersionUID = 1L;

	/**
	 * Instantiates a new view shipping provider detail list.
	 */
	public ViewShippingProviderDetailList() {
		super();
	}

	/**
	 * Instantiates a new view shipping provider detail list.
	 *
	 * @param showData
	 *            the show data
	 */
	public ViewShippingProviderDetailList(Boolean showData) {
		super(showData);
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see com.millicom.rm.web.common.DataModel#getManagerPersistence()
	 */
	@Override
	protected IManagerPersistence<ShippingContractWarehouseMaterial> getManagerPersistence() {
		return HandlerLookupEjb.getShippingContractorMaterialManager();
	}

}
