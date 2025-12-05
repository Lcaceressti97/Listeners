package com.millicom.rm.api.web;

import java.io.Serializable;
import java.util.List;

import com.millicom.rm.api.entity.EntityBase;

/**
 * @author gquinones
 *
 * @param <T>
 */
public class DataQueryPage<T extends EntityBase> implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	/**
	 * 
	 */
	private List<T> resultList;

	/**
	 * 
	 */
	private Long count;

	/**
	 * @return
	 */
	public List<T> getResultList() {
		return resultList;
	}

	/**
	 * @param resultList
	 */
	public void setResultList(List<T> resultList) {
		this.resultList = resultList;
	}

	/**
	 * @return
	 */
	public Long getCount() {
		return count;
	}

	/**
	 * @param count
	 */
	public void setCount(Long count) {
		this.count = count;
	}
}
