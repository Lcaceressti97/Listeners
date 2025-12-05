package com.millicom.rm.api.validations;

import java.io.Serializable;
import java.util.List;

/**
 * Class for storing information of an entity and a list of fields to be validated.  
 * 
 * @author stefanini
 *
 */
public class RequiredFieldEntity implements Serializable{

	/**
	 * The serialVersionUID
	 */
	private static final long serialVersionUID = 1L;

	/**
	 * The entity
	 */
	private Object entity;
	
	/**
	 * The validateObject
	 */
	private Object validateObject;
	
	/**
	 * The requiredFieldsNameList
	 */
	private List<? extends DetailValidationField> requiredFieldsNameList;
	
	/**
	 * Default constructor
	 */
	public RequiredFieldEntity(){}
	
	/**
	 * 
	 * @param entity
	 * @param requiredFieldsNameList
	 */
	public RequiredFieldEntity(Object entity,
			List<? extends DetailValidationField> requiredFieldsNameList) {
		this.entity = entity;
		this.requiredFieldsNameList = requiredFieldsNameList;
	}
	
	/**
	 * 
	 * @param entity
	 * @param validateObject
	 * @param requiredFieldsNameList
	 */
	public RequiredFieldEntity(Object entity, Object validateObject,
			List<? extends DetailValidationField> requiredFieldsNameList) {
		this.entity = entity;
		this.validateObject = validateObject;
		this.requiredFieldsNameList = requiredFieldsNameList;
	}

	/**
	 * @return the entity
	 */
	public Object getEntity() {
		return entity;
	}

	/**
	 * @param entity the entity to set
	 */
	public void setEntity(Object entity) {
		this.entity = entity;
	}

	/**
	 * @return the validateObject
	 */
	public Object getValidateObject() {
		return validateObject;
	}

	/**
	 * @param validateObject the validateObject to set
	 */
	public void setValidateObject(Object validateObject) {
		this.validateObject = validateObject;
	}

	/**
	 * @return the requiredFieldsNameList
	 */
	public List<? extends DetailValidationField> getRequiredFieldsNameList() {
		return requiredFieldsNameList;
	}

	/**
	 * @param requiredFieldsNameList the requiredFieldsNameList to set
	 */
	public void setRequiredFieldsNameList(
			List<? extends DetailValidationField> requiredFieldsNameList) {
		this.requiredFieldsNameList = requiredFieldsNameList;
	}
}
