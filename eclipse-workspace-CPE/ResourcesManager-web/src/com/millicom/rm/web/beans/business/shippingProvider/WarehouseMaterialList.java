/*
 * Classname: WarehouseMaterialList
 * @version 3.4.1 12/08/2016
 * Copyright (c) Millicom
 */
package com.millicom.rm.web.beans.business.shippingProvider;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import com.millicom.rm.entity.business.WarehouseMaterial;
import com.millicom.rm.interfaces.lookup.HandlerLookupEjb;
import com.millicom.rm.interfaces.manager.IManagerPersistence;
import com.millicom.rm.web.common.ListDataModelEditable;

/**
 * The Class WarehouseMaterialList.
 */
public class WarehouseMaterialList extends ListDataModelEditable<WarehouseMaterial> {

	
	/**
	 * The Constant serialVersionUID.
	 */
	private static final long serialVersionUID = -7125278977986634828L;

	
	/**
	 * The quantity cache.
	 */
	private Map<Long, WarehouseMaterial> quantityCache;
	
	/**
	 * Instantiates a new warehouse material list.
	 */
	public WarehouseMaterialList() {
		super();
		if(quantityCache == null){
			quantityCache = new HashMap<Long, WarehouseMaterial>();
		}
	}
	
	/**
	 * Instantiates a new warehouse material list.
	 *
	 * @param showData the show data
	 * @param showNewRow the show new row
	 */
	public WarehouseMaterialList(Boolean showData, Boolean showNewRow) {
		super(showData,showNewRow);
		if(quantityCache == null){
			quantityCache = new HashMap<Long, WarehouseMaterial>();
		}
	}

	/* (non-Javadoc)
	 * @see com.millicom.rm.web.common.DataModel#getManagerPersistence()
	 */
	@Override
	protected IManagerPersistence<WarehouseMaterial> getManagerPersistence() {
		return HandlerLookupEjb.getWarehouseMaterial();
	}

	/* (non-Javadoc)
	 * @see com.millicom.rm.web.common.ListDataModelEditable#previous()
	 */
	@Override
	public void previous() {
		List<WarehouseMaterial> warehouseMatetialList = super.getResultList();
		if (warehouseMatetialList != null) {
			for (WarehouseMaterial warehouseMaterial : warehouseMatetialList) {
				if (warehouseMaterial.getQuantity() != null) {
					quantityCache.put(warehouseMaterial.getId(), warehouseMaterial);
				}else if(quantityCache.containsKey(warehouseMaterial.getId())){
					quantityCache.remove(warehouseMaterial.getId());
				}
			}
		}
		super.previous();
	}
	
	

	
	/* (non-Javadoc)
	 * @see com.millicom.rm.web.common.ListDataModelEditable#next()
	 */
	@Override
	public void next() {
		List<WarehouseMaterial> warehouseMatetialList = super.getResultList();
		if (warehouseMatetialList != null) {
			for (WarehouseMaterial warehouseMaterial : warehouseMatetialList) {
				if (warehouseMaterial.getQuantity() != null) {
					quantityCache.put(warehouseMaterial.getId(), warehouseMaterial);
				}else if(quantityCache.containsKey(warehouseMaterial.getId())){
					quantityCache.remove(warehouseMaterial.getId());
				}
			}
		}
		super.next();
		
	}
	
	/* (non-Javadoc)
	 * @see com.millicom.rm.web.common.ListDataModelEditable#last()
	 */
	@Override
	public void last() {
		List<WarehouseMaterial> warehouseMatetialList = super.getResultList();
		if (warehouseMatetialList != null) {
			for (WarehouseMaterial warehouseMaterial : warehouseMatetialList) {
				if (warehouseMaterial.getQuantity() != null) {
					quantityCache.put(warehouseMaterial.getId(), warehouseMaterial);
				}else if(quantityCache.containsKey(warehouseMaterial.getId())){
					quantityCache.remove(warehouseMaterial.getId());
				}
			}
		}
		super.last();
		
	}
	
	/* (non-Javadoc)
	 * @see com.millicom.rm.web.common.ListDataModelEditable#first()
	 */
	@Override
	public void first() {
		List<WarehouseMaterial> warehouseMatetialList = super.getResultList();
		if (warehouseMatetialList != null) {
			for (WarehouseMaterial warehouseMaterial : warehouseMatetialList) {
				if (warehouseMaterial.getQuantity() != null) {
					quantityCache.put(warehouseMaterial.getId(), warehouseMaterial);
				}else if(quantityCache.containsKey(warehouseMaterial.getId())){
					quantityCache.remove(warehouseMaterial.getId());
				}
			}
		}
		super.first();
		
	}
	
	
	/* (non-Javadoc)
	 * @see com.millicom.rm.web.common.ListDataModelEditable#getResultList()
	 */
	@Override
	public List<WarehouseMaterial> getResultList() {
		List<WarehouseMaterial> warehouseMatetialList = super.getResultList();
		if (warehouseMatetialList != null) {
			for (WarehouseMaterial warehouseMaterial : warehouseMatetialList) {
				if (quantityCache.containsKey(warehouseMaterial.getId())) {

					Long quantityOld = quantityCache.get(warehouseMaterial.getId()).getQuantity();

					if(quantityOld == null){
						
						quantityCache.remove(warehouseMaterial.getId());
						
					} else if (warehouseMaterial.getQuantity() != null
							&& quantityOld.compareTo(warehouseMaterial.getQuantity()) != 0) {
						quantityCache.put(warehouseMaterial.getId(), warehouseMaterial);
					} else {
						warehouseMaterial.setQuantity(quantityOld);
					}
				} else {
					if (warehouseMaterial.getQuantity() != null) {
						quantityCache.put(warehouseMaterial.getId(), warehouseMaterial);
					}
				}
			}
		}
		return warehouseMatetialList;
	}
	
	
	/* (non-Javadoc)
	 * @see com.millicom.rm.web.common.DataModel#getResultFullList()
	 */
	@Override
	public List<WarehouseMaterial> getResultFullList() {
		
		List<WarehouseMaterial> warehouseMatetialList = super.getResultFullList();
		if (warehouseMatetialList != null) {
			for (WarehouseMaterial warehouseMaterial : warehouseMatetialList) {
				if (quantityCache.containsKey(warehouseMaterial.getId())) {

					Long quantityOld = quantityCache.get(warehouseMaterial.getId()).getQuantity();
					
					if(quantityOld == null){
						
						quantityCache.remove(warehouseMaterial.getId());
						
					} else if (warehouseMaterial.getQuantity() != null
							&& quantityOld.compareTo(warehouseMaterial.getQuantity()) != 0) {
						quantityCache.put(warehouseMaterial.getId(), warehouseMaterial);
					} else {
						warehouseMaterial.setQuantity(quantityOld);
					}
				} else {
					if (warehouseMaterial.getQuantity() != null) {
						quantityCache.put(warehouseMaterial.getId(), warehouseMaterial);
					}
				}
			}
		}
		return warehouseMatetialList;

	}

	/**
	 * Clear quantity cache.
	 */
	public void clearQuantityCache(){
		quantityCache = new HashMap<Long, WarehouseMaterial>();
	}

	/**
	 * Gets the attribute that determine quantityCache.
	 *
	 * @return the attribute that determine quantityCache
	 */
	public Map<Long, WarehouseMaterial> getQuantityCache() {
		return quantityCache;
	}

	/**
	 * Sets the attribute that determine quantityCache.
	 *
	 * @param quantityCache the new attribute that determine quantityCache
	 */
	public void setQuantityCache(Map<Long, WarehouseMaterial> quantityCache) {
		this.quantityCache = quantityCache;
	}
}
