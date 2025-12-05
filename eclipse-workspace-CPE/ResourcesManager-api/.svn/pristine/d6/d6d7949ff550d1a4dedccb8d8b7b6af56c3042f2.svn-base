package com.millicom.rm.api.validations;

import java.io.Serializable;

import com.millicom.rm.api.logger.RMLogger;
import com.millicom.rm.api.logger.RMLoggerFactory;

/**
 * 
 * Class to indicate the name of the field in the entity and the id of the control in the form 
 * to which are added the message.
 * 
 * @author stefanini
 *
 */
public class DetailValidationField implements Comparable<DetailValidationRequiredField>, Serializable, Cloneable {
	
	
	/**
	 * 
	 */
	private static RMLogger logger = RMLoggerFactory.getLogger(DetailValidationField.class);

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	/**
	 * It is the name of the field in the entity.
	 */
	private String entityFieldName;
	
	/**
	 * It is the id of the field on the screens. Used to place the message on a specific field.
	 */
	private String idFieldOnForm;
	
	/**
	 * 
	 */
	public DetailValidationField(){}
	
	/**
	 * Indicates the name of the field in the entity
	 * 
	 * @param entityFieldName
	 */
	public DetailValidationField(String entityFieldName) {
		this.entityFieldName = entityFieldName;
	}
	
	/**
	 * Indicates the id of the field on the form and name of the field in the entity
	 * 
	 * @param idFieldOnForm
	 * @param entityFieldName
	 */
	public DetailValidationField(String idFieldOnForm, String entityFieldName) {
		this.entityFieldName = entityFieldName;
		this.idFieldOnForm = idFieldOnForm;
	}
	
	/**
	 * @return the entityFieldName
	 */
	public String getEntityFieldName() {
		return entityFieldName;
	}

	/**
	 * @param entityFieldName the entityFieldName to set
	 */
	public void setEntityFieldName(String entityFieldName) {
		this.entityFieldName = entityFieldName;
	}

	/**
	 * @return the idFieldOnForm
	 */
	public String getIdFieldOnForm() {
		return idFieldOnForm;
	}

	/**
	 * @param idFieldOnForm the idFieldOnForm to set
	 */
	public void setIdFieldOnForm(String idFieldOnForm) {
		this.idFieldOnForm = idFieldOnForm;
	}

	/*
	 * (non-Javadoc)
	 * @see java.lang.Comparable#compareTo(java.lang.Object)
	 */
	@Override
	public int compareTo(DetailValidationRequiredField o) {
		return this.entityFieldName.compareTo(o.getEntityFieldName());
	}
	
	/*
	 * (non-Javadoc)
	 * @see java.lang.Object#clone()
	 */
	@Override
	public Object clone() {
		try{
			return super.clone();
		}catch(Exception ex){
			logger.error("Error cloning entity "+this.getClass().getName(), ex);
		}
		
		return this;
	}

	/*
	 * (non-Javadoc)
	 * @see java.lang.Object#hashCode()
	 */
	@Override
	public int hashCode() {
		final int prime = 31;
		int result = 1;
		result = prime
				* result
				+ ((idFieldOnForm == null) ? 0 : idFieldOnForm
						.hashCode());
		result = prime
				* result
				+ ((entityFieldName == null) ? 0 : entityFieldName
						.hashCode());
		return result;
	}

	/*
	 * (non-Javadoc)
	 * @see java.lang.Object#equals(java.lang.Object)
	 */
	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		DetailValidationField other = (DetailValidationField) obj;
		if (idFieldOnForm == null) {
			if (other.idFieldOnForm != null)
				return false;
		} else if (!idFieldOnForm.equals(other.idFieldOnForm))
			return false;
		if (entityFieldName == null) {
			if (other.entityFieldName != null)
				return false;
		} else if (!entityFieldName.equals(other.entityFieldName))
			return false;
		return true;
	}
}

