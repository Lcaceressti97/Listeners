package com.millicom.rm.api.dto;

import java.io.Serializable;
import java.util.List;
import java.util.Map;


/**
 * DTO para ls campos que se obtienen por Reflection a la hora de Exportar el
 * Excel.
 *
 * @author eaberrio@stefanini.com
 * @version 1.0
 * @since 20-sep-2016 14:46:29 2016
 */
public class Export implements Serializable {

	/** Attribute that determine a Constant of serialVersionUID. */
	private static final long serialVersionUID = 1L;

	/** Attribute that determine className. */
	private String className;

	/** Attribute that determine fieldNameBase. */
	private String fieldNameBase;

	/** Attribute that determine fieldNameForeigner. */
	private String fieldNameForeigner;

	/** Attribute that determine label. */
	private String label;
	
	/** Attribute that determine fieldValuePath. */
	private Map<String,List<Class<?>>> fieldValuePath;
	
	/** Attribute that determine columnOrder. */
	private Integer columnOrder;

	/**
	 * Gets the class name.
	 *
	 * @return the class name
	 */
	public String getClassName() {
		return className;
	}

	/**
	 * Sets the class name.
	 *
	 * @param className the new class name
	 */
	public void setClassName(String className) {
		this.className = className;
	}

	/**
	 * Gets the field name base.
	 *
	 * @return the field name base
	 */
	public String getFieldNameBase() {
		return fieldNameBase;
	}

	/**
	 * Sets the field name base.
	 *
	 * @param fieldNameBase the new field name base
	 */
	public void setFieldNameBase(String fieldNameBase) {
		this.fieldNameBase = fieldNameBase;
	}

	/**
	 * Gets the field name foreigner.
	 *
	 * @return the field name foreigner
	 */
	public String getFieldNameForeigner() {
		return fieldNameForeigner;
	}

	/**
	 * Sets the field name foreigner.
	 *
	 * @param fieldNameForeigner the new field name foreigner
	 */
	public void setFieldNameForeigner(String fieldNameForeigner) {
		this.fieldNameForeigner = fieldNameForeigner;
	}
	
	/**
	 * Gets the label.
	 *
	 * @return the label
	 */
	public String getLabel() {
		return label;
	}

	/**
	 * Sets the label.
	 *
	 * @param label the new label
	 */
	public void setLabel(String label) {
		this.label = label;
	}
	

	/**
	 * Gets the field value path.
	 *
	 * @return the field value path
	 */
	public Map<String, List<Class<?>>> getFieldValuePath() {
		return fieldValuePath;
	}

	/**
	 * Sets the field value path.
	 *
	 * @param fieldValuePath the field value path
	 */
	public void setFieldValuePath(Map<String, List<Class<?>>> fieldValuePath) {
		this.fieldValuePath = fieldValuePath;
	}

	/**
	 * Gets the column order.
	 *
	 * @return the column order
	 */
	public Integer getColumnOrder() {
		return columnOrder;
	}

	/**
	 * Sets the column order.
	 *
	 * @param columnOrder the new column order
	 */
	public void setColumnOrder(Integer columnOrder) {
		this.columnOrder = columnOrder;
	}

	/* (non-Javadoc)
	 * @see java.lang.Object#hashCode()
	 */
	@Override
	public int hashCode() {
		final int prime = 31;
		int result = 1;
		result = prime * result + ((className == null) ? 0 : className.hashCode());
		result = prime * result + ((fieldNameBase == null) ? 0 : fieldNameBase.hashCode());
		result = prime * result + ((fieldNameForeigner == null) ? 0 : fieldNameForeigner.hashCode());
		return result;
	}

	/* (non-Javadoc)
	 * @see java.lang.Object#equals(java.lang.Object)
	 */
	@Override
	public boolean equals(Object obj) {
		if (this == obj) {
			return true;
		}
		if (obj == null) {
			return false;
		}
		if (getClass() != obj.getClass()) {
			return false;
		}
		Export other = (Export) obj;
		if (className == null) {
			if (other.className != null) {
				return false;
			}
		} else if (!className.equals(other.className)) {
			return false;
		}
		if (fieldNameBase == null) {
			if (other.fieldNameBase != null) {
				return false;
			}
		} else if (!fieldNameBase.equals(other.fieldNameBase)) {
			return false;
		}
		if (fieldNameForeigner == null) {
			if (other.fieldNameForeigner != null) {
				return false;
			}
		} else if (!fieldNameForeigner.equals(other.fieldNameForeigner)) {
			return false;
		}
		return true;
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see java.lang.Object#toString()
	 */
	@Override
	public String toString() {
		return className + "|" + fieldNameBase + "|"+ label + "|" + ((columnOrder == null) ? "-" : columnOrder)  + "|"
				+ ((fieldNameForeigner == null || fieldNameForeigner.isEmpty()) ? "" : fieldNameForeigner);
	}

}
