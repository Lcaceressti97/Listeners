/*
 * Classname: WarehouseMaterialLoadedList.java
 * @version 24/02/2017
 * Copyright (c) Millicom
 */
package com.millicom.rm.web.beans.business.shippingProvider;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

import org.apache.commons.lang.BooleanUtils;

import com.millicom.rm.api.enums.EnumStatus;
import com.millicom.rm.entity.business.WarehouseMaterial;
import com.millicom.rm.web.common.GenericDataModel;

/**
 * The Class WarehouseMaterialLoadedList.
 */
public class WarehouseMaterialLoadedList extends
		GenericDataModel<WarehouseMaterial> {

	/**
	 * The Constant serialVersionUID.
	 */
	private static final long serialVersionUID = 6576115701269747163L;

	/**
	 * The exclusive insertion activaded.
	 */
	private Boolean exclusiveInsertionActivaded = Boolean.TRUE;

	/**
	 * The single selection.
	 */
	private Boolean singleSelection = Boolean.FALSE;

	/**
	 * The show new row.
	 */
	private Boolean showNewRow = Boolean.TRUE;

	/**
	 * The obj new row.
	 */
	private WarehouseMaterial objNewRow;

	/**
	 * The search object.
	 */
	private WarehouseMaterial searchObject;
	
	/**
	 * The selected rows.
	 */
	private List<WarehouseMaterial> selectedRows;

	/**
	 * The selected items.
	 */
	private String[] selectedItems;

	/**
	 * Instantiates a new warehouse material loaded list.
	 *
	 * @param resultList
	 *            the result list
	 */
	public WarehouseMaterialLoadedList(List<WarehouseMaterial> resultList) {
		super(new ArrayList<WarehouseMaterial>(resultList), Boolean.TRUE);
		exclusiveInsertionActivaded = Boolean.FALSE;
		objNewRow = new WarehouseMaterial();
		objNewRow.setStatus(EnumStatus.ACTIVE);
		objNewRow.setIsLastTable(Boolean.TRUE);
		showNewRow = Boolean.TRUE;
	}


	/**
	 * Inits the exclusive insertion.
	 */
	public void initExclusiveInsertion() {
		exclusiveInsertionActivaded = true;
		searchObject = new WarehouseMaterial();
		searchObject.setIsLastTable(Boolean.TRUE);
		searchObject.setRow((short) 0);
	}

	/* (non-Javadoc)
	 * @see com.millicom.rm.web.common.GenericDataModel#getResultList()
	 */
	@Override
	public List<WarehouseMaterial> getResultList() {
		List<WarehouseMaterial> list = new ArrayList<WarehouseMaterial>(
				super.getResultList());

		if (showNewRow && !exclusiveInsertionActivaded) {
			for (Iterator<WarehouseMaterial> iterator = list.iterator(); iterator
					.hasNext();) {
				WarehouseMaterial warehouseMaterial = iterator.next();

				if (BooleanUtils.isTrue(warehouseMaterial.getIsLastTable())) {
					objNewRow = warehouseMaterial;
					iterator.remove();
				}

			}

			objNewRow.setRow((short) list.size());
			list.add(objNewRow);
		}

		if (list.isEmpty() && exclusiveInsertionActivaded) {
			list.add(searchObject);
		}

		return list;
	}

	/**
	 * Gets the material by row.
	 *
	 * @param row
	 *            the row
	 * @return the material by row
	 */
	public WarehouseMaterial getMaterialByRow(Short row) {
		List<WarehouseMaterial> list = getResultList();

		for (WarehouseMaterial warehouseMaterial : list) {
			if (warehouseMaterial.getRow().compareTo(row) == 0) {
				return warehouseMaterial;
			}
		}

		return null;
	}
	
	/**
	 * Gets the exclusive insertion activaded.
	 *
	 * @return the exclusive insertion activaded
	 */
	public Boolean getExclusiveInsertionActivaded() {
		return exclusiveInsertionActivaded;
	}

	/**
	 * Sets the exclusive insertion activaded.
	 *
	 * @param exclusiveInsertionActivaded
	 *            the new exclusive insertion activaded
	 */
	public void setExclusiveInsertionActivaded(
			Boolean exclusiveInsertionActivaded) {
		this.exclusiveInsertionActivaded = exclusiveInsertionActivaded;
	}

	/**
	 * Gets the single selection.
	 *
	 * @return the single selection
	 */
	public Boolean getSingleSelection() {
		return singleSelection;
	}

	/**
	 * Sets the single selection.
	 *
	 * @param singleSelection
	 *            the new single selection
	 */
	public void setSingleSelection(Boolean singleSelection) {
		this.singleSelection = singleSelection;
	}


	/**
	 * Gets the search object.
	 *
	 * @return the search object
	 */
	public WarehouseMaterial getSearchObject() {
		return searchObject;
	}

	/**
	 * Sets the search object.
	 *
	 * @param searchObject
	 *            the new search object
	 */
	public void setSearchObject(WarehouseMaterial searchObject) {
		this.searchObject = searchObject;
	}

	/**
	 * Gets the obj new row.
	 *
	 * @return the obj new row
	 */
	public WarehouseMaterial getObjNewRow() {
		return objNewRow;
	}

	/**
	 * Sets the obj new row.
	 *
	 * @param objNewRow
	 *            the new obj new row
	 */
	public void setObjNewRow(WarehouseMaterial objNewRow) {
		this.objNewRow = objNewRow;
	}

	/**
	 * Gets the selected items.
	 *
	 * @return the selected items
	 */
	public String[] getSelectedItems() {
		return selectedItems;
	}

	/**
	 * Sets the selected items.
	 *
	 * @param selectedItems
	 *            the new selected items
	 */
	public void setSelectedItems(String[] selectedItems) {
		this.selectedItems = selectedItems;
	}

	/**
	 * Gets the selected rows.
	 *
	 * @return the selected rows
	 */
	public List<WarehouseMaterial> getSelectedRows() {
		return selectedRows;
	}

	/**
	 * Sets the selected rows.
	 *
	 * @param selectedRows
	 *            the new selected rows
	 */
	public void setSelectedRows(List<WarehouseMaterial> selectedRows) {
		this.selectedRows = selectedRows;
	}

}
