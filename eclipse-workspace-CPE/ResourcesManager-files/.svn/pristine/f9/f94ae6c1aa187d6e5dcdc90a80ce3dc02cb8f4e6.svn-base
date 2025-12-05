package com.millicom.rm.files;

import java.util.ArrayList;
import java.util.List;

import org.apache.commons.lang.builder.ReflectionToStringBuilder;
import org.apache.commons.lang.builder.ToStringStyle;

/**
 * Clase utilitaria para manejar las filas de los archivos de tal forma que cada campo sea tratado como una cadena
 * 
 * @author gquinones
 * 
 */
public class RowData {

	/**
	 * row number
	 */
	private Integer rowNumber;

	/**
	 * Data
	 */
	private List<String> data = new ArrayList<String>();

	/**
	 * Constructor
	 * 
	 * @param rowNumber
	 * @param data
	 */
	public RowData(Integer rowNumber, List<String> data) {
		this.rowNumber = rowNumber;
		this.data = data;
	}

	// Getters
	/**
	 * @return
	 */
	public Integer getRowNumber() {
		return rowNumber;
	}

	/**
	 * @return
	 */
	public List<String> getData() {
		return data;
	}

	// Setters

	/**
	 * @param rowNumber
	 */
	public void setRowNumber(Integer rowNumber) {
		this.rowNumber = rowNumber;
	}

	/**
	 * @param data
	 */
	public void setData(List<String> data) {
		this.data = data;
	}

	/* (non-Javadoc)
	 * @see java.lang.Object#toString()
	 */
	@Override
	public String toString() {
		return ReflectionToStringBuilder.toString(this, ToStringStyle.SHORT_PREFIX_STYLE, false);
	}
}
