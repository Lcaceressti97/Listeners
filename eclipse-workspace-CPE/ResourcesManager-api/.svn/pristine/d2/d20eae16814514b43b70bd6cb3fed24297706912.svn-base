package com.millicom.rm.api.reflection;

import java.lang.reflect.Field;

import org.apache.commons.lang.builder.ToStringBuilder;
import org.apache.commons.lang.builder.ToStringStyle;

import com.millicom.rm.api.enums.EnumReturnType;


/**
 * @author gquinones
 *
 */
public class FieldData {
	
	/**
	 * 
	 */
	private Field field;
	
	/**
	 * 
	 */
	private EnumReturnType returnType;
	
	/**
	 * 
	 */
	private Class<?> dataType;
	
	/**
	 * Takes like value, the specified in the updatable property of the @Column 
	 */
	private Boolean fieldIsUpdatable;
	
	/**
	 * Default constructor
	 */
	public FieldData(){}

	/**
	 * @param field
	 * @param returnType
	 * @param dataType
	 * @param fieldIsUpdatable
	 */
	public FieldData(Field field, EnumReturnType returnType, Class<?> dataType, Boolean fieldIsUpdatable) {
		this.field = field;
		this.returnType = returnType;
		this.fieldIsUpdatable = fieldIsUpdatable;
		this.dataType = dataType;
	}	
	
	/**
	 * @return the field
	 */
	public Field getField() {
		return field;
	}

	/**
	 * @param field the field to set
	 */
	public void setField(Field field) {
		this.field = field;
	}

	/**
	 * @return the returnType
	 */
	public EnumReturnType getReturnType() {
		return returnType;
	}

	/**
	 * @param returnType the returnType to set
	 */
	public void setReturnType(EnumReturnType returnType) {
		this.returnType = returnType;
	}

	/**
	 * @return the dataType
	 */
	public Class<?> getDataType() {
		return dataType;
	}

	/**
	 * @param dataType the dataType to set
	 */
	public void setDataType(Class<?> dataType) {
		this.dataType = dataType;
	}

	/**
	 * @return the fieldIsUpdatable
	 */
	public Boolean getFieldIsUpdatable() {
		return fieldIsUpdatable;
	}

	/**
	 * @param fieldIsUpdatable the fieldIsUpdatable to set
	 */
	public void setFieldIsUpdatable(Boolean fieldIsUpdatable) {
		this.fieldIsUpdatable = fieldIsUpdatable;
	}

	/* (non-Javadoc)
	 * @see java.lang.Object#toString()
	 */
	@Override
	public String toString() {
		return ToStringBuilder.reflectionToString(this, ToStringStyle.SIMPLE_STYLE);
	}
}
