/*
 * Classname: ViewShippingTechnicianDetailList.java
 * @version 1/03/2017
 * Copyright (c) Millicom
 */
package com.millicom.rm.web.beans.business.viewShipping;


import com.millicom.rm.entity.business.ShippingTechnicianMaterial;
import com.millicom.rm.interfaces.lookup.HandlerLookupEjb;
import com.millicom.rm.interfaces.manager.IManagerPersistence;
import com.millicom.rm.web.common.ListDataModelFilterable;

/**
 * The Class ViewShippingTechnicianDetailList.
 */
public class ViewShippingTechnicianDetailList extends ListDataModelFilterable<ShippingTechnicianMaterial> {

	/**
	 * The Constant serialVersionUID.
	 */
	private static final long serialVersionUID = 1L;


	/**
	 * Instantiates a new view shipping technician detail list.
	 */
	public ViewShippingTechnicianDetailList() {
		super();
	}


	/**
	 * Instantiates a new view shipping technician detail list.
	 *
	 * @param showData
	 *            the show data
	 */
	public ViewShippingTechnicianDetailList(Boolean showData) {
		super(showData);
	}

	/* (non-Javadoc)
	 * @see com.millicom.rm.web.common.DataModel#getManagerPersistence()
	 */
	@Override
	protected IManagerPersistence<ShippingTechnicianMaterial> getManagerPersistence() {
		return HandlerLookupEjb.getShippingTechnicianMaterialManager();
	}


}
