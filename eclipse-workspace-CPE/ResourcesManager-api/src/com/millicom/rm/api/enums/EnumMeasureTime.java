package com.millicom.rm.api.enums;


/**
 * @author gquinones
 *
 */
public enum EnumMeasureTime{

	MINUTE("enum.measureTime.minute", 60000L),
	HOUR("enum.measureTime.hour", 3600000L),
	DAY("enum.measureTime.day", 86400000L),
	MONTH("enum.measureTime.month", 2592000000L);

	/**
	 * 
	 */
	private String label;
	/**
	 * 
	 */
	private Long millisecondsTime;

	/**
	 * @param label
	 * @param millisecondsTime
	 */
	EnumMeasureTime(String label, Long millisecondsTime) {
		this.label = label;
		this.millisecondsTime = millisecondsTime;
	}

	/**
	 * @return
	 */
	public String getLabel() {
		return label;
	}

	/**
	 * @return
	 */
	public Long getMillisecondsTime() {
		return millisecondsTime;
	}
}
