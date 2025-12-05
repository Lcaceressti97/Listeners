package com.millicom.rm.api.enums;


/**
 * 
 * @author gquinones
 *
 */
public enum EnumExecutionStatusJob{
	
	WAITING("enum.executionStatusJob.waiting"),
	SUSPENDED("enum.executionStatusJob.suspended"),
	RUNNING("enum.executionStatusJob.running"),
	FINISHED("enum.executionStatusJob.finished"),
	FAILED("enum.executionStatusJob.failed");
	
	/**
	 * 
	 */
	private String label;
	
	/**
	 * @param label
	 */
	EnumExecutionStatusJob (String label) {
		this.label = label;
	}

	/* (non-Javadoc)
	 * @see com.millicom.rm.api.enums.EnumBase#getLabel()
	 */
	public String getLabel() {
		return label;
	}
}
