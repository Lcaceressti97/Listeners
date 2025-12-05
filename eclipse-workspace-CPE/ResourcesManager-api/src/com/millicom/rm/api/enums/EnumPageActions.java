package com.millicom.rm.api.enums;


/**
 * 
 * @author gquinones
 *
 */
public enum EnumPageActions{
	
	SAVE("enum.pageActions.save"),
	EDIT("enum.pageActions.edit"),
	SAVE_EDIT("enum.pageActions.saveEdit"),
	DELETE("enum.pageActions.delete"),
	SEARCH("enum.pageActions.search"),
	CLEAR("enum.pageActions.clear"),
	SYNC("enum.pageActions.sync"),
	IMPORT("enum.pageActions.import");
	
	/**
	 * The label
	 */
	private String label;
	
	/**
	 * @param label
	 */
	private EnumPageActions(String label) {
		this.label = label;
	}
	
	/* (non-Javadoc)
	 * @see com.millicom.rm.api.enums.EnumBase#getLabel()
	 */
	public String getLabel() {
		return label;
	}
}
