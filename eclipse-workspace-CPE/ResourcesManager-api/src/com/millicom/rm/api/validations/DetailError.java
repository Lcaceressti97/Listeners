package com.millicom.rm.api.validations;

import java.io.Serializable;

import com.millicom.rm.api.enums.EnumErrorType;

/**
 * Class to store the details of an error.
 * 
 * @author gquinones
 *
 */
public class DetailError implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	/**
	 * The errorType
	 */
	private EnumErrorType errorType;

	/**
	 * Textual description of the error in Spanish
	 */
	private String descriptionError;

	/**
	 * Parameters for message for the internationalization code
	 */
	private Object[] paramsCodeError;

	/**
	 * Error code when a particular type of error is not specific.
	 */
	private String customCodeError;

	/**
	 * Identifier field that has the error.Opcional
	 */
	private String idFieldError;

	/**
	 * Flag indicating if a global message should be displayed
	 */
	private Boolean hiddenGlobalMessage = Boolean.FALSE;

	/**
	 * 
	 */
	public DetailError() {
	}

	/**
	 * @param customCodeError
	 * @param paramsCodeError
	 */
	public DetailError(String customCodeError, Object... paramsCodeError) {
		this.errorType = EnumErrorType.CUSTOM;
		this.paramsCodeError = paramsCodeError;
		this.customCodeError = customCodeError;
	}

	/**
	 * @param customCodeError
	 * @param paramsCodeError
	 * @param idFieldError
	 */
	public DetailError(String customCodeError, String idFieldError, Object... paramsCodeError) {
		this.errorType = EnumErrorType.CUSTOM;
		this.paramsCodeError = paramsCodeError;
		this.customCodeError = customCodeError;
		this.idFieldError = idFieldError;
	}

	/**
	 * @param customCodeError
	 * @param paramsCodeError
	 * @param idFieldError
	 * @param hiddenGlobalMessage
	 */
	public DetailError(String customCodeError, String idFieldError, Boolean hiddenGlobalMessage,
			Object... paramsCodeError) {
		this.errorType = EnumErrorType.CUSTOM;
		this.customCodeError = customCodeError;
		this.paramsCodeError = paramsCodeError;
		this.idFieldError = idFieldError;
		this.hiddenGlobalMessage = hiddenGlobalMessage;
	}

	/**
	 * @param customCodeError
	 * @param idFieldError
	 * @param hiddenGlobalMessage
	 */
	public DetailError(String customCodeError, String idFieldError, Boolean hiddenGlobalMessage) {
		this.errorType = EnumErrorType.CUSTOM;
		this.customCodeError = customCodeError;
		this.idFieldError = idFieldError;
		this.hiddenGlobalMessage = hiddenGlobalMessage;
	}

	/**
	 * @param descriptionError
	 */
	public DetailError(String descriptionError) {
		this.errorType = EnumErrorType.TECHNICAL;
		this.descriptionError = descriptionError;
	}

	/**
	 * @return
	 */
	public EnumErrorType getErrorType() {
		return errorType;
	}

	/**
	 * @param errorType
	 */
	public void setErrorType(EnumErrorType errorType) {
		this.errorType = errorType;
	}

	/**
	 * @return
	 */
	public String getDescriptionError() {
		return descriptionError;
	}

	/**
	 * @param descriptionError
	 */
	public void setDescriptionError(String descriptionError) {
		this.descriptionError = descriptionError;
	}

	/**
	 * @return
	 */
	public Object[] getParamsCodeError() {
		return paramsCodeError;
	}

	/**
	 * @param paramsCodeError
	 */
	public void setParamsCodeError(Object... paramsCodeError) {
		this.paramsCodeError = paramsCodeError;
	}

	/**
	 * @return
	 */
	public String getCustomCodeError() {
		return customCodeError;
	}

	/**
	 * @param customCodeError
	 */
	public void setCustomCodeError(String customCodeError) {
		this.customCodeError = customCodeError;
	}

	/**
	 * @return
	 */
	public String getIdFieldError() {
		return idFieldError;
	}

	/**
	 * @param idFieldError
	 */
	public void setIdFieldError(String idFieldError) {
		this.idFieldError = idFieldError;
	}

	/**
	 * @return
	 */
	public Boolean getHiddenGlobalMessage() {
		return hiddenGlobalMessage;
	}

	/**
	 * @param hiddenGlobalMessage
	 */
	public void setHiddenGlobalMessage(Boolean hiddenGlobalMessage) {
		this.hiddenGlobalMessage = hiddenGlobalMessage;
	}

}
