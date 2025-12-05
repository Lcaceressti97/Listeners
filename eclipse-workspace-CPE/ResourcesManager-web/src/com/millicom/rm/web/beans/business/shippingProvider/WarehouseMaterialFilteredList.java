/*
 * Classname: DataModel
 * @version 4/08/2016
 * Copyright (c) Millicom
 */
package com.millicom.rm.web.beans.business.shippingProvider;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;

import org.apache.commons.lang.BooleanUtils;
import org.apache.commons.lang.math.NumberUtils;
import org.primefaces.event.SelectEvent;
import org.primefaces.event.UnselectEvent;
import org.primefaces.event.data.SortEvent;

import com.millicom.rm.entity.business.WarehouseMaterial;
import com.millicom.rm.interfaces.lookup.HandlerLookupEjb;
import com.millicom.rm.interfaces.manager.IManagerPersistence;
import com.millicom.rm.web.common.ListDataModelFilterable;

/**
 * The Class WarehouseMaterialFilteredList.
 */
public class WarehouseMaterialFilteredList extends ListDataModelFilterable<WarehouseMaterial> {

    /**
     * The Constant serialVersionUID.
     */
    private static final long serialVersionUID = 203140162536158615L;

    /**
     * The preselect stock.
     */
    private Map<Long, Long> preselectStock;

    /**
     * Instantiates a new warehouse material filtered list.
     */
    public WarehouseMaterialFilteredList() {
	super();
    }

    /**
     * Instantiates a new warehouse material filtered list.
     *
     * @param showData
     *            the show data
     */
    public WarehouseMaterialFilteredList(Boolean showData) {
	super(showData);
    }

    /*
     * (non-Javadoc)
     * 
     * @see com.millicom.rm.web.common.DataModel#getManagerPersistence()
     */
    @Override
    protected IManagerPersistence<WarehouseMaterial> getManagerPersistence() {
	return HandlerLookupEjb.getWarehouseMaterial();
    }

    /*
     * (non-Javadoc)
     * 
     * @see
     * com.millicom.rm.web.common.ListDataModelFilterable#onRowSelect(org.primefaces
     * .event.SelectEvent)
     */
    @Override
    public void onRowSelect(SelectEvent event) {
	super.onRowSelect(event);
	clearRowOnSelect((WarehouseMaterial) event.getObject());
    }

    /*
     * (non-Javadoc)
     * 
     * @see com.millicom.rm.web.common.ListDataModelFilterable#onRowUnselect(org.
     * primefaces.event.UnselectEvent)
     */
    @Override
    public void onRowUnselect(UnselectEvent event) {
	super.onRowUnselect(event);
	clearRowOnSelect((WarehouseMaterial) event.getObject());
    }

    /*
     * (non-Javadoc)
     * 
     * @see com.millicom.rm.web.common.ListDataModelFilterable#refreshIvalidData()
     */
    @Override
    public void refreshIvalidData() {
	super.refreshIvalidData();

	for (WarehouseMaterial t : resultList) {
	    if (BooleanUtils.isFalse(t.getSelected())) {
		clearRowOnSelect(t);
	    }
	}

    }

    /*
     * (non-Javadoc)
     * 
     * @see
     * com.millicom.rm.web.common.ListDataModelFilterable#onSort(org.primefaces.
     * event.data.SortEvent)
     */
    @Override
    public void onSort(SortEvent sortEvent) {
	if (sortEvent.getSortColumn().getColumnKey().contains(SELECTED_STATUS_PREFIX)) {
	    this.refreshIvalidData();
	}
    }

    /**
     * Populate query params.
     *
     * @param obj
     *            the obj
     * @param restrictions
     *            the restrictions
     * @param params
     *            the params
     * @param preselectStock
     *            the preselect stock
     */
    public void populateQueryParams(WarehouseMaterial obj, List<String> restrictions, Map<String, Object> params,
	    Map<Long, Long> preselectStock) {
	super.populateQueryParams(obj, restrictions, params);

	if (preselectStock != null && !preselectStock.isEmpty()) {
	    this.preselectStock = new HashMap<Long, Long>(preselectStock);
	}
    }

    /*
     * (non-Javadoc)
     * 
     * @see com.millicom.rm.web.common.ListDataModelFilterable#getResultList()
     */
    @Override
    public List<WarehouseMaterial> getResultList() {
	List<WarehouseMaterial> resultListStock = super.getResultList();

	if (preselectStock != null && !preselectStock.isEmpty()) {

	    if (getListSelected() == null) {
		setListSelected(new ArrayList<WarehouseMaterial>());
	    }

	    Iterator<Entry<Long, Long>> it = preselectStock.entrySet().iterator();

	    while (it.hasNext()) {
		Map.Entry<Long, Long> entry = it.next();

		WarehouseMaterial key = new WarehouseMaterial();
		key.setId(entry.getKey());

		int posx = resultListStock.indexOf(key);

		if (NumberUtils.INTEGER_ZERO.compareTo(posx) <= 0) {
		    WarehouseMaterial stock = resultListStock.get(posx);

		    stock.setQuantity(entry.getValue());

		    getListSelected().add(stock);
		}

	    }

	    // Se limpia la lista de preseleccionados
	    preselectStock = null;

	}

	return resultListStock;
    }

    /**
     * Clear row on select.
     *
     * @param row
     *            the row
     */
    private void clearRowOnSelect(WarehouseMaterial row) {
	row.setSelected(Boolean.FALSE);
	row.setInvalidAvalaible(null);
	row.setQuantity(null);
    }

}
