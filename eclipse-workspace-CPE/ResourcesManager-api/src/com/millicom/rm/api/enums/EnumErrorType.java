package com.millicom.rm.api.enums;

/**
 *Class to list the error types that will be managed by the 
 *application with its associated label
 * 
 * @author gquinones
 *
 */
public enum EnumErrorType{

	REQUIRED_FIELD("message.error.common.valueRequired"),
	CUSTOM("N.A"),
	TECHNICAL("N.A");
	
	/**
	 * The label
	 */
	private String label;
	
	/**
	 * @param label
	 */
	private EnumErrorType(String label){
		this.label = label;
	}
	
	/* (non-Javadoc)
	 * @see com.millicom.rm.api.enums.EnumBase#getLabel()
	 */
	public String getLabel() {
		return label;
	}
}
