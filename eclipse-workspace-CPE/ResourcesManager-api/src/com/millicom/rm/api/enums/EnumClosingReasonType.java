package com.millicom.rm.api.enums;

/**
 * The closing reason types
 * @author stefanini
 *
 */
public enum EnumClosingReasonType {
	CANCELLATION_REASON(1L),
	REJECTION_REASON(2L),
	INCOMPLETE_REASON(3L),
	SOLUTION_REASON(4l);	
	
	/**
	 * Default constructor
	 * @param type
	 */
	private EnumClosingReasonType(Long type) {
		this.type = type;
	}

	/**
	 * The type
	 */
	private Long type;

	/**
	 * @return the type
	 */
	public Long getType() {
		return type;
	}

	
	
}
