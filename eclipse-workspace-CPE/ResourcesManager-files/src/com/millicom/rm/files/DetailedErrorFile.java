package com.millicom.rm.files;

import java.io.Serializable;

/**
 * Class to store the detailed errors in the generation / load files
 * 
 * @author gquinones
 */
public class DetailedErrorFile implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	/**
	 * Row number in file
	 */
	private Integer rowNumber;

	/**
	 * Field name
	 */
	private String fieldName;

	/**
	 * Error description
	 */
	private String errorDescription;

	/**
	 * 
	 */
	public DetailedErrorFile() {
	}

	/**
	 * @param rowNumber
	 * @param fieldName
	 * @param errorDescription
	 */
	public DetailedErrorFile(Integer rowNumber, String fieldName, String errorDescription) {
		this.rowNumber = rowNumber;
		this.fieldName = fieldName;
		this.errorDescription = errorDescription;
	}

	/**
	 * @return
	 */
	public Integer getRowNumber() {
		return rowNumber;
	}

	/**
	 * @param rowNumber
	 */
	public void setRowNumber(Integer rowNumber) {
		this.rowNumber = rowNumber;
	}

	/**
	 * @return
	 */
	public String getFieldName() {
		return fieldName;
	}

	/**
	 * @param fieldName
	 */
	public void setFieldName(String fieldName) {
		this.fieldName = fieldName;
	}

	/**
	 * @return
	 */
	public String getErrorDescription() {
		return errorDescription;
	}

	/**
	 * @param errorDescription
	 */
	public void setErrorDescription(String errorDescription) {
		this.errorDescription = errorDescription;
	}
}
