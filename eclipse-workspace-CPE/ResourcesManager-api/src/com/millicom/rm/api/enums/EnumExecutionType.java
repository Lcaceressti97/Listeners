package com.millicom.rm.api.enums;


/**
 * @author gquinones
 *
 */
public enum EnumExecutionType{

	SINGLE("enum.executionType.single"), 
	PERIODIC("enum.executionType.periodic"), 
	CRON("enum.executionType.cron");

	/**
	 * The label
	 */
	private String label;

	/**
	 * @param label
	 */
	EnumExecutionType(String label) {
		this.label = label;
	}

	/**
	 * @return
	 */
	public String getLabel() {
		return label;
	}
}
