package com.millicom.rm.api.reflection;

import java.lang.reflect.Method;

import org.apache.commons.lang.builder.ToStringBuilder;
import org.apache.commons.lang.builder.ToStringStyle;

import com.millicom.rm.api.enums.EnumReturnType;


/**
 * @author gquinones
 *
 */
public class MethodData {
	
	/**
	 * The method
	 */
	private Method method;
	
	/**
	 * The returnType
	 */
	private EnumReturnType returnType;
	
	/**
	 * The fieldName
	 */
	private String fieldName;
	
	/**
	 * Take the value specified in the updatable property from @Column
	 */
	private Boolean filedIsUpdatable;
	
	/**
	 * Default constructor
	 */
	public MethodData(){}

	/**
	 * Constructor to initialize some parameters
	 * @param method
	 * @param returnType
	 * @param fieldName
	 * @param filedIsUpdatable
	 */
	public MethodData(Method method, EnumReturnType returnType, String fieldName, Boolean filedIsUpdatable) {
		this.method = method;
		this.returnType = returnType;
		this.fieldName = fieldName;
		this.filedIsUpdatable = filedIsUpdatable;
	}

	/**
	 * Constructor to initialize some parameters
	 * @param method
	 * @param fieldName
	 */
	public MethodData(Method method, String fieldName) {
		this.method = method;
		this.fieldName = fieldName;
	}
	
	/**
	 * @return the method
	 */
	public Method getMethod() {
		return method;
	}

	/**
	 * @param method the method to set
	 */
	public void setMethod(Method method) {
		this.method = method;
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
	 * @return the fieldName
	 */
	public String getFieldName() {
		return fieldName;
	}

	/**
	 * @param fieldName the fieldName to set
	 */
	public void setFieldName(String fieldName) {
		this.fieldName = fieldName;
	}

	/**
	 * @return the filedIsUpdatable
	 */
	public Boolean getFiledIsUpdatable() {
		return filedIsUpdatable;
	}

	/**
	 * @param filedIsUpdatable the filedIsUpdatable to set
	 */
	public void setFiledIsUpdatable(Boolean filedIsUpdatable) {
		this.filedIsUpdatable = filedIsUpdatable;
	}

	/* (non-Javadoc)
	 * @see java.lang.Object#toString()
	 */
	@Override
	public String toString() {
		return ToStringBuilder.reflectionToString(this, ToStringStyle.SIMPLE_STYLE);
	}
}
