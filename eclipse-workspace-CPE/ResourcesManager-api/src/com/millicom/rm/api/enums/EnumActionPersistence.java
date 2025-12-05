package com.millicom.rm.api.enums;

/**
 * Contains possible operations for which you can audit
 * 
 * @author gquinones
 *
 */
public enum EnumActionPersistence{
	
	SAVE("enum.actionPersistence.save"),
	EDIT("enum.actionPersistence.edit"),
	DELETE("enum.actionPersistence.delete");
	
	/**
	 * 
	 */
	private String label;
	
	/**
	 * @param label
	 */
	EnumActionPersistence(String label) {
		this.label = label;
	}
	
	/* (non-Javadoc)
	 * @see com.millicom.rm.api.enums.EnumBase#getLabel()
	 */
	public String getLabel() {
		return label;
	}
}
