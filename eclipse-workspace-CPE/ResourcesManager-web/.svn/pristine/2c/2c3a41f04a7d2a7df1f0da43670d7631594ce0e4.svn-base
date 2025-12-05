package com.millicom.rm.web.beans.business.reportMaterials;

import java.io.Serializable;

import com.millicom.rm.entity.business.WarehouseMaterial;
import com.millicom.rm.interfaces.lookup.HandlerLookupEjb;
import com.millicom.rm.interfaces.manager.IManagerPersistence;
import com.millicom.rm.web.common.ListDataModelEditable;


/**
 * 
 * @author stefanini
 *
 */
public class ReportMaterialsList extends ListDataModelEditable<WarehouseMaterial> implements Serializable{

	/**
	 * The serialVersionUID
	 */
	private static final long serialVersionUID = 1L;

	/**
	 * 
	 */
	public ReportMaterialsList() {
		super();
	}

	/**
	 * @param showData
	 * @param showNewRow
	 */
	public ReportMaterialsList(Boolean showData, Boolean showNewRow) {
		super(showData, showNewRow);
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see com.millicom.rm.web.common.DataModel#loadData(java.util.Map,
	 * java.util.List, java.util.List, java.lang.Integer, java.lang.Integer)
	 */
	@Override
	protected IManagerPersistence<WarehouseMaterial> getManagerPersistence() {
		return HandlerLookupEjb.getWarehouseMaterial();
	}

}
