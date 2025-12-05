package com.millicom.rm.entity.enums;

import com.millicom.rm.api.lang.MessagesProperties;

/**
 * EnumPriority.
 *
 * @author stefanini
 */
public enum EnumPriority {
	
	/** Attribute that determine HIGHEST. */
	HIGHEST("enum.priority.highest",1),
	
	/** Attribute that determine HIGH. */
	HIGH("enum.priority.high",2),
	
	/** Attribute that determine MEDIUM. */
	MEDIUM("enum.priority.medium",3),
	
	/** Attribute that determine LOW. */
	LOW("enum.priority.low",4);
	
	/**
	 * Instantiates a new enum priority.
	 *
	 * @param label the label
	 * @param value the value
	 */
	private EnumPriority(String label, int value) {
		this.label = label;
		this.value = value;
	}

	/** Attribute that determine label. */
	private String label;
	
	/** Attribute that determine value. */
	private int value;

	/**
	 * Gets the label.
	 *
	 * @return the label
	 */
	public String getLabel() {
		return label;
	}

	/**
	 * Gets the value.
	 *
	 * @return the value
	 */
	public int getValue() {
		return value;
	}
	
	/**
	 * Gets the label by value.
	 *
	 * @param value the value
	 * @return the label by value
	 */
	public static String getLabelByValue(Integer value) {
		String label = "";
		if (value.compareTo(HIGHEST.value) == 0) {
			label = MessagesProperties.getProperty(HIGHEST.label, "");
		} else if (value.compareTo(HIGH.value) == 0) {
			label = MessagesProperties.getProperty(HIGH.label, "");
		} else if (value.compareTo(MEDIUM.value) == 0) {
			label = MessagesProperties.getProperty(MEDIUM.label, "");
		} else {
			label = MessagesProperties.getProperty(LOW.label, "");
		}
		return label;
	}
}
