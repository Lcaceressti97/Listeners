/*
 * Classname: ManualDownloadWarehouseMaterialList.java
 * @version 1/03/2017
 * Copyright (c) Millicom
 */
package com.millicom.rm.web.beans.business.manualDownload;

import java.io.Serializable;
import java.util.List;

import com.millicom.rm.entity.business.WarehouseMaterial;
import com.millicom.rm.interfaces.manager.IManagerPersistence;
import com.millicom.rm.web.common.ListDataModelFilterable;


/**
 * The Class ManualDownloadWarehouseMaterialList.
 */
public class ManualDownloadWarehouseMaterialList extends ListDataModelFilterable<WarehouseMaterial> implements Serializable {

	/**
	 * The Constant serialVersionUID.
	 */
	private static final long serialVersionUID = 1L;
	
	/**
	 * Instantiates a new manual download warehouse material list.
	 *
	 * @param resultList
	 *            the result list
	 */
	public ManualDownloadWarehouseMaterialList(List<WarehouseMaterial> resultList) {
		super(resultList);
	}

	/* (non-Javadoc)
	 * @see com.millicom.rm.web.common.DataModel#getManagerPersistence()
	 */
	@Override
	protected IManagerPersistence<WarehouseMaterial> getManagerPersistence() {
		return null;
	}
}
