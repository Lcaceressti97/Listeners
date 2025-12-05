package com.millicom.rm.api.enums;

/**
 * @author gquinones
 *
 */
public enum EnumOperatingSystem{
	
	WINDOWS("enum.operatingSystem.windows"),
	LINUX("enum.operatingSystem.linux");
	
	/**
	 * The label
	 */
	private String label;
	
	/**
	 * @param label
	 */
	EnumOperatingSystem(String label) {
		this.label = label;
	}
	
	/* (non-Javadoc)
	 * @see com.millicom.rm.util.enums.EnumBase#getMessage()
	 */
	public String getLabel() {
		return label;
	}
}
