package com.millicom.rm.web.common;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

import javax.faces.model.DataModel;

/**
 * GenericDataModel to tables that don't use a entity
 *
 * @author eaberrio@stefanini.com
 * @version 1.0
 * @param <E>
 *            the element type
 * @since 03-may-2016 1:06:46 2016
 */
public class GenericDataModel<E> extends DataModel<E> implements Serializable {

	/**
	 * The Constant serialVersionUID.
	 */
	private static final long serialVersionUID = 1L;

	/** Default page size. */
	private static final Integer DEFAULT_PAGE_SIZE = 10;

	/**
	 * The page size.
	 */
	private Integer pageSize;

	/**
	 * The first result.
	 */
	private Integer firstResult;

	/**
	 * The result list.
	 */
	private List<E> resultList;

	/** Total number of records that the query can return. */
	private Long resultCount;

	/**
	 * The row index.
	 */
	private Integer rowIndex;
	
	private Boolean doNotPage;

	/**
	 * Instantiates a new generic data model.
	 *
	 * @param resultList
	 *            the result list
	 */
	public GenericDataModel(List<E> resultList) {
		this.pageSize = DEFAULT_PAGE_SIZE;
		this.setFirstResult(0);
		this.resultList = resultList;
		this.resultCount = new Long(resultList.size());
		this.doNotPage = Boolean.FALSE;
	}
	
	/**
	 * Instantiates a new generic data model.
	 *
	 * @param resultList
	 *            the result list
	 */
	public GenericDataModel(List<E> resultList, Boolean doNotPage) {
		this.pageSize = DEFAULT_PAGE_SIZE;
		this.setFirstResult(0);
		this.resultList = resultList;
		this.resultCount = new Long(resultList.size());
		this.doNotPage = Boolean.FALSE;
		this.doNotPage = doNotPage;
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see javax.faces.model.DataModel#getRowCount()
	 */
	@Override
	public int getRowCount() {
		return resultList != null ? resultList.size() : 0;
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see javax.faces.model.DataModel#getRowData()
	 */
	@Override
	public E getRowData() {
		int rowIndextemp = this.rowIndex % getPageSize();
		return resultList == null || resultList.size() < rowIndextemp ? null : resultList.get(rowIndextemp);
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see javax.faces.model.DataModel#getRowIndex()
	 */
	@Override
	public int getRowIndex() {
		return this.rowIndex;
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see javax.faces.model.DataModel#getWrappedData()
	 */
	@Override
	public Object getWrappedData() {
		return resultList;
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see javax.faces.model.DataModel#isRowAvailable()
	 */
	@Override
	public boolean isRowAvailable() {
		int rowIndexTemp = this.rowIndex % getPageSize();
		return resultList == null ? false : rowIndexTemp < resultList.size();
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see javax.faces.model.DataModel#setRowIndex(int)
	 */
	@Override
	public void setRowIndex(int rowIndex) {
		this.rowIndex = rowIndex;

	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see javax.faces.model.DataModel#setWrappedData(java.lang.Object)
	 */
	@SuppressWarnings("unchecked")
	@Override
	public void setWrappedData(Object arg0) {
		this.resultList = (List<E>) arg0;

	}

	/**
	 * First.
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
	 * Checks if is previous exists.
	 *
	 * @return true, if is previous exists
	 */
	public boolean isPreviousExists() {
		return getFirstResult() != null && getFirstResult() != 0;
	}

	/**
	 * Checks if is next exists.
	 *
	 * @return true, if is next exists
	 */
	public boolean isNextExists() {
		return resultList != null && getResultCount() != null && getCurrentPage() < getPageCount();
	}

	/**
	 * Gets the current page.
	 *
	 * @return the current page
	 */
	public Integer getCurrentPage() {
		if (getResultCount().intValue() > 0) {
			Integer firstResult = getFirstResult() + 1;
			BigDecimal pageSize = new BigDecimal(getPageSize());
			BigDecimal currentPage = new BigDecimal(firstResult)
					.divide(pageSize, 0, BigDecimal.ROUND_HALF_UP);
			return currentPage.add(BigDecimal.ONE).intValue();
		}
		return 1;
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
	}

	/**
	 * Gets the result list.
	 *
	 * @return the result list
	 */
	public List<E> getResultList() {
		
		if(doNotPage){
			return resultList;
		}
		
		List<E> pageList = new ArrayList<E>();
		if (!resultList.isEmpty()) {
			// if total records list size is less or equals than
			// page size return all records
			if (resultList.size() <= pageSize) {
				pageList =  resultList;
			} else {
				// if total records less initial last index is greater or equals
				// than page size
				// return all records from initial last index to (initial last
				// index plus result list size less one)
				if ((resultList.size() - firstResult) >= pageSize) {
					pageList = resultList.subList(firstResult, firstResult + (pageSize));
				} else {
					//else return all records from initial last index to result list size
					pageList = resultList.subList(firstResult, resultList.size());
				}
			}
		}
		return pageList;
	}

	/**
	 * Sets the result list.
	 *
	 * @param resultList
	 *            the new result list
	 */
	public void setResultList(List<E> resultList) {
		this.resultList = resultList;
	}

	/**
	 * Gets the result count.
	 *
	 * @return the result count
	 */
	public Long getResultCount() {
		return resultCount;
	}

	/**
	 * Sets the result count.
	 *
	 * @param resultCount
	 *            the new result count
	 */
	public void setResultCount(Long resultCount) {
		this.resultCount = resultCount;
	}

	/**
	 * Sets the row index.
	 *
	 * @param rowIndex
	 *            the new row index
	 */
	public void setRowIndex(Integer rowIndex) {
		this.rowIndex = rowIndex;
	}

}
