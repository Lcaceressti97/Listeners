package com.millicom.rm.api.validations;

/**
 * 
 * 
 * @author stefanini
 *
 */
public class DetailValidationRequiredField extends DetailValidationField{

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	/**
	 * 
	 */
	public DetailValidationRequiredField() {
		super();
	}

	/**
	 * 
	 * @param idFieldOnForm
	 * @param entityFieldName
	 */
	public DetailValidationRequiredField(String idFieldOnForm,
			String entityFieldName) {
		super(idFieldOnForm, entityFieldName);
	}

	/**
	 * 
	 * @param entityFieldName
	 */
	public DetailValidationRequiredField(String entityFieldName) {
		super(entityFieldName);
	}
}