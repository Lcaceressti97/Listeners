package com.millicom.rm.api.validations;

import java.io.Serializable;

/**
 * Class to store the data of a message displayed on the screen
 * 
 * @author stefanini
 *
 */
public class DataResultMessage implements Serializable {

	/**
	 * The serialVersionUID
	 */
	private static final long serialVersionUID = 1L;

	/**
	 * The internationalizationCode
	 */
	private String internationalizationCode;
	
	/**
	 * The messageParameters
	 */
	private Object[] messageParameters;

	/**
	 * Default constructor
	 */
	public DataResultMessage(){}
	
	
	/**
	 * 
	 * @param internationalizationCode
	 */
	public DataResultMessage(String internationalizationCode){
		this.internationalizationCode = internationalizationCode;
		this.messageParameters = new Object[]{};
	}
	
	/**
	 * 
	 * @param internationalizationCode
	 * @param messageParameters
	 */
	public DataResultMessage(String internationalizationCode, Object... messageParameters) {
		this.internationalizationCode = internationalizationCode;
		this.messageParameters = messageParameters;
	}

	/**
	 * @return the internationalizationCode
	 */
	public String getInternationalizationCode() {
		return internationalizationCode;
	}

	/**
	 * @param internationalizationCode the internationalizationCode to set
	 */
	public void setInternationalizationCode(String internationalizationCode) {
		this.internationalizationCode = internationalizationCode;
	}

	/**
	 * @return the messageParameters
	 */
	public Object[] getMessageParameters() {
		return messageParameters;
	}

	/**
	 * @param messageParameters the messageParameters to set
	 */
	public void setMessageParameters(Object... messageParameters) {
		this.messageParameters = messageParameters;
	}
	
}