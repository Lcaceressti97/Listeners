/*
 * Classname: DataModel
 * @version 3.4.1 4/08/2016
 * Copyright (c) Millicom
 */
package com.millicom.rm.web.common;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import com.millicom.rm.api.entity.EntityBase;
import com.millicom.rm.api.logger.RMLogger;
import com.millicom.rm.api.logger.RMLoggerFactory;
import com.millicom.rm.api.web.DataQueryPage;
import com.millicom.rm.api.web.DataSortField;
import com.millicom.rm.interfaces.manager.IManagerPersistence;

/**
 * Base Paginator Bean component for JSF Tables
 * 
 * @param <T>
 * @author gquinones
 */
public abstract class DataModel<T extends EntityBase> implements Serializable {

	/**
	 * The logger.
	 */
	private static RMLogger logger = RMLoggerFactory.getLogger(DataModel.class);

	/**
	 * The Constant serialVersionUID.
	 */
	private static final long serialVersionUID = 1L;

	/**
	 * Default page size
	 */
	private static final Integer DEFAULT_PAGE_SIZE = 10;

	/**
	 * The query params.
	 */
	private Map<String, Object> queryParams;

	/**
	 * The query constraints
	 */
	private List<String> restrictions;

	/**
	 * The sort fields
	 */
	private List<DataSortField> sortFields;

	/**
	 * The page size.
	 */
	private Integer pageSize;

	/**
	 * The first result.
	 */
	private Integer firstResult;

	/**
	 * Indicates whether the data should be refreshed or not
	 */
	private Boolean dataIsDirty;

	/**
	 * The result list.
	 */
	protected List<T> resultList;

	/**
	 * Total number of records that the query can return
	 */
	private Long resultCount;

	/**
	 * The row index.
	 */
	private Integer rowIndex;

	/**
	 * 
	 */
	private DataQueryPage<T> dataQueryPage;

	/**
	 * @param managerPersistence
	 * @param nameMethod
	 */
	public DataModel() {
		this.pageSize = DEFAULT_PAGE_SIZE;
		this.setFirstResult(0);
	}

	/**
	 * @param pageSize
	 */
	public DataModel(Integer pageSize) {
		this.pageSize = pageSize;
		this.setFirstResult(0);
	}

	/**
	 * @param pageSize
	 */
	public DataModel(Map<String, Object> queryParams) {
		this.pageSize = DEFAULT_PAGE_SIZE;
		this.queryParams = queryParams;
		this.setFirstResult(0);
	}

	/**
	 * @param queryParams
	 */
	public DataModel(Map<String, Object> queryParams, Integer pageSize) {
		this.pageSize = pageSize;
		this.queryParams = queryParams;
		this.setFirstResult(0);
	}

	/**
	 * Load data.
	 */
	protected void loadData() {
		try {

			setDataQueryPage(getManagerPersistence().getDataPage(getQueryParams(), getRestrictions(), getSortFields(),
					getFirstResult(), getPageSize(),Boolean.FALSE));
			
			this.resultList = getDataQueryPage().getResultList();
			this.resultCount = getDataQueryPage().getCount();
			this.dataIsDirty = Boolean.FALSE;

		} catch (Exception e) {
			logger.error("Error loading data in the page ", e);
		}
	}
	
	public String getQuery(){
		return getManagerPersistence().buildQuery(restrictions, sortFields).toString();
	}
	
	
	/**
	 * Gets the full result count.
	 * This method count and load
	 * all records without pagination
	 *
	 * @return the full result count
	 */
	public Long getFullResultCount() {
		loadFullData();
		return resultCount;
	}
	/**
	 * Load full data.
	 */
	public List<T> loadFullData() {
		try {

			setDataQueryPage(getManagerPersistence().getDataPage(getQueryParams(), getRestrictions(), getSortFields(),
					getFirstResult(), getPageSize(),Boolean.TRUE));
			
			this.resultList = getDataQueryPage().getResultList();
			this.resultCount = getDataQueryPage().getCount();
			this.dataIsDirty = Boolean.FALSE;

		} catch (Exception e) {
			logger.error("Error loading data in the page ", e);
		}
		
		return this.resultList;
	}

	/* Metodos para realizar movimientos en las paginas */
	/**
	 * Go to first.
	 */
	public void first() {
		setFirstResult(0);
	}

	/**
	 * Go to last.
	 */
	public void last() {
		setFirstResult(getLastFirstResult().intValue());
	}

	/**
	 * Go to next.
	 */
	public void next() {
		Integer fr = getFirstResult();
		Integer nfr = (fr == null ? 0 : fr) + getPageSize();

		setFirstResult(nfr);
	}

	/**
	 * Go to previous.
	 */
	public void previous() {
		Integer fr = getFirstResult();
		Integer ps = getPageSize();
		Integer gfr = ps >= (fr == null ? 0 : fr) ? 0 : fr - ps;

		setFirstResult(gfr);
	}

	/**
	 * Gets the last first result.
	 *
	 * @return the last first result
	 */
	public Long getLastFirstResult() {
		Integer pc = getPageCount();
		return pc == null ? null : (pc.longValue() - 1) * getPageSize();
	}

	/**
	 * Gets the page count.
	 *
	 * @return the page count
	 */
	public int getPageCount() {
		int rc = getResultCount().intValue();
		int ps = getPageSize();
		int pages = rc / ps;
		return rc % ps == 0 ? pages : pages + 1;
	}

	/**
	 * Gets the query params.
	 *
	 * @return the query params
	 */
	public Map<String, Object> getQueryParams() {
		return queryParams;
	}

	/**
	 * Sets the query params.
	 *
	 * @param queryParams
	 *            the query params
	 */
	public void setQueryParams(Map<String, Object> queryParams) {
		this.queryParams = queryParams;
		markDataAsDirty();
	}

	/**
	 * Gets the page size.
	 *
	 * @return the page size
	 */
	public Integer getPageSize() {
		return pageSize;
	}

	/**
	 * Sets the page size.
	 *
	 * @param pageSize
	 *            the new page size
	 */
	public void setPageSize(Integer pageSize) {
		this.pageSize = pageSize;
	}

	/**
	 * Gets the first result.
	 *
	 * @return the first result
	 */
	public Integer getFirstResult() {
		return firstResult;
	}

	/**
	 * Sets the first result.
	 *
	 * @param firstResult
	 *            the new first result
	 */
	public void setFirstResult(Integer firstResult) {
		this.firstResult = firstResult;
		markDataAsDirty();
	}

	/**
	 * Gets the indicates whether the data should be refreshed or not.
	 *
	 * @return the indicates whether the data should be refreshed or not
	 */
	public Boolean getDataIsDirty() {
		return dataIsDirty;
	}

	/**
	 * Sets the indicates whether the data should be refreshed or not.
	 *
	 * @param dataIsDirty
	 *            the new indicates whether the data should be refreshed or not
	 */
	public void setDataIsDirty(Boolean dataIsDirty) {
		this.dataIsDirty = dataIsDirty;
	}

	/**
	 * Mark data as dirty.
	 */
	public void markDataAsDirty() {
		this.rowIndex = 0;
		this.setDataIsDirty(Boolean.TRUE);
	}

	/**
	 * Gets the result list.
	 *
	 * @return the result list
	 */
	public List<T> getResultList() {
		if (Boolean.TRUE.equals(dataIsDirty) || resultList == null) {
			loadData();
		}

		return resultList;
	}
	
	/**
	 * Gets the result full list.
	 *
	 * @return the result full list
	 */
	public List<T> getResultFullList() {
		loadFullData();
		return resultList;
	}

	/**
	 * Sets the result list.
	 *
	 * @param resultList
	 *            the new result list
	 */
	public void setResultList(List<T> resultList) {
		this.resultList = resultList;
	}
	

	/**
	 * Gets the total number of records that the query can return.
	 *
	 * @return the total number of records that the query can return
	 */
	public Long getResultCount() {
		if (Boolean.TRUE.equals(dataIsDirty) || resultCount == null) {
			loadData();
		}

		return resultCount;
	}

	/**
	 * Sets the total number of records that the query can return.
	 *
	 * @param resultCount
	 *            the new total number of records that the query can return
	 */
	public void setResultCount(Long resultCount) {
		this.resultCount = resultCount;
	}

	/**
	 * 
	 * @return
	 */
	public int getRowCount() {
		return getResultCount().intValue();
	}

	/**
	 * 
	 * @return
	 */
	public T getRowData() {
		int rowIndextemp = this.rowIndex % getPageSize();

		return resultList == null || resultList.size() < rowIndextemp ? null : resultList.get(rowIndextemp);
	}

	/**
	 * 
	 * @return
	 */
	public int getRowIndex() {
		return this.rowIndex;
	}

	/**
	 * 
	 * @return
	 */
	public Object getWrappedData() {
		return getResultList();
	}

	/**
	 * 
	 * @return
	 */
	public boolean isRowAvailable() {
		int rowIndexTemp = this.rowIndex % getPageSize();
		return resultList == null ? false : rowIndexTemp < resultList.size();
	}

	/**
	 * 
	 * @param rowIndex
	 */
	public void setRowIndex(int rowIndex) {
		this.rowIndex = rowIndex;
	}

	/**
	 * 
	 * @param arg0
	 */
	@SuppressWarnings("unchecked")
	public void setWrappedData(Object arg0) {
		this.resultList = (List<T>) arg0;
	}

	/**
	 * @return
	 */
	public boolean isNextExists() {
		return resultList != null && getResultCount() != null && getResultCount() > resultList.size();
	}

	/**
	 * @return
	 */
	public boolean isPreviousExists() {
		return getFirstResult() != null && getFirstResult() != 0;
	}

	/**
	 * @param rowIndex
	 */
	public void setRowIndex(Integer rowIndex) {
		this.rowIndex = rowIndex;
	}

	/**
	 * @return
	 */
	public DataQueryPage<T> getDataQueryPage() {
		return dataQueryPage;
	}

	/**
	 * @param dataQueryPage
	 */
	public void setDataQueryPage(DataQueryPage<T> dataQueryPage) {
		this.dataQueryPage = dataQueryPage;
	}

	/**
	 * @return
	 */
	public List<T> getSelectedRows() {
		List<T> result = getResultList();
		List<T> selectedRows = new ArrayList<T>();
		for (T row : result) {
			if (row.getSelected()) {
				selectedRows.add(row);
			}
		}
		return selectedRows;
	}

	/**
	 * 
	 */
	public void selectAll() {
		List<T> result = getResultList();
		for (T row : result) {
			row.setSelected(Boolean.TRUE);
		}
	}

	/**
	 * @return
	 */
	public List<String> getRestrictions() {
		return restrictions;
	}

	/**
	 * @param constraints
	 */
	public void setRestrictions(List<String> restrictions) {
		this.restrictions = restrictions;
	}

	/**
	 * @return
	 */
	public List<DataSortField> getSortFields() {
		return sortFields;
	}

	/**
	 * @param sortFields
	 */
	public void setSortFields(List<DataSortField> sortFields) {
		this.sortFields = sortFields;
	}

	/**
	 * 
	 */
	public abstract void populateQueryParams(T obj);

	/**
	 * @return
	 */
	public Integer getCurrentPage() {
		if (getResultCount().intValue() > 0) {
			Integer firstResult = getFirstResult() + 1;
			BigDecimal pageSize = new BigDecimal(getPageSize());
			BigDecimal currentPage = new BigDecimal(firstResult).divide(pageSize, 0, BigDecimal.ROUND_HALF_UP);
			return currentPage.add(BigDecimal.ONE).intValue();
		}
		return 1;
	}

	/**
	 * @return
	 */
	protected abstract IManagerPersistence<T> getManagerPersistence();
}
